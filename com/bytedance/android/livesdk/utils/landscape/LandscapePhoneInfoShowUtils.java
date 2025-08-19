package com.bytedance.android.livesdk.utils.landscape;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LandscapePhoneInfoShowUtils {
    public static final LandscapePhoneInfoShowUtils LIZ = new LandscapePhoneInfoShowUtils();
    public static final int LIZIZ = 1;
    public static final int LIZJ = 2;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(97));

    @JvmStatic
    public static final boolean isShowTopPhoneInfoStyle(Boolean bool) {
        LIZ.getClass();
        Lazy lazy = LIZLLL;
        Integer num = (Integer) lazy.getValue();
        if (num == null) {
            return false;
        }
        num.intValue();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Integer num2 = (Integer) lazy.getValue();
            int i = LIZJ;
            if (num2 == null || num2.intValue() != i) {
                return false;
            }
            return true;
        }
        Integer num3 = (Integer) lazy.getValue();
        int i2 = LIZIZ;
        if (num3 == null || num3.intValue() != i2) {
            Integer num4 = (Integer) lazy.getValue();
            int i3 = LIZJ;
            if (num4 == null || num4.intValue() != i3) {
                return false;
            }
        }
        return true;
    }
}
