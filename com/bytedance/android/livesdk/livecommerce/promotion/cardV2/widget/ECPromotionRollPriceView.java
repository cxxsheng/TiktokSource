package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget;

import X.C0OIG;
import X.C0XNL;
import X.C908503a4;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionRollPriceView extends ECLargePriceAutoLocateLayout {
    public C908503a4 d;
    public final TextView e;
    public final FrameLayout f;
    public final PriceView g;
    public final PriceView h;
    public final TextView i;
    public final Lazy j;

    private final Typeface getDyNumberABC() {
        return (Typeface) this.j.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C908503a4 c908503a4 = this.d;
        if (c908503a4 != null) {
            c908503a4.cancel();
        }
        this.d = null;
        super.onDetachedFromWindow();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.w.ECPromotionRollPriceView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_widget_ECPromotionRollPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C0OIG style) {
        IPromotionUIConfig.Design design;
        IPromotionUIConfig.Design design2;
        Intrinsics.checkNotNullParameter(style, "style");
        PromotionCardModuleName promotionCardModuleName = PromotionCardModuleName.PriceAreaYuanModule;
        IPromotionUIConfig.Style styleLIZ = style.LIZ(promotionCardModuleName);
        if (styleLIZ != null && (design = styleLIZ.getDesign()) != null) {
            Float fValueOf = Float.valueOf(design.getFontSize());
            if (fValueOf.floatValue() > 0.0f) {
                float fFloatValue = fValueOf.floatValue();
                IPromotionUIConfig.Style styleLIZ2 = style.LIZ(promotionCardModuleName);
                if (styleLIZ2 != null && (design2 = styleLIZ2.getDesign()) != null && !design2.getFontUseSp()) {
                    this.e.setTextSize(1, fFloatValue);
                } else {
                    this.e.setTextSize(2, fFloatValue);
                }
            }
        }
        this.g.updatePrice(new ALambdaS487S0200000_14(this, style, 31));
        this.h.updatePrice(new ALambdaS487S0200000_14(this, style, 32));
        IPromotionUIConfig.Style styleLIZ3 = style.LIZ(PromotionCardModuleName.DescPriceAreaModule);
        if (styleLIZ3 != null) {
            UIConfigHelper.LIZLLL(this.i, styleLIZ3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPromotionRollPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(178));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d34fd, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.um4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = textView;
        textView.setTypeface(getDyNumberABC());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qoi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.isa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xks);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.umm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.i = textView2;
        Boolean bool = Boolean.FALSE;
        setCustomHideSequence(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(textView, bool), new Pair(frameLayout, bool), new Pair(textView2, Boolean.TRUE)}));
    }

    public final void LIZJ(PriceBuilder priceBuilder, C0OIG c0oig) {
        IPromotionUIConfig.Design design;
        float spFloat;
        IPromotionUIConfig.Design design2;
        IPromotionUIConfig.Design design3;
        float spFloat2;
        IPromotionUIConfig.Design design4;
        IPromotionUIConfig.Design design5;
        float spFloat3;
        IPromotionUIConfig.Design design6;
        IPromotionUIConfig.Design design7;
        boolean z;
        float spFloat4;
        IPromotionUIConfig.Design design8;
        PromotionCardModuleName promotionCardModuleName = PromotionCardModuleName.PriceAreaIntegerModule;
        IPromotionUIConfig.Style styleLIZ = c0oig.LIZ(promotionCardModuleName);
        if (styleLIZ != null && (design7 = styleLIZ.getDesign()) != null) {
            IPromotionUIConfig.Style styleLIZ2 = c0oig.LIZ(promotionCardModuleName);
            if (styleLIZ2 != null && (design8 = styleLIZ2.getDesign()) != null && !design8.getFontUseSp()) {
                z = true;
            } else {
                z = false;
            }
            Float fValueOf = Float.valueOf(design7.getFontSize());
            if (fValueOf.floatValue() > 0.0f) {
                float fFloatValue = fValueOf.floatValue();
                if (z) {
                    spFloat4 = UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(fFloatValue));
                } else {
                    spFloat4 = DimensUtilKt.getSpFloat(Float.valueOf(fFloatValue));
                }
                priceBuilder.setBasePriceTextSize(spFloat4);
            }
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String fontColor = design7.getFontColor();
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(fontColor);
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                priceBuilder.setPriceTextColor(iIntValue);
                priceBuilder.setPrefixTextColor(iIntValue);
                priceBuilder.setSuffixTextColor(iIntValue);
            }
        }
        PromotionCardModuleName promotionCardModuleName2 = PromotionCardModuleName.PriceAreaDecimalModule;
        IPromotionUIConfig.Style styleLIZ3 = c0oig.LIZ(promotionCardModuleName2);
        if (styleLIZ3 != null && (design5 = styleLIZ3.getDesign()) != null) {
            Float fValueOf2 = Float.valueOf(design5.getFontSize());
            if (fValueOf2.floatValue() > 0.0f) {
                float fFloatValue2 = fValueOf2.floatValue();
                IPromotionUIConfig.Style styleLIZ4 = c0oig.LIZ(promotionCardModuleName2);
                if (styleLIZ4 != null && (design6 = styleLIZ4.getDesign()) != null && !design6.getFontUseSp()) {
                    spFloat3 = UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(fFloatValue2));
                } else {
                    spFloat3 = DimensUtilKt.getSpFloat(Float.valueOf(fFloatValue2));
                }
                Float fValueOf3 = Float.valueOf(priceBuilder.getBasePriceTextSize());
                if (fValueOf3.floatValue() > 0.0f) {
                    priceBuilder.setPriceDecimalTextSizeRatio(spFloat3 / fValueOf3.floatValue());
                }
            }
        }
        PromotionCardModuleName promotionCardModuleName3 = PromotionCardModuleName.PriceAreaPrefixModule;
        IPromotionUIConfig.Style styleLIZ5 = c0oig.LIZ(promotionCardModuleName3);
        if (styleLIZ5 != null && (design3 = styleLIZ5.getDesign()) != null) {
            Float fValueOf4 = Float.valueOf(design3.getFontSize());
            if (fValueOf4.floatValue() > 0.0f) {
                float fFloatValue3 = fValueOf4.floatValue();
                IPromotionUIConfig.Style styleLIZ6 = c0oig.LIZ(promotionCardModuleName3);
                if (styleLIZ6 != null && (design4 = styleLIZ6.getDesign()) != null && !design4.getFontUseSp()) {
                    spFloat2 = UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(fFloatValue3));
                } else {
                    spFloat2 = DimensUtilKt.getSpFloat(Float.valueOf(fFloatValue3));
                }
                Float fValueOf5 = Float.valueOf(priceBuilder.getBasePriceTextSize());
                if (fValueOf5.floatValue() > 0.0f) {
                    priceBuilder.setPrefixTextSizeRatio(spFloat2 / fValueOf5.floatValue());
                }
            }
        }
        PromotionCardModuleName promotionCardModuleName4 = PromotionCardModuleName.PriceAreaSuffixModule;
        IPromotionUIConfig.Style styleLIZ7 = c0oig.LIZ(promotionCardModuleName4);
        if (styleLIZ7 != null && (design = styleLIZ7.getDesign()) != null) {
            Float fValueOf6 = Float.valueOf(design.getFontSize());
            if (fValueOf6.floatValue() > 0.0f) {
                float fFloatValue4 = fValueOf6.floatValue();
                IPromotionUIConfig.Style styleLIZ8 = c0oig.LIZ(promotionCardModuleName4);
                if (styleLIZ8 != null && (design2 = styleLIZ8.getDesign()) != null && !design2.getFontUseSp()) {
                    spFloat = UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(fFloatValue4));
                } else {
                    spFloat = DimensUtilKt.getSpFloat(Float.valueOf(fFloatValue4));
                }
                Float fValueOf7 = Float.valueOf(priceBuilder.getBasePriceTextSize());
                if (fValueOf7.floatValue() > 0.0f) {
                    priceBuilder.setSuffixTextSizeRatio(spFloat / fValueOf7.floatValue());
                }
            }
        }
        priceBuilder.setPriceTypeface(getDyNumberABC());
    }
}
