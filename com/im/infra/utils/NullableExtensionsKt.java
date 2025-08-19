package com.im.infra.utils;

/* loaded from: classes6.dex */
public final class NullableExtensionsKt {
    public static final boolean LIZ(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static final long LIZIZ(Long l) {
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public static final int atLeastZeroInt(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
