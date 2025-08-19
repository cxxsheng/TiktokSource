package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import X.C2214541Bf7;
import X.C625270OXq;
import X.C625280OXr;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

/* loaded from: classes7.dex */
public final class LynxAnchorPromotionListUtils {
    public static volatile boolean LIZ;
    public static C625280OXr LIZJ;
    public static C625270OXq LIZLLL;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(30));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(12));

    public static void LIZ() {
        LIZ = false;
        C2214541Bf7.LIZ("unRegisterLynxAnchorPromotionListEvent");
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.anchor.pickedViewClose", (IECJsEventSubscriber) LIZIZ.getValue());
        C625280OXr c625280OXr = LIZJ;
        if (c625280OXr != null) {
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.anchor.open_coupon_panel", c625280OXr);
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.anchor.continue_push_stream", (IECJsEventSubscriber) LJ.getValue());
        C625270OXq c625270OXq = LIZLLL;
        if (c625270OXq != null) {
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.anchor.open_anchor_promotions_panel", c625270OXq);
        }
    }
}
