package com.ss.avframework.livestreamv2.utils;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class NumberInit {
    public static final NumberInit INSTANCE = new NumberInit();
    public static final float UNDEFINED_FLOAT_VALUE = Float.MAX_VALUE;
    public static final double UNDEFINED_DOUBLE_VALUE = Double.MAX_VALUE;

    @JvmStatic
    public static final boolean isDefined(Number number) {
        boolean zAreEqual;
        if (number instanceof Long) {
            zAreEqual = Intrinsics.areEqual((Object) number, (Object) Long.MAX_VALUE);
        } else if (number instanceof Integer) {
            zAreEqual = Intrinsics.areEqual(number, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
        } else {
            if (number instanceof Float) {
                if (Math.abs(number.floatValue() - UNDEFINED_FLOAT_VALUE) > 1.0E-6d) {
                    return true;
                }
                return false;
            }
            if ((number instanceof Double) && Math.abs(number.doubleValue() - UNDEFINED_DOUBLE_VALUE) > 1.0E-6d) {
                return true;
            }
            return false;
        }
        return true ^ zAreEqual;
    }
}
