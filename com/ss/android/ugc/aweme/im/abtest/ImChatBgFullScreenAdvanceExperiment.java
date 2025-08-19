package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_chat_bg_advance")
/* loaded from: classes6.dex */
public final class ImChatBgFullScreenAdvanceExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(174));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ() == 1 || LIZ() == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() != 2 && LIZ() != 3) {
            return false;
        }
        return true;
    }
}
