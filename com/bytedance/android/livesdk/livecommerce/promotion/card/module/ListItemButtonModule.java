package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0OE5;
import X.C0OOF;
import X.C0XNL;
import X.C2214481Bf1;
import X.C321390Cc2;
import X.C346360DbD;
import X.C357840Dtj;
import X.C621580OJl;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.PurchasingIntentionActionEvent;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPingGroup;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionLiveListConfig;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.StepperActionType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ListItemButtonModule extends C346360DbD {
    public static final /* synthetic */ int l = 0;
    public PromotionCardItem b;
    public LivePromotionCardArgs c;
    public final ImageView d;
    public final TextView e;
    public final View f;
    public final ECDraweeView g;
    public final TextView h;
    public final ECDraweeView i;
    public boolean j;
    public final int k;

    public final boolean LJ() {
        PromotionCardItem promotionCardItem = this.b;
        if (promotionCardItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem = null;
        }
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        if (eCUIPromotion.getCanAddShopCart() && eCUIPromotion.isOnSale() && TextUtils.isEmpty(eCUIPromotion.flashIcon)) {
            return true;
        }
        return false;
    }

    public final void setArgument(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.c = argument;
    }

    @Override // X.C346360DbD, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemButtonModule", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemButtonModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBuyButtonForSimilarStyle(boolean z) {
        ILivePromotionCardContainerHandler containerHandler;
        Integer num;
        ILivePromotionCardContainerHandler containerHandler2;
        Drawable drawable;
        if (z) {
            TextView textView = this.e;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a21));
            TextView textView2 = this.e;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setBackgroundColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061a0b));
        } else {
            TextView textView3 = this.e;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061928));
            TextView textView4 = this.e;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setBackgroundColor(PluginResourcesKt.color(context4, R.color.__res_0x7f060ab3));
        }
        LivePromotionCardArgs livePromotionCardArgs = this.c;
        if (livePromotionCardArgs != null && (containerHandler2 = livePromotionCardArgs.getContainerHandler()) != null && (drawable = (Drawable) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler2, ILivePromotionCardContainerHandler.Scene.SimilarBtnBgEnabled, Reflection.getOrCreateKotlinClass(Drawable.class), null, 4, null)) != null) {
            this.e.setBackground(drawable);
        }
        LivePromotionCardArgs livePromotionCardArgs2 = this.c;
        if (livePromotionCardArgs2 != null && (containerHandler = livePromotionCardArgs2.getContainerHandler()) != null && (num = (Integer) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler, ILivePromotionCardContainerHandler.Scene.SimilarBtnTextColorEnabled, Reflection.getOrCreateKotlinClass(Integer.TYPE), null, 4, null)) != null) {
            this.e.setTextColor(num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.ec.model.response.StepperActionType r18) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule.LIZJ(com.bytedance.android.ec.model.response.StepperActionType):void");
    }

    public final void LJII(ECUIPromotion eCUIPromotion) {
        ILivePromotionCardContainerHandler containerHandler;
        String str;
        ILivePromotionCardContainerHandler containerHandler2;
        String str2;
        ILivePromotionCardContainerHandler containerHandler3;
        String str3;
        ILivePromotionCardContainerHandler containerHandler4;
        this.f.setVisibility(0);
        this.e.setVisibility(8);
        this.d.setVisibility(8);
        ECPromotionCartStepperInfo eCPromotionCartStepperInfo = eCUIPromotion.stepperInfo;
        if (eCPromotionCartStepperInfo != null) {
            LivePromotionCardArgs livePromotionCardArgs = this.c;
            if (livePromotionCardArgs != null && (containerHandler4 = livePromotionCardArgs.getContainerHandler()) != null) {
                Boolean boolValueOf = Boolean.valueOf(containerHandler4.getDecision(Decision.ADJUST_INSTANT_FUSION));
                if (boolValueOf.booleanValue()) {
                    boolValueOf.booleanValue();
                    ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
                    layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(22);
                    layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(22);
                    ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
                    layoutParams2.width = UtilityKotlinExtentionsKt.LIZJ(22);
                    layoutParams2.height = UtilityKotlinExtentionsKt.LIZJ(22);
                }
            }
            if (eCPromotionCartStepperInfo.getCartNum() > 0) {
                this.g.setVisibility(0);
                this.h.setVisibility(0);
                String text = String.valueOf(eCPromotionCartStepperInfo.getCartNum());
                int i = C0OE5.LIZ;
                float textSize = this.h.getTextSize();
                Intrinsics.checkNotNullParameter(text, "text");
                Paint paint = new Paint();
                paint.setTextSize(textSize);
                if (paint.measureText(text) >= this.h.getLayoutParams().width || ((int) this.h.getTextSize()) != C0OE5.LIZIZ(this.k)) {
                    C0OE5.LIZ(this.k, 8, this.h.getLayoutParams().width, text, this.h, 0);
                }
                this.h.setText(String.valueOf(eCPromotionCartStepperInfo.getCartNum()));
            } else {
                this.g.setVisibility(8);
                this.h.setVisibility(8);
            }
            if (!eCPromotionCartStepperInfo.getDisableStepper()) {
                LivePromotionCardArgs livePromotionCardArgs2 = this.c;
                if (livePromotionCardArgs2 != null && (containerHandler3 = livePromotionCardArgs2.getContainerHandler()) != null && (str3 = (String) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler3, ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperAddEnabledImageUrl, Reflection.getOrCreateKotlinClass(String.class), null, 4, null)) != null && str3.length() > 0) {
                    ImageHelper.LJ(this.i, str3, null, null, null, 120);
                } else {
                    ImageHelper.LJ(this.i, UriUtil.getUriForResourceId(R.drawable.__res_0x7f0819ca).toString(), null, null, null, 120);
                }
            } else {
                LivePromotionCardArgs livePromotionCardArgs3 = this.c;
                if (livePromotionCardArgs3 != null && (containerHandler = livePromotionCardArgs3.getContainerHandler()) != null && (str = (String) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler, ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperAddDisabledImageUrl, Reflection.getOrCreateKotlinClass(String.class), null, 4, null)) != null && str.length() > 0) {
                    ImageHelper.LJ(this.i, str, null, null, null, 120);
                } else {
                    ImageHelper.LJ(this.i, UriUtil.getUriForResourceId(R.drawable.__res_0x7f0819cb).toString(), null, null, null, 120);
                }
            }
            LivePromotionCardArgs livePromotionCardArgs4 = this.c;
            if (livePromotionCardArgs4 != null && (containerHandler2 = livePromotionCardArgs4.getContainerHandler()) != null && (str2 = (String) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler2, ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperSubImageUrl, Reflection.getOrCreateKotlinClass(String.class), null, 4, null)) != null && str2.length() > 0) {
                ImageHelper.LJ(this.g, str2, null, null, null, 120);
            } else {
                ImageHelper.LJ(this.g, UriUtil.getUriForResourceId(R.drawable.__res_0x7f0819cc).toString(), null, null, null, 120);
            }
        }
    }

    public final void LIZLLL(View v) {
        String strAppendIndexIfInList;
        IPromotionJumpDispatcher iPromotionJumpDispatcher;
        Pair<Integer, Integer> pairLIZLLL;
        ILivePromotionCardContainerHandler containerHandler;
        LivePromotionCardArgument.BtmInfo btmInfo;
        String strAppendIndexIfInList2;
        LivePromotionCardArgument.BtmInfo btmInfo2;
        String strAppendIndexIfInList3;
        boolean z;
        IPromotionJumpDispatcher iPromotionJumpDispatcher2;
        Pair<Integer, Integer> pairLIZLLL2;
        ILivePromotionCardContainerHandler containerHandler2;
        IECUserTrackerMarketingService marketingService;
        PromotionListEventActionImpl promotionListEventActionImpl;
        LivePromotionCardArgument.BtmInfo btmInfo3;
        ILivePromotionCardContainerHandler containerHandler3;
        Intrinsics.checkNotNullParameter(v, "v");
        PromotionCardItem promotionCardItem = this.b;
        if (promotionCardItem == null) {
            return;
        }
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        EventBusWrapper.post(new PurchasingIntentionActionEvent());
        int ironIndex = eCUIPromotion.getIronIndex();
        LivePromotionCardArgs livePromotionCardArgs = this.c;
        if (livePromotionCardArgs != null && (containerHandler3 = livePromotionCardArgs.getContainerHandler()) != null) {
            containerHandler3.LIZ(eCUIPromotion.getProductId());
        }
        if (Intrinsics.areEqual(v, this.g)) {
            LIZJ(StepperActionType.STEPPER_SUB);
            return;
        }
        if (Intrinsics.areEqual(v, this.i)) {
            LIZJ(StepperActionType.STEPPER_ADD);
            return;
        }
        String strCreateBtmId = "";
        if (Intrinsics.areEqual(v, this.d)) {
            LivePromotionCardArgs livePromotionCardArgs2 = this.c;
            if (livePromotionCardArgs2 != null && (btmInfo3 = livePromotionCardArgs2.getBtmInfo()) != null) {
                strAppendIndexIfInList3 = btmInfo3.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule$doClick$btm$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((LivePromotionCardArgument.BtmInfo) obj).getAddCartBtm();
                    }
                }, ironIndex);
                if (strAppendIndexIfInList3 != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strAppendIndexIfInList3, Boolean.FALSE);
                    btmItemBuilder.withView(this.d);
                    strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                }
            } else {
                strAppendIndexIfInList3 = null;
            }
            LivePromotionCardArgs livePromotionCardArgs3 = this.c;
            if (livePromotionCardArgs3 != null && (promotionListEventActionImpl = livePromotionCardArgs3.LJII) != null) {
                PromotionCardItem promotionCardItem2 = this.b;
                if (promotionCardItem2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
                    promotionCardItem2 = null;
                }
                promotionListEventActionImpl.LJ(promotionCardItem2.a.b, true, strAppendIndexIfInList3, strCreateBtmId);
            }
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("live_add_cart_from_cart_pendant", PostActionType.DO, "live");
            }
            if (eCUIPromotion.getCanAddShopCart() && eCUIPromotion.isOnSale() && TextUtils.isEmpty(eCUIPromotion.flashIcon)) {
                z = true;
            } else {
                z = false;
            }
            C2214481Bf1.LIZ.getClass();
            C2214481Bf1.LIZ("Live").LIZLLL(MapsKt__MapsKt.mapOf(TuplesKt.to("button_enabled", String.valueOf(z)), TuplesKt.to("promotion_id", eCUIPromotion.getPromotionId()), TuplesKt.to("product_id", eCUIPromotion.getProductId())), "good_list", "cell_add_cart");
            if (z) {
                BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) this.d), strAppendIndexIfInList3);
                LivePromotionCardArgs livePromotionCardArgs4 = this.c;
                if (livePromotionCardArgs4 != null && (iPromotionJumpDispatcher2 = livePromotionCardArgs4.LJI) != null) {
                    Context context = getContext();
                    PromotionCardItem promotionCardItem3 = this.b;
                    if (promotionCardItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
                        promotionCardItem3 = null;
                    }
                    PromotionParams promotionParams = promotionCardItem3.a.b;
                    ListItemButtonModule$addCartListener$1 listItemButtonModule$addCartListener$1 = new ListItemButtonModule$addCartListener$1(this);
                    ImageView imageView = this.d;
                    LivePromotionCardArgs livePromotionCardArgs5 = this.c;
                    if (livePromotionCardArgs5 != null && (containerHandler2 = livePromotionCardArgs5.getContainerHandler()) != null) {
                        pairLIZLLL2 = containerHandler2.LIZLLL();
                    } else {
                        pairLIZLLL2 = null;
                    }
                    iPromotionJumpDispatcher2.LJFF(context, promotionParams, btmModelLIZLLL, listItemButtonModule$addCartListener$1, imageView, pairLIZLLL2);
                    return;
                }
                return;
            }
            if (eCUIPromotion.getCanAddShopCart() && TextUtils.isEmpty(eCUIPromotion.flashIcon)) {
                return;
            }
            Context context2 = getContext();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            UIUtils.displayToast(context2, PluginResourcesKt.string(context3, R.string.__res_0x7f112710));
            return;
        }
        if (!Intrinsics.areEqual(v, this.e)) {
            return;
        }
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Live").LIZLLL(MapsKt__MapsKt.mapOf(TuplesKt.to("button_enabled", String.valueOf(!this.j)), TuplesKt.to("promotion_id", eCUIPromotion.getPromotionId()), TuplesKt.to("product_id", eCUIPromotion.getProductId())), "good_list", "cell_action_button");
        if (!this.j) {
            LivePromotionCardArgs livePromotionCardArgs6 = this.c;
            if (livePromotionCardArgs6 != null) {
                PromotionCardItem promotionCardItem4 = this.b;
                if (promotionCardItem4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
                    promotionCardItem4 = null;
                }
                C621580OJl c621580OJl = promotionCardItem4.a;
                LivePromotionCardArgs livePromotionCardArgs7 = this.c;
                if (livePromotionCardArgs7 != null && (btmInfo2 = livePromotionCardArgs7.getBtmInfo()) != null) {
                    ListItemButtonModule$reportClickInvalidProductEvent$1 listItemButtonModule$reportClickInvalidProductEvent$1 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule$reportClickInvalidProductEvent$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((LivePromotionCardArgument.BtmInfo) obj).getButtonBtm();
                        }
                    };
                    PromotionCardItem promotionCardItem5 = this.b;
                    if (promotionCardItem5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
                        promotionCardItem5 = null;
                    }
                    strAppendIndexIfInList2 = btmInfo2.appendIndexIfInList(listItemButtonModule$reportClickInvalidProductEvent$1, promotionCardItem5.a.a.getIronIndex());
                } else {
                    strAppendIndexIfInList2 = null;
                }
                livePromotionCardArgs6.LIZ(c621580OJl, "button", false, strAppendIndexIfInList2, null, v);
                return;
            }
            return;
        }
        LivePromotionCardArgs livePromotionCardArgs8 = this.c;
        if (livePromotionCardArgs8 != null && (btmInfo = livePromotionCardArgs8.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule$doClick$btm$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getButtonBtm();
                }
            }, ironIndex);
        } else {
            strAppendIndexIfInList = null;
        }
        if (strAppendIndexIfInList != null) {
            strCreateBtmId = strAppendIndexIfInList;
        }
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(strCreateBtmId, Boolean.TRUE);
        btmItemBuilder2.withView(this.e);
        BtmModel btmModelLIZLLL2 = BtmUtilsKt.LIZLLL(PageFinder.via((View) this.e), strAppendIndexIfInList);
        LivePromotionCardArgs livePromotionCardArgs9 = this.c;
        if (livePromotionCardArgs9 == null || (iPromotionJumpDispatcher = livePromotionCardArgs9.LJI) == null) {
            return;
        }
        PromotionCardItem promotionCardItem6 = this.b;
        if (promotionCardItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem6 = null;
        }
        C621580OJl c621580OJl2 = promotionCardItem6.a;
        IPromotionJumpDispatcher.LIZ.getClass();
        livePromotionCardArgs9.LIZ(c621580OJl2, "button", C0OOF.LIZ(eCUIPromotion, "button"), strAppendIndexIfInList, btmItemBuilder2, this.e);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        PromotionCardItem promotionCardItem7 = this.b;
        if (promotionCardItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem7 = null;
        }
        PromotionParams promotionParams2 = promotionCardItem7.a.b;
        TextView textView = this.e;
        LivePromotionCardArgs livePromotionCardArgs10 = this.c;
        if (livePromotionCardArgs10 != null && (containerHandler = livePromotionCardArgs10.getContainerHandler()) != null) {
            pairLIZLLL = containerHandler.LIZLLL();
        } else {
            pairLIZLLL = null;
        }
        new ALambdaS539S0200000_14(eCUIPromotion, this, 29);
        iPromotionJumpDispatcher.LJII(context4, "button", promotionParams2, btmModelLIZLLL2, null, textView, pairLIZLLL);
    }

    public final void LIZIZ(PromotionCardItem promotionCardItem) {
        boolean z;
        boolean z2;
        Integer status;
        int iIntValue;
        boolean z3;
        ECUIPingGroup eCUIPingGroup;
        boolean z4;
        int iIntValue2;
        ILivePromotionCardContainerHandler containerHandler;
        Integer num;
        ILivePromotionCardContainerHandler containerHandler2;
        Drawable drawable;
        ILivePromotionCardContainerHandler containerHandler3;
        Drawable drawable2;
        ILivePromotionCardContainerHandler containerHandler4;
        Integer num2;
        boolean similarNewDesign;
        PromotionListEventActionImpl promotionListEventActionImpl;
        ILivePromotionCardContainerHandler containerHandler5;
        Drawable drawable3;
        ILivePromotionCardContainerHandler containerHandler6;
        Drawable drawable4;
        ILivePromotionCardContainerHandler containerHandler7;
        Integer num3;
        ILivePromotionCardContainerHandler containerHandler8;
        Integer num4;
        ILivePromotionCardContainerHandler containerHandler9;
        Drawable drawable5;
        ILivePromotionCardContainerHandler containerHandler10;
        Integer num5;
        ILivePromotionCardContainerHandler containerHandler11;
        Integer num6;
        Intrinsics.checkNotNullParameter(promotionCardItem, "promotionCardItem");
        this.b = promotionCardItem;
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        IPromotionUIConfig.Style styleLIZ = promotionCardItem.c.LIZ(PromotionCardModuleName.AddCartModule);
        if (styleLIZ != null) {
            UIConfigHelper.LIZLLL(this.d, styleLIZ);
        }
        IPromotionUIConfig.Style styleLIZ2 = promotionCardItem.c.LIZ(PromotionCardModuleName.BuyModule);
        if (styleLIZ2 != null) {
            UIConfigHelper.LIZLLL(this.e, styleLIZ2);
        }
        IPromotionUIConfig.Style styleLIZ3 = promotionCardItem.c.LIZ(PromotionCardModuleName.ButtonAreaModule);
        if (styleLIZ3 != null) {
            UIConfigHelper.LIZLLL(this, styleLIZ3);
        }
        String buttonLabel = null;
        PromotionCardItem promotionCardItem2 = null;
        String similarLabel = null;
        buttonText = null;
        String buttonText = null;
        String buttonLabel2 = null;
        boolean z5 = true;
        if (eCUIPromotion.shouldShowStepper()) {
            LJII(eCUIPromotion);
            PromotionCardItem promotionCardItem3 = this.b;
            if (promotionCardItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            } else {
                promotionCardItem2 = promotionCardItem3;
            }
            ECUIPromotion eCUIPromotion2 = promotionCardItem2.a.a;
            LivePromotionCardArgs livePromotionCardArgs = this.c;
            if (livePromotionCardArgs != null && (containerHandler11 = livePromotionCardArgs.getContainerHandler()) != null && (num6 = (Integer) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler11, ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperTextColor, Reflection.getOrCreateKotlinClass(Integer.TYPE), null, 4, null)) != null) {
                this.h.setTextColor(num6.intValue());
            }
            LivePromotionCardArgs livePromotionCardArgs2 = this.c;
            if (livePromotionCardArgs2 != null && (containerHandler10 = livePromotionCardArgs2.getContainerHandler()) != null && (num5 = (Integer) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler10, ILivePromotionCardContainerHandler.Scene.InstantRetailShopStepperTextSize, Reflection.getOrCreateKotlinClass(Integer.TYPE), null, 4, null)) != null) {
                this.h.setTextSize(num5.intValue());
            }
            if (this.e.getVisibility() == 0) {
                if (eCUIPromotion2.shouldShowFindSimilarWithOtherStore()) {
                    LivePromotionCardArgs livePromotionCardArgs3 = this.c;
                    if (livePromotionCardArgs3 != null && (containerHandler9 = livePromotionCardArgs3.getContainerHandler()) != null && (drawable5 = (Drawable) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler9, ILivePromotionCardContainerHandler.Scene.SimilarBtnBgEnabled, Reflection.getOrCreateKotlinClass(Drawable.class), null, 4, null)) != null) {
                        this.e.setBackground(drawable5);
                    }
                } else if (!eCUIPromotion2.shouldShowFindSimilar()) {
                    if (this.j) {
                        LivePromotionCardArgs livePromotionCardArgs4 = this.c;
                        if (livePromotionCardArgs4 != null && (containerHandler6 = livePromotionCardArgs4.getContainerHandler()) != null && (drawable4 = (Drawable) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler6, ILivePromotionCardContainerHandler.Scene.BuyBtnBgEnabled, Reflection.getOrCreateKotlinClass(Drawable.class), null, 4, null)) != null) {
                            this.e.setBackground(drawable4);
                        }
                    } else {
                        LivePromotionCardArgs livePromotionCardArgs5 = this.c;
                        if (livePromotionCardArgs5 != null && (containerHandler5 = livePromotionCardArgs5.getContainerHandler()) != null && (drawable3 = (Drawable) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler5, ILivePromotionCardContainerHandler.Scene.BuyBtnBgDisabled, Reflection.getOrCreateKotlinClass(Drawable.class), null, 4, null)) != null) {
                            this.e.setBackground(drawable3);
                        }
                    }
                }
                if (eCUIPromotion2.shouldShowFindSimilarWithOtherStore()) {
                    LivePromotionCardArgs livePromotionCardArgs6 = this.c;
                    if (livePromotionCardArgs6 != null && (containerHandler8 = livePromotionCardArgs6.getContainerHandler()) != null && (num4 = (Integer) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler8, ILivePromotionCardContainerHandler.Scene.SimilarBtnTextColorEnabled, Reflection.getOrCreateKotlinClass(Integer.TYPE), null, 4, null)) != null) {
                        this.e.setTextColor(num4.intValue());
                        return;
                    }
                    return;
                }
                LivePromotionCardArgs livePromotionCardArgs7 = this.c;
                if (livePromotionCardArgs7 == null || (containerHandler7 = livePromotionCardArgs7.getContainerHandler()) == null || (num3 = (Integer) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler7, ILivePromotionCardContainerHandler.Scene.BuyBtnTextColor, Reflection.getOrCreateKotlinClass(Integer.TYPE), null, 4, null)) == null) {
                    return;
                }
                this.e.setTextColor(num3.intValue());
                return;
            }
            return;
        }
        this.f.setVisibility(8);
        ECUIPromotion eCUIPromotion3 = promotionCardItem.a.a;
        this.e.setVisibility(0);
        TextView textView = this.e;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f060acb));
        if (eCUIPromotion3.shouldShowFindSimilar()) {
            ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig = eCUIPromotion3.getClientData().LJII;
            if (eCUIPromotionLiveListConfig != null) {
                similarLabel = eCUIPromotionLiveListConfig.getSimilarLabel();
            }
            LJFF(eCUIPromotion3, similarLabel);
            LJI(true, false);
            ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig2 = eCUIPromotion3.getClientData().LJII;
            if (eCUIPromotionLiveListConfig2 != null) {
                similarNewDesign = eCUIPromotionLiveListConfig2.getSimilarNewDesign();
            } else {
                similarNewDesign = false;
            }
            setBuyButtonForSimilarStyle(similarNewDesign);
            LivePromotionCardArgs livePromotionCardArgs8 = this.c;
            if (livePromotionCardArgs8 != null && (promotionListEventActionImpl = livePromotionCardArgs8.LJII) != null) {
                promotionListEventActionImpl.LJII(promotionCardItem.a.b);
            }
        } else {
            ECUICampaign campaign = eCUIPromotion3.getCampaign();
            if (campaign != null && Intrinsics.areEqual(campaign.isPreSale(), Boolean.TRUE)) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LJFF(eCUIPromotion3, PluginResourcesKt.string(context2, R.string.__res_0x7f112897));
                if (eCUIPromotion3.isOnSale() && eCUIPromotion3.isCampaignActive()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                LJI(z4, false);
            } else {
                ECUICampaign campaign2 = eCUIPromotion3.getCampaign();
                if (campaign2 != null && Intrinsics.areEqual(campaign2.isGroup(), Boolean.TRUE)) {
                    ECUICampaign campaign3 = eCUIPromotion3.getCampaign();
                    if (campaign3 != null && (eCUIPingGroup = campaign3.groupData) != null) {
                        buttonText = eCUIPingGroup.getButtonText();
                    }
                    LJFF(eCUIPromotion3, buttonText);
                    LJI(eCUIPromotion3.isOnSale(), false);
                } else if (eCUIPromotion3.isLottery()) {
                    ECUILotteryInfo lotteryInfo = eCUIPromotion3.getLotteryInfo();
                    if (lotteryInfo != null) {
                        buttonLabel2 = lotteryInfo.getButtonLabel();
                    }
                    LJFF(eCUIPromotion3, buttonLabel2);
                    ECUILotteryInfo lotteryInfo2 = eCUIPromotion3.getLotteryInfo();
                    if (lotteryInfo2 != null && lotteryInfo2.isButtonGray()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    LJI(!z3, false);
                } else if (eCUIPromotion3.isAuction()) {
                    ECPromotionAuctionInfo auctionInfo = eCUIPromotion3.getAuctionInfo();
                    if (auctionInfo != null) {
                        buttonLabel = auctionInfo.getButtonLabel();
                    }
                    LJFF(eCUIPromotion3, buttonLabel);
                    ECPromotionAuctionInfo auctionInfo2 = eCUIPromotion3.getAuctionInfo();
                    if (auctionInfo2 != null && (status = auctionInfo2.getStatus()) != null && (((iIntValue = status.intValue()) == 1 || iIntValue == 2) && eCUIPromotion3.getStatus() != 10000)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LJI(z2, false);
                } else if (eCUIPromotion3.isPreheat()) {
                    LJFF(eCUIPromotion3, eCUIPromotion3.buttonLabel);
                    LJI(false, false);
                } else {
                    ECPromotion.ReservationInfo reservationInfo = eCUIPromotion3.reservationInfo;
                    if (reservationInfo != null && reservationInfo.buttonLabel != null) {
                        if (reservationInfo.hasReserved != 1) {
                            if (eCUIPromotion3.getStatus() != 10000) {
                                z = true;
                            } else {
                                z = false;
                            }
                            LJI(z, false);
                            LJFF(eCUIPromotion3, eCUIPromotion3.reservationInfo.buttonLabel.get(LiveAudienceAvatarConfig.DEFAULT));
                        } else {
                            LJI(false, false);
                            LJFF(eCUIPromotion3, eCUIPromotion3.reservationInfo.buttonLabel.get("transparent"));
                        }
                    } else if (eCUIPromotion3.shouldCheckIfNotOnSale()) {
                        LJI(true, true);
                        if (eCUIPromotion3.shouldShowFindSimilarWithOtherStore()) {
                            setBuyButtonForSimilarStyle(true);
                        }
                        LJFF(eCUIPromotion3, eCUIPromotion3.buttonLabel);
                    } else {
                        LJFF(eCUIPromotion3, eCUIPromotion3.buttonLabel);
                        LJI(eCUIPromotion3.isOnSale(), false);
                    }
                }
            }
        }
        if (eCUIPromotion3.isInvalid()) {
            LJI(true, true);
        }
        TextView textView2 = this.e;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.e.getText());
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        sb.append(PluginResourcesKt.string(context3, R.string.__res_0x7f112746));
        textView2.setContentDescription(sb.toString());
        ECUIPromotion eCUIPromotion4 = promotionCardItem.a.a;
        if (eCUIPromotion4.canShowAddCart()) {
            this.d.setVisibility(0);
            if (eCUIPromotion4.getCanAddShopCart() && eCUIPromotion4.isOnSale() && TextUtils.isEmpty(eCUIPromotion4.flashIcon)) {
                iIntValue2 = R.drawable.__res_0x7f0819c6;
                LivePromotionCardArgs livePromotionCardArgs9 = this.c;
                if (livePromotionCardArgs9 != null && (containerHandler4 = livePromotionCardArgs9.getContainerHandler()) != null && (num2 = (Integer) containerHandler4.getSceneStyle(ILivePromotionCardContainerHandler.Scene.AddCartIconEnabled, Reflection.getOrCreateKotlinClass(Integer.TYPE), getContext())) != null) {
                    iIntValue2 = num2.intValue();
                }
            } else {
                z5 = false;
                iIntValue2 = R.drawable.__res_0x7f0819c7;
                LivePromotionCardArgs livePromotionCardArgs10 = this.c;
                if (livePromotionCardArgs10 != null && (containerHandler = livePromotionCardArgs10.getContainerHandler()) != null && (num = (Integer) containerHandler.getSceneStyle(ILivePromotionCardContainerHandler.Scene.AddCartIconDisabled, Reflection.getOrCreateKotlinClass(Integer.TYPE), getContext())) != null) {
                    iIntValue2 = num.intValue();
                }
            }
            this.d.setImageResource(iIntValue2);
            ImageView imageView = this.d;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            imageView.setBackgroundColor(PluginResourcesKt.color(context4, R.color.__res_0x7f061a07));
            if (z5) {
                LivePromotionCardArgs livePromotionCardArgs11 = this.c;
                if (livePromotionCardArgs11 == null || (containerHandler3 = livePromotionCardArgs11.getContainerHandler()) == null || (drawable2 = (Drawable) containerHandler3.getSceneStyle(ILivePromotionCardContainerHandler.Scene.AddCartBtnBgEnabled, Reflection.getOrCreateKotlinClass(Drawable.class), getContext())) == null) {
                    return;
                }
                this.d.setBackground(drawable2);
                return;
            }
            LivePromotionCardArgs livePromotionCardArgs12 = this.c;
            if (livePromotionCardArgs12 == null || (containerHandler2 = livePromotionCardArgs12.getContainerHandler()) == null || (drawable = (Drawable) containerHandler2.getSceneStyle(ILivePromotionCardContainerHandler.Scene.AddCartBtnBgDisabled, Reflection.getOrCreateKotlinClass(Drawable.class), getContext())) == null) {
                return;
            }
            this.d.setBackground(drawable);
            return;
        }
        this.d.setVisibility(8);
    }

    public final void LIZ(int i, String str) {
        if (str.length() > i) {
            this.e.setMaxLines(1);
            int i2 = C0OE5.LIZ;
            C0OE5.LIZ(12, 4, this.e.getLayoutParams().width, str, this.e, UtilityKotlinExtentionsKt.LIZJ(6) * 2);
        } else {
            this.e.setTextSize(12.0f);
        }
        this.e.setText(str);
    }

    public final void LJFF(ECUIPromotion eCUIPromotion, String str) {
        String str2;
        ILivePromotionCardContainerHandler containerHandler;
        Boolean bool;
        ILivePromotionCardContainerHandler containerHandler2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        eCUIPromotion.setCurrentLabel(str2);
        this.e.setText(str);
        LivePromotionCardArgs livePromotionCardArgs = this.c;
        if (livePromotionCardArgs != null && (containerHandler2 = livePromotionCardArgs.getContainerHandler()) != null) {
            Boolean boolValueOf = Boolean.valueOf(containerHandler2.getDecision(Decision.SHORTEN_BTN_INSTANT_FUSION));
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                if (str != null) {
                    LIZ(3, str);
                }
            }
        }
        LivePromotionCardArgs livePromotionCardArgs2 = this.c;
        if (livePromotionCardArgs2 != null && (containerHandler = livePromotionCardArgs2.getContainerHandler()) != null && (bool = (Boolean) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler, ILivePromotionCardContainerHandler.Scene.AddCartBtnLargeSize, Reflection.getOrCreateKotlinClass(Boolean.TYPE), null, 4, null)) != null && bool.booleanValue()) {
            bool.booleanValue();
            if (str != null) {
                LIZ(2, str);
            }
        }
    }

    public final void LJI(boolean z, boolean z2) {
        int i;
        ILivePromotionCardContainerHandler containerHandler;
        Drawable drawable;
        ILivePromotionCardContainerHandler containerHandler2;
        Drawable drawable2;
        TextView textView = this.e;
        if (z && !z2) {
            i = R.drawable.__res_0x7f0818a4;
        } else {
            i = R.drawable.__res_0x7f0818a5;
        }
        textView.setBackgroundResource(i);
        if (z && !z2) {
            LivePromotionCardArgs livePromotionCardArgs = this.c;
            if (livePromotionCardArgs != null && (containerHandler2 = livePromotionCardArgs.getContainerHandler()) != null && (drawable2 = (Drawable) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler2, ILivePromotionCardContainerHandler.Scene.BuyBtnBgEnabled, Reflection.getOrCreateKotlinClass(Drawable.class), null, 4, null)) != null) {
                this.e.setBackground(drawable2);
            }
        } else {
            LivePromotionCardArgs livePromotionCardArgs2 = this.c;
            if (livePromotionCardArgs2 != null && (containerHandler = livePromotionCardArgs2.getContainerHandler()) != null && (drawable = (Drawable) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler, ILivePromotionCardContainerHandler.Scene.BuyBtnBgDisabled, Reflection.getOrCreateKotlinClass(Drawable.class), null, 4, null)) != null) {
                this.e.setBackground(drawable);
            }
        }
        this.j = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemButtonModule(Context context, AttributeSet attributeSet) {
        Float f;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iFloatValue = 14;
        this.k = 14;
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d348a, this, true);
        setRadius(PluginResourcesKt.pluginResources(context).getDimension(R.dimen.__res_0x7f070a37));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2cp_res_0x7f0ab876);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c6y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ux_res_0x7f0ab50c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ECDraweeView eCDraweeView2 = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.i = eCDraweeView2;
        Object objLIZLLL = C357840Dtj.LIZLLL(Float.valueOf(textView2.getTextSize()));
        if ((objLIZLLL instanceof Float) && (f = (Float) objLIZLLL) != null) {
            iFloatValue = (int) f.floatValue();
        }
        this.k = iFloatValue;
        C321390Cc2.LIZIZ(imageView, null, null, new ALambdaS898S0100000_14(this, 124));
        C321390Cc2.LIZIZ(textView, null, "bind_key_live_promotion_list", new ALambdaS898S0100000_14(this, 125));
        C321390Cc2.LIZIZ(eCDraweeView, null, null, new ALambdaS898S0100000_14(this, 126));
        C321390Cc2.LIZIZ(eCDraweeView2, null, null, new ALambdaS898S0100000_14(this, NitaOptAB.OPEN_ALL));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView, new View.OnLongClickListener() { // from class: X.050U
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050U.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050U c050u, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c050u.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemButtonModule$5", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemButtonModule$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c050u.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.050V
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050V.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050V c050v, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c050v.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemButtonModule$6", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemButtonModule$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c050v.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
