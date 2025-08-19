package com.ss.android.ugc.aweme.im.security.privicy;

import X.C1744120vNX;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_ab_send_message_check_experiment")
/* loaded from: classes29.dex */
public final class ImAbSendMessageCheckExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1744120vNX LIZ = new C1744120vNX(false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(690));

    public static boolean LIZ() {
        return ((C1744120vNX) LIZIZ.getValue()).LIZ();
    }
}
