package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_exception_opt_setting")
/* loaded from: classes6.dex */
public final class IMExperienceOpt {

    @Group(isDefault = true, value = "默认")
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(156));

    public static boolean LIZ(int i) {
        int[] iArr = (int[]) LIZIZ.getValue();
        if (iArr != null && ArraysKt___ArraysKt.contains(iArr, i)) {
            return true;
        }
        return false;
    }
}
