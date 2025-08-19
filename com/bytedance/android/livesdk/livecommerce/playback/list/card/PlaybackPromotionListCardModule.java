package com.bytedance.android.livesdk.livecommerce.playback.list.card;

import X.C0OEQ;
import X.C0OPA;
import X.C620420OEz;
import X.C624190OTm;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.IItemListHandler;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene;
import com.bytedance.android.livesdk.livecommerce.skin.ECLiveListSkinUIHelper;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListCardModule extends QUIModule {
    public final C620420OEz a;
    public ILivePromotionCard b;
    public final List<IItemListHandler> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlaybackPromotionListCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new PlaybackPromotionListCardPresenter(this, this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackPromotionListCardModule(C620420OEz params) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.c = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ILivePromotionCard iLivePromotionCardCreatePromotionCard;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        LivePromotionCardArgument.BtmInfo btmInfo = new LivePromotionCardArgument.BtmInfo(IBTMInfo.DefaultImpls.getItemBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getAddCartBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getStepperBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getButtonBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getMatchingBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getSimpleSkuBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getGivenProductBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.getPlayBackBtm$default(this.a.LIZIZ, null, 1, null), IBTMInfo.DefaultImpls.get3DBtm$default(this.a.LIZIZ, null, 1, null), null, null, true, 1536, null);
        final C0OPA c0opa = new ECLiveListSkinUIHelper(CollectionsKt__CollectionsJVMKt.listOf("live_design_upgrade_button"), null).LIZLLL;
        ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler = new ILivePromotionCardContainerHandler() { // from class: X.0OII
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
            public final void LIZIZ(C0OP6 promotion) {
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                Iterator<IItemListHandler> it = this.LIZ.c.iterator();
                while (it.hasNext()) {
                    it.next().LLLZIIL(promotion);
                }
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
            public final boolean LJIIIZ(View view, C0OP6 c0op6) {
                ILivePromotionCardContainerHandler.DefaultImpls.LIZ(view, c0op6);
                return false;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void getPromotionById(String str, int i, boolean z) {
                ILivePromotionCardContainerHandler.DefaultImpls.getPromotionById(this, str, i, z);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final <T> T getSceneStyle(ILivePromotionCardContainerHandler.Scene scene, KClass<T> type, Context context2) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(type, "type");
                if (scene == ILivePromotionCardContainerHandler.Scene.ExplainPromotionBackground && Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Drawable.class))) {
                    T t2 = (T) c0opa.LJIIIIZZ();
                    if (t2 != null) {
                        return t2;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.ExplainBarWaveIcon) {
                    T t3 = (T) c0opa.LJJIFFI();
                    if (t3 != null) {
                        return t3;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperTextColor) {
                    T t4 = (T) c0opa.LJIILL();
                    if (t4 != null) {
                        return t4;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperTextSize) {
                    T t5 = (T) c0opa.LJIILIIL();
                    if (t5 != null) {
                        return t5;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperAddEnabledImageUrl) {
                    T t6 = (T) c0opa.LJIJJLI(true);
                    if (t6 != null) {
                        return t6;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperAddDisabledImageUrl) {
                    T t7 = (T) c0opa.LJIJJLI(false);
                    if (t7 != null) {
                        return t7;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperSubImageUrl) {
                    T t8 = (T) c0opa.LJJII();
                    if (t8 != null) {
                        return t8;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.AddCartIconEnabled) {
                    T t9 = (T) c0opa.LJJIIZ(true);
                    if (t9 != null) {
                        return t9;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.AddCartIconDisabled) {
                    T t10 = (T) c0opa.LJJIIZ(false);
                    if (t10 != null) {
                        return t10;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.BuyBtnBgEnabled) {
                    T t11 = (T) c0opa.LJIIJ(true);
                    if (t11 != null) {
                        return t11;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.BuyBtnBgDisabled) {
                    T t12 = (T) c0opa.LJIIJ(false);
                    if (t12 != null) {
                        return t12;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.SimilarBtnBgEnabled) {
                    T t13 = (T) c0opa.LJII();
                    if (t13 != null) {
                        return t13;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.SimilarBtnTextColorEnabled) {
                    T t14 = (T) c0opa.LIZ();
                    if (t14 != null) {
                        return t14;
                    }
                } else if (scene == ILivePromotionCardContainerHandler.Scene.BuyBtnTextColor) {
                    T t15 = (T) c0opa.LIZLLL();
                    if (t15 != null) {
                        return t15;
                    }
                } else {
                    return (T) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle(this, scene, type, context2);
                }
                return null;
            }
        };
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null && (iLivePromotionCardCreatePromotionCard = iLiveCommerceService.createPromotionCard(frameLayout, new LivePromotionCardArgument(btmInfo, iLivePromotionCardContainerHandler, null, null, new ECEventHistoryMap()), false)) != null) {
            C624190OTm.LIZ(iLivePromotionCardCreatePromotionCard, LivePromotionListScene.NORMAL, 0, c0opa, null, AFLambdaS368S0000000_14.get$arr$(65));
            this.b = iLivePromotionCardCreatePromotionCard;
        }
        ILivePromotionCard iLivePromotionCard = this.b;
        if (iLivePromotionCard != null) {
            return ILivePromotionCard.DefaultImpls.getView$default(iLivePromotionCard, null, 1, null);
        }
        ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "[PlaybackPromotionListCardModule onCreateView] createNewPromotionListItem error", null, 2, null);
        return new FrameLayout(context);
    }
}
