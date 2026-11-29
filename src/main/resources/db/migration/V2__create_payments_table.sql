
CREATE TABLE payments (
                          id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

                          user_id UUID NOT NULL REFERENCES users(id),

                          amount NUMERIC(12, 2) NOT NULL
                              CHECK (amount > 0),

                          currency VARCHAR(3) NOT NULL
                              CHECK (currency IN ('INR', 'USD', 'EUR', 'GBP')),

                          status VARCHAR(20) NOT NULL DEFAULT 'PENDING'
                              CHECK (status IN ('PENDING', 'PROCESSING', 'SUCCESS', 'FAILED')),

                          idempotency_key VARCHAR(100) NOT NULL,

                          request_hash VARCHAR(64) NOT NULL,

                          description VARCHAR(255),

                          created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                          updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT uk_payments_user_idempotency
                              UNIQUE (user_id, idempotency_key)
);
