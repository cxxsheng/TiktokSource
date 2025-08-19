package com.ss.android.ugc.aweme.im.abtest;

import X.C1754050vdY;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_enable_keyboard_switch_send_return")
/* loaded from: classes29.dex */
public final class IMSendMsgWithNlExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(209));

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() && C1754050vdY.LJ().LJI("key_enable_send_msg_nl")) {
            return true;
        }
        return false;
    }
}
