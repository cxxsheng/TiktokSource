package com.bytedance.android.shopping.feed.widget;

import X.C02YH;
import X.C0D55;
import X.C0DAJ;
import X.C0DCA;
import X.C0XNL;
import X.C337190D3q;
import X.C339470DCk;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS15S0000100_7;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InFlowPriceViewV0 extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public final PriceView a;
    public final ViewGroup b;
    public final PriceView c;
    public final PriceView d;
    public PromotionProductPriceStruct e;
    public PromotionProductStruct f;

    public final void LIZ() {
        long jLongValue;
        long jLongValue2;
        Long lLJ = C0DAJ.LJ(this.e);
        long jLongValue3 = 0;
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 0;
        }
        Long lLIZJ = C0DAJ.LIZJ(this.e);
        if (lLIZJ != null) {
            jLongValue2 = lLIZJ.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long minPrice = C0DAJ.LIZIZ(this.e).getMinPrice();
        if (minPrice != null) {
            jLongValue3 = minPrice.longValue();
        }
        LIZIZ(jLongValue, jLongValue3, jLongValue2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InFlowPriceViewV0", "com_bytedance_android_shopping_feed_widget_InFlowPriceViewV0_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFlowPriceViewV0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dd9, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dd9, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ndf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PriceView priceView = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = priceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qir);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        PriceView priceView2 = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = priceView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ezi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._15t_res_0x7f0ab6c0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PriceView priceView3 = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = priceView3;
        if (C0DCA.LJIJ()) {
            priceView.updateBasePriceTextSize(C0D55.LIZ(26.0f));
            priceView2.updateBasePriceTextSize(C0D55.LIZ(15.0f));
            priceView3.updateBasePriceTextSize(C0D55.LIZ(19.0f));
        }
        if (C0DCA.LJIILIIL()) {
            PriceView.setTypeFace$default(priceView, "DouyinNumberABC", 0, false, 6, null);
            PriceView.setTypeFace$default(priceView3, "DouyinNumberABC", 0, false, 6, null);
            PriceView.setTypeFace$default(priceView2, "DouyinNumberABC", 0, false, 6, null);
        }
    }

    public final void LIZIZ(long j, long j2, long j3) {
        GradientDrawable gradientDrawable;
        PromotionDepositPresaleActivity depositPresaleActivity;
        PromotionProductStruct promotionProductStruct = this.f;
        boolean z = true;
        if (promotionProductStruct == null || (depositPresaleActivity = C339470DCk.LIZJ(promotionProductStruct).getDepositPresaleActivity()) == null || !PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity) || C02YH.LIZ() != 1) {
            z = false;
        }
        if (j > 0) {
            this.a.updatePrice(new ALambdaS36S0100100_7(j, this, 3));
            if (z) {
                this.a.updatePrice(new ALambdaS891S0100000_7(this, 371));
            }
            if (j2 > 0) {
                this.c.setVisibility(8);
                this.b.setVisibility(0);
                this.d.updatePrice(new ALambdaS36S0100100_7(j2, this, 4));
                if (z) {
                    Drawable background = this.b.getBackground();
                    if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                        ResourceHelper.Companion companion = ResourceHelper.Companion;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        gradientDrawable.setColor(companion.getColor(context, R.color.__res_0x7f060b08));
                        return;
                    }
                    return;
                }
                return;
            }
            if (j3 > 0) {
                this.c.setVisibility(0);
                this.b.setVisibility(8);
                this.c.updatePrice(new ALambdaS15S0000100_7(j3, 4));
                return;
            } else {
                this.c.setVisibility(8);
                this.b.setVisibility(8);
                return;
            }
        }
        setVisibility(8);
    }
}
