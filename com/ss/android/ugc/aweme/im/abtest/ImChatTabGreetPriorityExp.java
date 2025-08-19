package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_chat_tab_greet_opt")
/* loaded from: classes31.dex */
public final class ImChatTabGreetPriorityExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(310));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if ((LIZ() & 4) == 4) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if ((LIZ() & 1) == 1) {
            return true;
        }
        return false;
    }
}
