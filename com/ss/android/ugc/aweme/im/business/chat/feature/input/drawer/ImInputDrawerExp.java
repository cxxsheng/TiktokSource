package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_inputdrawer_exp_3")
/* loaded from: classes29.dex */
public final class ImInputDrawerExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(347));

    @JvmStatic
    public static final boolean LIZ(Integer num) {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            if (num == null || num.intValue() != 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Integer num) {
        if (((Number) LIZ.getValue()).intValue() == 3) {
            if (num == null || num.intValue() != 7) {
                return true;
            }
            return false;
        }
        return false;
    }
}
