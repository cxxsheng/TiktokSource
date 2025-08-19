package com.google.common.cache;

import X.InterfaceC212759187u;
import com.google.common.base.Supplier;
import com.google.common.cache.LongAddables;
import com.google.common.cache.LongAdder;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes49.dex */
public final class LongAddables {
    public static final Supplier<InterfaceC212759187u> LIZ;

    public static final class PureJavaLongAddable extends AtomicLong implements InterfaceC212759187u {
        @Override // X.InterfaceC212759187u
        public void increment() {
            getAndIncrement();
        }

        public PureJavaLongAddable() {
        }

        @Override // X.InterfaceC212759187u
        public long sum() {
            return get();
        }

        @Override // X.InterfaceC212759187u
        public void add(long j) {
            getAndAdd(j);
        }
    }

    public static InterfaceC212759187u LIZ() {
        return LIZ.get();
    }

    static {
        Supplier<InterfaceC212759187u> supplier;
        try {
            new LongAdder();
            supplier = new Supplier<InterfaceC212759187u>() { // from class: X.1HnV
                @Override // com.google.common.base.Supplier
                public final InterfaceC212759187u get() {
                    return new LongAdder();
                }
            };
        } catch (Throwable unused) {
            supplier = new Supplier<InterfaceC212759187u>() { // from class: X.1HnU
                @Override // com.google.common.base.Supplier
                public final InterfaceC212759187u get() {
                    return new LongAddables.PureJavaLongAddable();
                }
            };
        }
        LIZ = supplier;
    }
}
