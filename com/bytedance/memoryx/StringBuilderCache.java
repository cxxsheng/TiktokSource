package com.bytedance.memoryx;

import X.InterfaceC1257940ijN;

/* loaded from: classes21.dex */
public class StringBuilderCache {
    public static InterfaceC1257940ijN sPool = new InterfaceC1257940ijN() { // from class: X.0ijM
        @Override // X.InterfaceC1257940ijN
        public final StringBuilder get() {
            return new StringBuilder();
        }

        @Override // X.InterfaceC1257940ijN
        public final String LIZ(StringBuilder sb) {
            return sb.toString();
        }
    };

    public static StringBuilder get() {
        return sPool.get();
    }

    public static String release(StringBuilder sb) {
        return sPool.LIZ(sb);
    }

    public static void initPool(InterfaceC1257940ijN interfaceC1257940ijN) {
        if (interfaceC1257940ijN != null) {
            sPool = interfaceC1257940ijN;
            return;
        }
        throw new IllegalArgumentException("initPool can not set null");
    }
}
