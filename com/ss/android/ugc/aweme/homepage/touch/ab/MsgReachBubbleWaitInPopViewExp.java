package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C01Y0;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("message_reach_bubble_wait_in_pop_view")
/* loaded from: classes.dex */
public final class MsgReachBubbleWaitInPopViewExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C01Y0 LIZ = new C01Y0(false, 5000, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<C01Y0>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBubbleWaitInPopViewExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01Y0 invoke() {
            return (C01Y0) ABManager.getInstance().getValueSafely(true, "message_reach_bubble_wait_in_pop_view", 31744, C01Y0.class, MsgReachBubbleWaitInPopViewExp.LIZ);
        }
    });
}
