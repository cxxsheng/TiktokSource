package com.bytedance.android.livesdk.livecommerce.promotion.card.model;

import X.C0OS0;
import X.C0OS1;
import X.C621580OJl;
import X.C624810OVw;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionCardArgs extends LivePromotionCardArgument {
    public final C624810OVw LJFF;
    public final IPromotionJumpDispatcher LJI;
    public final PromotionListEventActionImpl LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionCardArgs(LivePromotionCardArgument.BtmInfo btmInfo, ILivePromotionCardContainerHandler containerHandler, IDispatcherListener iDispatcherListener, IReportEventIntercept iReportEventIntercept, ECEventHistoryMap historyMap) {
        super(btmInfo, containerHandler, iDispatcherListener, iReportEventIntercept, historyMap);
        Intrinsics.checkNotNullParameter(containerHandler, "containerHandler");
        Intrinsics.checkNotNullParameter(historyMap, "historyMap");
        C624810OVw c624810OVw = new C624810OVw();
        this.LJFF = c624810OVw;
        C0OS1 c0os1 = C0OS0.LIZ;
        this.LJI = C0OS0.LIZ(c624810OVw, iDispatcherListener, containerHandler.simpleSkuAbility());
        this.LJII = new PromotionListEventActionImpl(iReportEventIntercept, historyMap);
    }

    public final void LIZ(C621580OJl promotionParams, String clickArea, boolean z, String str, BtmItemBuilder btmItemBuilder, View view) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        IReportEventIntercept reportIntercept = getReportIntercept();
        if (reportIntercept != null && reportIntercept.LIZ("livesdk_click_product", MapsKt__MapsKt.emptyMap(), str, promotionParams.a, AFLambdaS469S0000000_4.get$arr$(4))) {
            return;
        }
        this.LJI.LIZJ(promotionParams.b, clickArea, z, str, btmItemBuilder, view, false);
    }
}
