package com.bytedance.android.livesdk.livecommerce.promotion.cardV2;

import X.C0OLI;
import X.C0OS0;
import X.C0OS1;
import X.C624810OVw;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImplV2;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoService;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.android.shopping.api.ligo.api.p011default.DefaultLigoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionCardArgsV2 extends LivePromotionCardArgument {
    public final C624810OVw LJFF;
    public final IPromotionJumpDispatcher LJI;
    public final ILigoContext<? extends ILigoContainerAbility> LJII;
    public final Lazy<ILigoViewManager> LJIIIIZZ;
    public final PromotionListEventActionImplV2 LJIIIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public LivePromotionCardArgsV2(LivePromotionCardArgument args, Context context, Function0<PromotionParams> getPromotionParams) {
        ILigoContext iLigoContextCreateLigoContext;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getPromotionParams, "getPromotionParams");
        LivePromotionCardArgument.BtmInfo btmInfo = args.getBtmInfo();
        ILivePromotionCardContainerHandler containerHandler = args.getContainerHandler();
        IDispatcherListener jumpDispatcherListener = args.getJumpDispatcherListener();
        IReportEventIntercept reportIntercept = args.getReportIntercept();
        ECEventHistoryMap historyMap = args.getHistoryMap();
        Intrinsics.checkNotNullParameter(containerHandler, "containerHandler");
        Intrinsics.checkNotNullParameter(historyMap, "historyMap");
        super(btmInfo, containerHandler, jumpDispatcherListener, reportIntercept, historyMap);
        C624810OVw c624810OVw = new C624810OVw();
        this.LJFF = c624810OVw;
        C0OS1 c0os1 = C0OS0.LIZ;
        IPromotionJumpDispatcher iPromotionJumpDispatcherLIZ = C0OS0.LIZ(c624810OVw, jumpDispatcherListener, containerHandler.simpleSkuAbility());
        this.LJI = iPromotionJumpDispatcherLIZ;
        C0OLI c0oli = new C0OLI(historyMap, iPromotionJumpDispatcherLIZ, getPromotionParams, containerHandler);
        ILigoService iLigoService = (ILigoService) ECSdk.INSTANCE.getService(ILigoService.class);
        this.LJII = (iLigoService == null || (iLigoContextCreateLigoContext = iLigoService.createLigoContext(c0oli)) == null) ? new DefaultLigoContext(new ILigoContainerAbility() { // from class: X.0OO1
        }) : iLigoContextCreateLigoContext;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS288S0300000_14(this, context, containerHandler, 12));
        this.LJIIIZ = new PromotionListEventActionImplV2(reportIntercept, historyMap);
    }

    public final void LIZ(PromotionParams promotionParams, String clickArea, boolean z, String str, BtmItemBuilder btmItemBuilder, View view) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        IReportEventIntercept reportIntercept = getReportIntercept();
        if (reportIntercept != null && reportIntercept.LIZ("livesdk_click_product", MapsKt__MapsKt.emptyMap(), str, promotionParams.a, AFLambdaS469S0000000_4.get$arr$(5))) {
            return;
        }
        this.LJI.LIZJ(promotionParams, clickArea, z, str, btmItemBuilder, view, true);
    }
}
