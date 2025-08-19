package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0XNL;
import X.C1162404Zv;
import X.C622590ONi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPreSaleData;
import com.bytedance.android.ec.model.response.ECPriceDescription;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemPriceAreaModule extends ECLargePriceAutoLocateLayout {
    public ECUIPromotion d;
    public LivePromotionCardArgs e;
    public final PriceView f;
    public final TextView g;
    public final PriceView h;
    public final PriceView i;
    public int j;
    public final Lazy k;

    private final TickListener getLotteryTickListener() {
        return (TickListener) this.k.getValue();
    }

    public final void LIZJ() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        if (this.j == 2) {
            LivePromotionCardArgs livePromotionCardArgs = this.e;
            if (livePromotionCardArgs == null || (containerHandler = livePromotionCardArgs.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
                iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
            }
            iPromotionCardTickManagerTickManager.unRegisterTickListener(getLotteryTickListener());
        }
    }

    public final String getReadableText() {
        boolean z;
        if (this.f.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strRelease = "";
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.f.toReadableText());
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.h.getVisibility() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            sb2.append(PluginResourcesKt.string(context, R.string.__res_0x7f1182d3));
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(this.h.toReadableText());
            strRelease = StringBuilderCache.release(sb3);
        }
        if (this.i.getVisibility() == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(this.i.toReadableText());
            return StringBuilderCache.release(sb4);
        }
        return strRelease;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.lis20", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemPriceAreaModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setArgument(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.e = argument;
        try {
            this.f.updatePrice(AFLambdaS359S0000000_7.get$arr$(45));
            this.i.updatePrice(AFLambdaS368S0000000_14.get$arr$(68));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.lis20", "inoptsty", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        if (isBaselineAligned()) {
            setBaselineAligned(false);
        }
    }

    public final void LIZLLL(boolean z) {
        String strString;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager2;
        ILivePromotionCardContainerHandler containerHandler2;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager3;
        ILivePromotionCardContainerHandler containerHandler3;
        ECUIPromotion eCUIPromotion = this.d;
        if (eCUIPromotion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotion");
            eCUIPromotion = null;
        }
        ECUILotteryInfo lotteryInfo = eCUIPromotion.getLotteryInfo();
        if (lotteryInfo == null) {
            return;
        }
        String strLIZ = C1162404Zv.LIZ(lotteryInfo.getCountDownTime());
        if (lotteryInfo.isLotteryFinish()) {
            strString = lotteryInfo.getResultLabel();
            LivePromotionCardArgs livePromotionCardArgs = this.e;
            if (livePromotionCardArgs == null || (containerHandler3 = livePromotionCardArgs.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager3 = containerHandler3.tickManager()) == null) {
                iPromotionCardTickManagerTickManager3 = C622590ONi.LIZ;
            }
            iPromotionCardTickManagerTickManager3.unRegisterTickListener(getLotteryTickListener());
        } else if (strLIZ.length() > 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            strString = PluginResourcesKt.string(context, R.string.__res_0x7f112872, strLIZ);
        } else {
            strString = null;
        }
        this.f.updatePrice(AFLambdaS359S0000000_7.get$arr$(46));
        this.f.setText(strString);
        if (z) {
            ECUIPromotion eCUIPromotion2 = this.d;
            if (eCUIPromotion2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotion");
                eCUIPromotion2 = null;
            }
            ECUILotteryInfo lotteryInfo2 = eCUIPromotion2.getLotteryInfo();
            if (lotteryInfo2 != null && lotteryInfo2.needCountDown()) {
                LivePromotionCardArgs livePromotionCardArgs2 = this.e;
                if (livePromotionCardArgs2 == null || (containerHandler2 = livePromotionCardArgs2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager2 = containerHandler2.tickManager()) == null) {
                    iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
                }
                iPromotionCardTickManagerTickManager2.registerTickListener(getLotteryTickListener());
                return;
            }
            LivePromotionCardArgs livePromotionCardArgs3 = this.e;
            if (livePromotionCardArgs3 == null || (containerHandler = livePromotionCardArgs3.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
                iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
            }
            iPromotionCardTickManagerTickManager.unRegisterTickListener(getLotteryTickListener());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r7) {
        /*
            r6 = this;
            int r0 = r6.j
            if (r0 != r7) goto L5
            return
        L5:
            r6.j = r7
            r5 = 1
            r2 = 8
            r4 = 0
            if (r7 == 0) goto L7d
            if (r7 == r5) goto L56
            r0 = 2
            if (r7 != r0) goto L2e
            com.bytedance.android.ec.core.widget.price.PriceView r1 = r6.f
            r0 = 49
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS359S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS359S0000000_7) r0
            r1.updatePrice(r0)
            android.widget.TextView r0 = r6.g
            r0.setVisibility(r2)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.h
            r0.setVisibility(r2)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.i
            r0.setVisibility(r2)
        L2e:
            com.bytedance.android.ec.core.widget.price.PriceView r1 = r6.f
            r0 = 1325400064(0x4f000000, float:2.14748365E9)
            r1.setMaxWidth(r0)
        L35:
            int r0 = r6.j
            if (r0 == r5) goto L3a
            r5 = 0
        L3a:
            java.lang.String r2 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            if (r5 == 0) goto Lbd
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.f
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r0.width = r4
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.f
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.weight = r0
            return
        L56:
            com.bytedance.android.ec.core.widget.price.PriceView r1 = r6.f
            r0 = 48
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS359S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS359S0000000_7) r0
            r1.updatePrice(r0)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.h
            r0.setVisibility(r2)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.i
            r0.setVisibility(r4)
            com.bytedance.android.ec.core.widget.price.PriceView r1 = r6.f
            r0 = 1113325568(0x425c0000, float:55.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZIZ(r0)
            r1.setMaxWidth(r0)
            goto L35
        L7d:
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.i
            r0.setVisibility(r2)
            com.bytedance.android.ec.core.widget.price.PriceView r1 = r6.f
            r0 = 47
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS359S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS359S0000000_7) r0
            r1.updatePrice(r0)
            com.bytedance.android.ec.core.widget.price.PriceView r2 = r6.h
            kotlin.jvm.internal.ALambdaS898S0100000_14 r1 = new kotlin.jvm.internal.ALambdaS898S0100000_14
            r0 = 132(0x84, float:1.85E-43)
            r1.<init>(r6, r0)
            r2.updatePrice(r1)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.h
            r0.setBackgroundColor(r4)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.h
            r0.setPadding(r4, r4, r4, r4)
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.h
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r2 = r3.leftMargin
            int r1 = r3.topMargin
            int r0 = r3.rightMargin
            r3.setMargins(r2, r1, r0, r4)
            goto L2e
        Lbd:
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.f
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0 = -2
            r1.width = r0
            com.bytedance.android.ec.core.widget.price.PriceView r0 = r6.f
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r0 = 0
            r1.weight = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule.LJFF(int):void");
    }

    public final void LIZIZ(PromotionCardItem promotionCardItem) {
        String str;
        String maxPrice;
        String marketPrice;
        long jLongValue;
        Long price;
        ECUICampaign campaign;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(promotionCardItem, "promotionCardItem");
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        ECUIPromotion eCUIPromotion2 = this.d;
        if (eCUIPromotion2 == null || !Intrinsics.areEqual(eCUIPromotion2, eCUIPromotion)) {
            LIZJ();
            this.d = eCUIPromotion;
        }
        this.f.updatePrice(new ALambdaS898S0100000_14(promotionCardItem, 129));
        this.h.updatePrice(new ALambdaS898S0100000_14(promotionCardItem, 130));
        IPromotionUIConfig.Style styleLIZ = promotionCardItem.c.LIZ(PromotionCardModuleName.DescPriceAreaModule);
        if (styleLIZ != null) {
            UIConfigHelper.LIZLLL(this.g, styleLIZ);
        }
        String priceLabel = null;
        eCUIPromotion.setRealPrice(null);
        eCUIPromotion.setCostPrice(null);
        setMode(ECLargePriceAutoLocateLayout.AutoLocateMode.HIDE_MODE);
        int i = 0;
        if (eCUIPromotion.isPreSale() && (campaign = eCUIPromotion.getCampaign()) != null && campaign.inCampaignTime()) {
            ECUICampaign campaign2 = eCUIPromotion.getCampaign();
            if (campaign2 != null) {
                setMode(ECLargePriceAutoLocateLayout.AutoLocateMode.DEFAULT_MODE);
                LJFF(1);
                ECPreSaleData eCPreSaleData = campaign2.preSaleData;
                if (eCPreSaleData != null) {
                    lValueOf = Long.valueOf(eCPreSaleData.getDepositPrice());
                } else {
                    lValueOf = null;
                }
                String str2 = campaign2.price;
                String str3 = campaign2.maxPrice;
                String priceHeader = eCUIPromotion.getPriceHeader();
                Intrinsics.checkNotNull(str2);
                LJ(priceHeader, PriceFormatter.convertPriceFromStringToLong(str2), Long.valueOf(PriceFormatter.convertPriceFromStringToLong(str3)), Long.valueOf(PriceFormatter.convertPriceFromStringToLong(null)), null, null);
                this.i.updatePrice(new ALambdaS898S0100000_14(lValueOf, 128));
                return;
            }
            return;
        }
        if (eCUIPromotion.isAuction()) {
            LJFF(0);
            ECPromotionAuctionInfo auctionInfo = eCUIPromotion.getAuctionInfo();
            if (auctionInfo != null) {
                priceLabel = auctionInfo.getPriceLabel();
            }
            ECPromotionAuctionInfo auctionInfo2 = eCUIPromotion.getAuctionInfo();
            if (auctionInfo2 != null && (price = auctionInfo2.getPrice()) != null) {
                jLongValue = price.longValue();
            } else {
                jLongValue = 0;
            }
            LJ(priceLabel, jLongValue, null, null, null, null);
            return;
        }
        if (!eCUIPromotion.isCommonLottery() && !eCUIPromotion.isScarceLotteryFinish()) {
            ECPriceDescription eCPriceDescription = eCUIPromotion.priceDescription;
            if (eCPriceDescription != null) {
                i = 3;
                eCPriceDescription.getColor();
            }
            LJFF(i);
            ECUICampaign campaign3 = eCUIPromotion.getCampaign();
            if (eCUIPromotion.isCampaignActive() && campaign3 != null) {
                str = campaign3.price;
            } else {
                str = eCUIPromotion.price;
            }
            if (eCUIPromotion.isCampaignActive() && campaign3 != null) {
                maxPrice = campaign3.maxPrice;
            } else {
                maxPrice = eCUIPromotion.getMaxPrice();
            }
            if (eCUIPromotion.isCampaignActive() && campaign3 != null) {
                marketPrice = campaign3.marketPrice;
            } else {
                marketPrice = eCUIPromotion.getMarketPrice();
            }
            if (eCUIPromotion.isPriceDeduce()) {
                if (eCUIPromotion.isCampaignActive() && campaign3 != null) {
                    priceLabel = campaign3.priceStr;
                } else {
                    priceLabel = eCUIPromotion.minPriceStr;
                }
            }
            String priceHeader2 = eCUIPromotion.getPriceHeader();
            Intrinsics.checkNotNull(str);
            LJ(priceHeader2, PriceFormatter.convertPriceFromStringToLong(str), Long.valueOf(PriceFormatter.convertPriceFromStringToLong(maxPrice)), Long.valueOf(PriceFormatter.convertPriceFromStringToLong(marketPrice)), eCUIPromotion.priceDescription, priceLabel);
            eCUIPromotion.setRealPrice(marketPrice);
            eCUIPromotion.setCostPrice(str);
            return;
        }
        LJFF(2);
        LIZLLL(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemPriceAreaModule(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 157));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3490, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_b_res_0x7f0a8b39);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._14r_res_0x7f0ab696);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_e_res_0x7f0a8b3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u9__res_0x7f0a8b36);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PriceView priceView = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.i = priceView;
        priceView.setMaxWidth(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(46.0f)));
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int spFloat;
        super.onMeasure(i, i2);
        if (this.j == 1) {
            float textSize = this.f.getTextSize();
            if (textSize >= DimensUtilKt.getSpFloat(Float.valueOf(12.0f))) {
                spFloat = (int) ((textSize - DimensUtilKt.getSpFloat(Float.valueOf(12.0f))) * 0.6f);
            } else {
                spFloat = 0;
            }
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.bottomMargin != spFloat) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, spFloat);
            }
        }
    }

    public final void LJ(final String str, final long j, final Long l, Long l2, final ECPriceDescription eCPriceDescription, final String str2) {
        this.f.updatePrice(new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule$updatePriceViews$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.ec.core.widget.price.PriceBuilder r8) {
                /*
                    r7 = this;
                    com.bytedance.android.ec.core.widget.price.PriceBuilder r8 = (com.bytedance.android.ec.core.widget.price.PriceBuilder) r8
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r5 = 0
                    r8.setPrefixText(r5)
                    com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule r0 = r7.this$0
                    android.widget.TextView r1 = r0.g
                    java.lang.String r0 = r3
                    r1.setText(r0)
                    com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule r0 = r7.this$0
                    android.widget.TextView r1 = r0.g
                    java.lang.String r0 = r3
                    boolean r0 = X.C337620D5h.LIZJ(r0)
                    java.lang.String r6 = "promotion"
                    if (r0 == 0) goto L81
                    com.bytedance.android.ec.model.response.ECPriceDescription r0 = r4
                    if (r0 != 0) goto L81
                    com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule r0 = r7.this$0
                    com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = r0.d
                    if (r0 != 0) goto L30
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
                    r0 = r5
                L30:
                    boolean r0 = r0.isFlash()
                    if (r0 != 0) goto L81
                    r0 = 0
                L37:
                    r1.setVisibility(r0)
                    long r0 = r5
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    r8.setPriceInFen(r0)
                    java.lang.Long r0 = r7
                    if (r0 == 0) goto L7e
                    long r3 = r0.longValue()
                L4b:
                    long r1 = r5
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L73
                    com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule r0 = r7.this$0
                    com.bytedance.android.ec.model.promotion.ECUIPromotion r0 = r0.d
                    if (r0 != 0) goto L5b
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
                    r0 = r5
                L5b:
                    boolean r0 = r0.isPriceDeduce()
                    if (r0 != 0) goto L73
                    com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule r0 = r7.this$0
                    android.content.Context r1 = r0.getContext()
                    java.lang.String r0 = "getContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r0 = 2131830947(0x7f1128a3, float:1.9294906E38)
                    java.lang.String r5 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r1, r0)
                L73:
                    r8.setSuffixText(r5)
                    java.lang.String r0 = r8
                    r8.setPriceInString(r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L7e:
                    r3 = 0
                    goto L4b
                L81:
                    r0 = 8
                    goto L37
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule$updatePriceViews$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        if (eCPriceDescription != null) {
            this.h.setVisibility(0);
            this.h.setText(eCPriceDescription.getName());
        } else if (l2 != null && l2.longValue() > 0) {
            this.h.setVisibility(0);
            this.h.updatePrice(new ALambdaS898S0100000_14(l2, 131));
        } else {
            this.h.setVisibility(8);
        }
        if (this.g.getVisibility() == 8) {
            ECUIPromotion eCUIPromotion = this.d;
            ECUIPromotion eCUIPromotion2 = null;
            if (eCUIPromotion == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotion");
                eCUIPromotion = null;
            }
            if (eCUIPromotion.stockNum > 0) {
                if (isBaselineAligned()) {
                    setBaselineAligned(false);
                }
                this.g.setVisibility(0);
                TextView textView = this.g;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Object[] objArr = new Object[1];
                ECUIPromotion eCUIPromotion3 = this.d;
                if (eCUIPromotion3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotion");
                } else {
                    eCUIPromotion2 = eCUIPromotion3;
                }
                objArr[0] = Long.valueOf(eCUIPromotion2.stockNum);
                textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f112940, objArr));
            }
        }
    }
}
