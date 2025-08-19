package com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module;

import X.C0OEQ;
import X.C0OHC;
import X.C620830OGo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IItemListHandler;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.playback.ReplayParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module.ECProductCardUIModule;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.presenter.ECProductCardPresenter;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import com.bytedance.android.livesdk.livecommerce.utils.LiveSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes7.dex */
public final class ECProductCardUIModule extends QUIModule {
    public final C0OHC a;
    public ILivePromotionCard b;
    public final List<IItemListHandler> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECProductCardUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECProductCardPresenter eCProductCardPresenter = new ECProductCardPresenter(this, this.a);
        ((ArrayList) this.c).add(eCProductCardPresenter);
        return eCProductCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardUIModule(C0OHC params) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.c = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C620830OGo c620830OGo;
        if (qModel == null || !(qModel instanceof C620830OGo) || (c620830OGo = (C620830OGo) qModel) == null || c620830OGo.d || !c620830OGo.e) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        IReportEventIntercept iReportEventIntercept;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null) {
            ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "[ECProductCardUIModule onCreateView] parent is null", null, 2, null);
            return new FrameLayout(context);
        }
        LivePromotionCardArgument.BtmInfo btmInfo = new LivePromotionCardArgument.BtmInfo(IBTMInfo.DefaultImpls.getItemBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getAddCartBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getStepperBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getButtonBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getMatchingBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getSimpleSkuBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getGivenProductBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.getPlayBackBtm$default(this.a.LIZLLL, null, 1, null), IBTMInfo.DefaultImpls.get3DBtm$default(this.a.LIZLLL, null, 1, null), null, null, true, 1536, null);
        ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler = new ILivePromotionCardContainerHandler() { // from class: X.0OIB
            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Object LIZJ() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Pair<Integer, Integer> LIZLLL() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final InterfaceC623520OQx LJ(BtmModel btmModel) {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Object LJFF() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final InterfaceC624230OTq LJIIIIZZ() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Map<String, String> LJIIJ() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void promotionCardCloseClick() {
                ILivePromotionCardContainerHandler.DefaultImpls.promotionCardCloseClick(this);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final IPromotionSimpleSku simpleSkuAbility() {
                return ILivePromotionCardContainerHandler.DefaultImpls.simpleSkuAbility(this);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final IPromotionCardTickManager tickManager() {
                return ILivePromotionCardContainerHandler.DefaultImpls.tickManager(this);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void LIZ(String str) {
                ILivePromotionCardContainerHandler.DefaultImpls.LIZIZ(str);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Map<String, Object> LJI(ILivePromotionCardContainerHandler.ContainerPriority key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final boolean getDecision(Decision decision) {
                return ILivePromotionCardContainerHandler.DefaultImpls.getDecision(this, decision);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void LJII(ECUIPromotion promotion) {
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                Iterator it = ((ArrayList) this.LIZ.c).iterator();
                while (it.hasNext()) {
                    ((IItemListHandler) it.next()).refreshItem(promotion.getPromotionId());
                }
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void LIZIZ(C0OP6 promotion) {
                String str;
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                ECProductCardUIModule eCProductCardUIModule = this.LIZ;
                Iterator it = ((ArrayList) eCProductCardUIModule.c).iterator();
                while (it.hasNext()) {
                    IItemListHandler iItemListHandler = (IItemListHandler) it.next();
                    C0OG0 c0og0 = C0OG0.LIZ;
                    Map<String, String> eventParams = promotion.getEventParams();
                    int ironIndex = promotion.getIronIndex();
                    String str2 = eCProductCardUIModule.a.LJII;
                    View view = eCProductCardUIModule.getView();
                    if (view != null && C0OEQ.LIZIZ(str2)) {
                        String str3 = null;
                        if (eventParams != null) {
                            str3 = eventParams.get("is_replay_default_product");
                            str = eventParams.get("replay_type");
                        } else {
                            str = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("a1.b3390.c8362.d30754_i");
                        sb.append(ironIndex);
                        C0OG0.LJ("click_blank", ProfileManager.VERSION, str3, str, StringBuilderCache.release(sb), BtmSDK.INSTANCE.getPageId(PageFinder.via(view)));
                    }
                    iItemListHandler.LLLZIIL(promotion);
                }
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final boolean LJIIIZ(View view, C0OP6 c0op6) {
                ILivePromotionCardContainerHandler.DefaultImpls.LIZ(view, c0op6);
                return false;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void getPromotionById(String str, int i, boolean z) {
                ILivePromotionCardContainerHandler.DefaultImpls.getPromotionById(this, str, i, z);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            @Deprecated(message = "临时兼容，二期改为动态可配")
            public final <T> T getSceneStyle(ILivePromotionCardContainerHandler.Scene scene, KClass<T> kClass, Context context2) {
                return (T) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle(this, scene, kClass, context2);
            }
        };
        IDispatcherListener iDispatcherListener = new IDispatcherListener() { // from class: X.0OHZ
            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LIZLLL() {
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LJFF() {
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LJIIJ() {
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void afterOpenPromotionDetail() {
                IDispatcherListener.DefaultImpls.afterOpenPromotionDetail(this);
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void beforeOpenLandscapeLotteryPanel() {
                IDispatcherListener.DefaultImpls.beforeOpenLandscapeLotteryPanel(this);
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void checkSkuError(ECUIPromotion eCUIPromotion) {
                IDispatcherListener.DefaultImpls.checkSkuError(this, eCUIPromotion);
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final boolean LJ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LIZ(PromotionParams promotionParams, String str) {
                IDispatcherListener.DefaultImpls.LIZ(str, promotionParams);
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LIZJ(Context context2, BtmModel btmModel) {
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LJIIIIZZ(Context context2, BtmModel btmModel) {
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final boolean LJIIIZ(String clickArea, BtmModel btmModel) {
                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                return false;
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LIZIZ(PromotionParams promotionParams, String clickArea) {
                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final Map<String, String> appendClickProductEventParams(String eventName, Map<String, String> eventParams) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                if (C0OEQ.LIZIZ(this.LIZ.a.LJII)) {
                    Map<String, String> showProductEventParams = this.LIZ.a.LJIIIIZZ.getShowProductEventParams();
                    if (showProductEventParams == null) {
                        showProductEventParams = MapsKt__MapsKt.emptyMap();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : showProductEventParams.entrySet()) {
                        if (entry.getValue().length() > 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return linkedHashMap;
                }
                return IDispatcherListener.DefaultImpls.appendClickProductEventParams(this, eventName, eventParams);
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final void LJI(String clickArea, C0OP6 promotion, BtmItemBuilder btmItemBuilder) {
                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                Intrinsics.checkNotNullParameter(promotion, "promotion");
            }

            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
            public final boolean LJII(Context context2, BtmModel btmModel, boolean z) {
                ReplayParams replayExtraParams;
                Boolean boolIsFromProductDetail;
                Intrinsics.checkNotNullParameter(context2, "context");
                if (!C0OEQ.LIZIZ(this.LIZ.a.LJII) || (replayExtraParams = this.LIZ.a.LJIIIIZZ.getReplayExtraParams()) == null || (boolIsFromProductDetail = replayExtraParams.isFromProductDetail()) == null || !boolIsFromProductDetail.booleanValue() || !LiveSettingKeys.getEC_LIVE_PLAYBACK_DETAIL_CLOSE_PAGE()) {
                    return false;
                }
                C0OEQ.LIZJ().i("[ECProductCardUIModule onCreateView]close replayback, isFromProductDetail ");
                PluginHelper.getActivity(context2).finish();
                return true;
            }
        };
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            if (C0OEQ.LIZIZ(this.a.LJII)) {
                iReportEventIntercept = new IReportEventIntercept() { // from class: X.0OH9
                    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept
                    public final boolean LIZ(String eventName, Map<String, String> eventParams, String str, C0OP6 c0op6, Function3<? super String, ? super Map<String, String>, ? super String, Unit> save) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                        Intrinsics.checkNotNullParameter(save, "save");
                        if (!Intrinsics.areEqual(eventName, "livesdk_show_product")) {
                            return false;
                        }
                        Map<String, String> clickProductEventParams = this.LIZ.a.LJIIIIZZ.getClickProductEventParams();
                        if (clickProductEventParams == null) {
                            clickProductEventParams = MapsKt__MapsKt.emptyMap();
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : clickProductEventParams.entrySet()) {
                            if (entry.getValue().length() > 0) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                        mutableMap.putAll(eventParams);
                        save.invoke(eventName, mutableMap, str);
                        return true;
                    }
                };
            } else {
                iReportEventIntercept = null;
            }
            ILivePromotionCard iLivePromotionCardCreatePromotionCard = iLiveCommerceService.createPromotionCard(viewGroup, new LivePromotionCardArgument(btmInfo, iLivePromotionCardContainerHandler, iDispatcherListener, iReportEventIntercept, this.a.LIZJ), false);
            if (iLivePromotionCardCreatePromotionCard != null) {
                String enterFrom = this.a.LJII;
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                IPromotionUIConfig.Companion.getClass();
                iLivePromotionCardCreatePromotionCard.updateUIConfig(new UIConfigFactory(IPromotionUIConfig.Companion.LIZ().a).module(PromotionCardModuleName.Title, AFLambdaS368S0000000_14.get$arr$(37)).module(PromotionCardModuleName.ImageAreaModule, AFLambdaS368S0000000_14.get$arr$(39)).module(PromotionCardModuleName.ImageAreaIndex, AFLambdaS368S0000000_14.get$arr$(42)).module(PromotionCardModuleName.BottomModule, AFLambdaS368S0000000_14.get$arr$(43)).module(PromotionCardModuleName.InfoAreaModule, new ALambdaS65S1000000_14(enterFrom, 2)).module(PromotionCardModuleName.Parent, AFLambdaS368S0000000_14.get$arr$(46)).build());
                this.b = iLivePromotionCardCreatePromotionCard;
            }
        }
        ILivePromotionCard iLivePromotionCard = this.b;
        if (iLivePromotionCard != null) {
            return ILivePromotionCard.DefaultImpls.getView$default(iLivePromotionCard, null, 1, null);
        }
        ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "[ECProductCardUIModule onCreateView] createNewPromotionListItem error", null, 2, null);
        return new FrameLayout(context);
    }
}
