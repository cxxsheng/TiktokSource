package com.bytedance.android.livesdk.livecommerce.promotion.card.widget;

import X.C0BPP;
import X.C0OOC;
import X.C0OP6;
import X.C0XNL;
import X.C617580O4b;
import X.C621580OJl;
import X.C622590ONi;
import X.InterfaceC622950OOs;
import X.InterfaceC623140OPl;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECAuctionStatusLayout;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.model.response.ECSalePointCarouselData;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECTagAndSalePointWidget extends LinearLayout implements InterfaceC622950OOs {
    public final boolean a;
    public LivePromotionCardArgs b;
    public ECLiveImageUtils.ECNetImageInfo c;
    public ECPromotionAuctionInfo d;
    public String e;
    public C621580OJl f;
    public ECNetImageView g;
    public ECAuctionStatusLayout h;
    public C0BPP i;
    public C0BPP j;
    public C0OOC k;
    public StringBuilder l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6833m;

    @Override // X.InterfaceC622950OOs
    public String getType() {
        return "tag_and_sales_point";
    }

    @Override // X.InterfaceC622950OOs
    public final boolean LIZ() {
        return C617580O4b.LIZIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public InterfaceC623140OPl getParentContainer() {
        return C617580O4b.LIZ(this);
    }

    private final TickListener getLotteryTickListener() {
        return (TickListener) this.f6833m.getValue();
    }

    @Override // X.InterfaceC622950OOs
    public String getCurrentContentDescription() {
        StringBuilder sb = this.l;
        if (sb != null) {
            return String.valueOf(sb);
        }
        return "";
    }

    public final void LJ() {
        ECUIPromotion eCUIPromotion;
        LivePromotionCardArgs livePromotionCardArgs;
        ILivePromotionCardContainerHandler containerHandler;
        ECPromotionAuctionInfo eCPromotionAuctionInfo = this.d;
        if (eCPromotionAuctionInfo != null) {
            ECAuctionStatusLayout eCAuctionStatusLayout = this.h;
            if (eCAuctionStatusLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("auctionStatusLayout");
                eCAuctionStatusLayout = null;
            }
            if (eCAuctionStatusLayout.updateAuctionStateIfNeed(eCPromotionAuctionInfo)) {
                LIZJ();
                C621580OJl c621580OJl = this.f;
                if (c621580OJl != null && (eCUIPromotion = c621580OJl.a) != null && (livePromotionCardArgs = this.b) != null && (containerHandler = livePromotionCardArgs.getContainerHandler()) != null) {
                    containerHandler.LJII(eCUIPromotion);
                }
            }
        }
    }

    @Override // X.InterfaceC622950OOs
    public final void release() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager2;
        ILivePromotionCardContainerHandler containerHandler;
        ILivePromotionCardContainerHandler containerHandler2;
        LivePromotionCardArgs livePromotionCardArgs = this.b;
        if (livePromotionCardArgs == null || (containerHandler2 = livePromotionCardArgs.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler2.tickManager()) == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(getLotteryTickListener());
        LivePromotionCardArgs livePromotionCardArgs2 = this.b;
        if (livePromotionCardArgs2 == null || (containerHandler = livePromotionCardArgs2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager2 = containerHandler.tickManager()) == null) {
            iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
        }
        ECAuctionStatusLayout eCAuctionStatusLayout = this.h;
        if (eCAuctionStatusLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("auctionStatusLayout");
            eCAuctionStatusLayout = null;
        }
        iPromotionCardTickManagerTickManager2.unRegisterTickListener(eCAuctionStatusLayout);
        C0OOC c0ooc = this.k;
        if (c0ooc != null) {
            c0ooc.cancel();
        }
        this.k = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[PHI: r1
      0x004f: PHI (r1v11 com.bytedance.android.ec.model.response.ECSalePointCarouselData) = 
      (r1v10 com.bytedance.android.ec.model.response.ECSalePointCarouselData)
      (r1v14 com.bytedance.android.ec.model.response.ECSalePointCarouselData)
     binds: [B:80:0x0125, B:24:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.0OOC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECTagAndSalePointWidget.LIZJ():void");
    }

    public final void setArgument(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.b = argument;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECTagAndSalePointWidget", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECTagAndSalePointWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(ECCarouselData eCCarouselData) {
        final PromotionListEventActionImpl promotionListEventActionImpl;
        final PromotionParams promotionParams;
        LivePromotionCardArgs livePromotionCardArgs;
        final PromotionListEventActionImpl promotionListEventActionImpl2;
        if (eCCarouselData.getType() == 3) {
            C621580OJl c621580OJl = this.f;
            if (c621580OJl != null && (livePromotionCardArgs = this.b) != null && (promotionListEventActionImpl2 = livePromotionCardArgs.LJII) != null) {
                final Map<String, String> eventParam = eCCarouselData.getEventParam();
                final PromotionParams promotionParams2 = c621580OJl.b;
                Intrinsics.checkNotNullParameter(promotionParams2, "promotionParams");
                final LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams2.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                AsyncTaskKt.asyncEventWithoutLibra("livesdk_show_store_entrance", new Runnable() { // from class: X.0OJp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String authorId;
                        String enterFromMerge;
                        String enterMethod;
                        PromotionListEventActionImpl promotionListEventActionImpl3 = promotionListEventActionImpl2;
                        C622230OLy c622230OLy = new C622230OLy("livesdk_show_store_info", promotionParams2);
                        LiveRoomParams liveRoomParams2 = liveRoomParams;
                        if (liveRoomParams2 != null) {
                            authorId = liveRoomParams2.getAuthorId();
                        } else {
                            authorId = null;
                        }
                        c622230OLy.LIZJ("live_anchor_id", authorId);
                        c622230OLy.LIZJ("entrance_location", "live_product_card");
                        c622230OLy.LIZJ("store_type", "shop");
                        LiveRoomParams liveRoomParams3 = liveRoomParams;
                        if (liveRoomParams3 != null) {
                            enterFromMerge = liveRoomParams3.getEnterFromMerge();
                        } else {
                            enterFromMerge = null;
                        }
                        c622230OLy.LIZJ("store_source_page", enterFromMerge);
                        LiveRoomParams liveRoomParams4 = liveRoomParams;
                        if (liveRoomParams4 != null) {
                            enterMethod = liveRoomParams4.getEnterMethod();
                        } else {
                            enterMethod = null;
                        }
                        c622230OLy.LIZJ("store_source_method", enterMethod);
                        c622230OLy.LIZJ("store_group_type", "live");
                        c622230OLy.LIZLLL(eventParam);
                        promotionListEventActionImpl3.LJIIJ(c622230OLy, null);
                    }
                });
                return;
            }
            return;
        }
        LivePromotionCardArgs livePromotionCardArgs2 = this.b;
        if (livePromotionCardArgs2 == null || (promotionListEventActionImpl = livePromotionCardArgs2.LJII) == null) {
            return;
        }
        final Map<String, String> eventParam2 = eCCarouselData.getEventParam();
        C621580OJl c621580OJl2 = this.f;
        C0OP6 c0op6 = null;
        if (c621580OJl2 != null) {
            promotionParams = c621580OJl2.b;
        } else {
            promotionParams = null;
        }
        if (eventParam2 == null || !(!eventParam2.isEmpty())) {
            return;
        }
        if (promotionParams != null) {
            c0op6 = promotionParams.a;
        }
        Intrinsics.checkNotNull(c0op6, "null cannot be cast to non-null type com.bytedance.android.ec.model.promotion.ECUIPromotion");
        final ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
        AsyncTaskKt.asyncEventWithoutLibra("livesdk_show_product_info", new Runnable() { // from class: X.0OJo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String productId;
                String str;
                PromotionListEventActionImpl promotionListEventActionImpl3 = promotionListEventActionImpl;
                C622230OLy c622230OLy = new C622230OLy("livesdk_show_product_info", BaseParamsKt.orEmpty(promotionParams));
                ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                if (eCUIPromotion2 != null) {
                    productId = eCUIPromotion2.getProductId();
                } else {
                    productId = null;
                }
                c622230OLy.LIZJ("product_id", productId);
                ECUIPromotion eCUIPromotion3 = eCUIPromotion;
                if (eCUIPromotion3 != null) {
                    c622230OLy.LIZLLL(eCUIPromotion3.getEventParams());
                    c622230OLy.LIZJ("product_id", eCUIPromotion3.getProductId());
                    if (eCUIPromotion3.isOnExplain()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    c622230OLy.LIZJ("is_explaining", str);
                    int i = 1;
                    c622230OLy.LIZ(!eCUIPromotion3.getSingleSku() ? 1 : 0, "with_sku");
                    c622230OLy.LIZ(eCUIPromotion3.getLocalNum(), "local_num");
                    ECUIAskExplainInfo askExplainInfo = eCUIPromotion3.getAskExplainInfo();
                    if (askExplainInfo == null || !askExplainInfo.isAsked()) {
                        i = 0;
                    }
                    c622230OLy.LIZ(i, "is_explain_apply");
                }
                c622230OLy.LIZLLL(eventParam2);
                promotionListEventActionImpl3.LJIIJ(c622230OLy, null);
            }
        });
    }

    public final void LJFF(boolean z) {
        ECUIPromotion eCUIPromotion;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager2;
        ILivePromotionCardContainerHandler containerHandler2;
        C621580OJl c621580OJl = this.f;
        if (c621580OJl == null || (eCUIPromotion = c621580OJl.a) == null || !eCUIPromotion.isScarceLottery()) {
            return;
        }
        String lotteryElasticTitleText = eCUIPromotion.getLotteryElasticTitleText();
        boolean z2 = false;
        if (lotteryElasticTitleText != null && lotteryElasticTitleText.length() != 0) {
            this.e = lotteryElasticTitleText;
        }
        if (z) {
            ECUILotteryInfo lotteryInfo = eCUIPromotion.getLotteryInfo();
            if (lotteryInfo != null && lotteryInfo.needCountDown()) {
                z2 = true;
            }
            if (z2) {
                LivePromotionCardArgs livePromotionCardArgs = this.b;
                if (livePromotionCardArgs == null || (containerHandler2 = livePromotionCardArgs.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager2 = containerHandler2.tickManager()) == null) {
                    iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
                }
                iPromotionCardTickManagerTickManager2.registerTickListener(getLotteryTickListener());
                return;
            }
            LivePromotionCardArgs livePromotionCardArgs2 = this.b;
            if (livePromotionCardArgs2 == null || (containerHandler = livePromotionCardArgs2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
                iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
            }
            iPromotionCardTickManagerTickManager.unRegisterTickListener(getLotteryTickListener());
        }
    }

    @Override // X.InterfaceC622950OOs
    public final void LIZIZ(C621580OJl data) {
        ECPromotionAuctionInfo auctionInfo;
        ECSalePointCarouselData realSalePointCarouselData;
        ECUrlModel leftIcon;
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(data, "data");
        ECUIPromotion eCUIPromotion = data.a;
        this.l = new StringBuilder();
        this.f = data;
        ECNetImageView eCNetImageView = null;
        if (Boolean.valueOf(eCUIPromotion.isAuction()).booleanValue()) {
            auctionInfo = eCUIPromotion.getAuctionInfo();
        } else {
            auctionInfo = null;
        }
        this.d = auctionInfo;
        this.e = null;
        if ((this.a || (realSalePointCarouselData = eCUIPromotion.getRealSalePointCarouselData()) == null) && (realSalePointCarouselData = eCUIPromotion.recommendPointData) == null) {
            leftIcon = null;
        } else {
            leftIcon = realSalePointCarouselData.getLeftIcon();
        }
        if (leftIcon != null) {
            ECLiveImageUtils.ECNetImageInfo eCNetImageInfo = new ECLiveImageUtils.ECNetImageInfo();
            String firstUrl = leftIcon.getFirstUrl();
            if (firstUrl == null) {
                firstUrl = "";
            }
            eCNetImageInfo.url = firstUrl;
            eCNetImageInfo.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(leftIcon.getWidth()));
            eCNetImageInfo.width = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(leftIcon.getHeight()));
            this.c = eCNetImageInfo;
            ECNetImageView eCNetImageView2 = this.g;
            if (eCNetImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagIV");
                eCNetImageView2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = eCNetImageView2.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 16;
            }
        } else if (eCUIPromotion.isFindGoods()) {
            ECLiveImageUtils.ECNetImageInfo eCNetImageInfo2 = new ECLiveImageUtils.ECNetImageInfo();
            eCNetImageInfo2.url = eCUIPromotion.findGoodsInfo;
            ECNetImageView eCNetImageView3 = this.g;
            if (eCNetImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagIV");
            } else {
                eCNetImageView = eCNetImageView3;
            }
            eCNetImageInfo2.height = eCNetImageView.getLayoutParams().height;
            eCNetImageInfo2.width = -3;
            eCNetImageInfo2.autoScaleOneSide = true;
            this.c = eCNetImageInfo2;
        } else {
            this.c = null;
        }
        LJFF(true);
        LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTagAndSalePointWidget(Context context, boolean z, int i) {
        super(context, null, 0);
        z = (i & 2) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        C0BPP c0bpp = null;
        this.a = z;
        ECNetImageView eCNetImageView = new ECNetImageView(getContext());
        Float fValueOf = Float.valueOf(16.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCNetImageView, new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(fValueOf)));
        ViewGroup.LayoutParams layoutParams = eCNetImageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        Float fValueOf2 = Float.valueOf(4.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, UtilityKotlinExtentionsKt.LIZJ(fValueOf2), 0);
        eCNetImageView.setVisibility(8);
        this.g = eCNetImageView;
        addView(eCNetImageView);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECAuctionStatusLayout eCAuctionStatusLayout = new ECAuctionStatusLayout(context2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCAuctionStatusLayout, new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(fValueOf)));
        ViewGroup.LayoutParams layoutParams2 = eCAuctionStatusLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, 0, UtilityKotlinExtentionsKt.LIZJ(fValueOf2), 0);
        eCAuctionStatusLayout.setVisibility(8);
        this.h = eCAuctionStatusLayout;
        addView(eCAuctionStatusLayout);
        this.i = new C0BPP(getContext());
        this.j = new C0BPP(getContext());
        if (z) {
            C0BPP c0bpp2 = this.i;
            if (c0bpp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
                c0bpp2 = null;
            }
            c0bpp2.d = true;
            C0BPP c0bpp3 = this.j;
            if (c0bpp3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("salePointLayout2");
                c0bpp3 = null;
            }
            c0bpp3.d = true;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        C0BPP c0bpp4 = this.i;
        if (c0bpp4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
            c0bpp4 = null;
        }
        frameLayout.addView(c0bpp4);
        C0BPP c0bpp5 = this.j;
        if (c0bpp5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("salePointLayout2");
        } else {
            c0bpp = c0bpp5;
        }
        frameLayout.addView(c0bpp);
        addView(frameLayout);
        this.f6833m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 165));
    }
}
