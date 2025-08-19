package com.bytedance.android.shopping.inflow.cardui.product.pricesale;

import X.C0BPH;
import X.C0DJY;
import X.C0XNL;
import X.C2165108Tm;
import X.C339470DCk;
import X.C341240DJf;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.AutoResizePriceContainer;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductCardPriceSale extends LinearLayout {
    public static final /* synthetic */ int k = 0;
    public C0BPH<C0DJY> a;
    public C0BPH<C2165108Tm> b;
    public C0BPH<C341240DJf> c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout g;
    public final AutoResizePriceContainer h;
    public final TextView i;
    public C0DJY j;

    public final C0BPH<C341240DJf> getCommonPriceRecycler() {
        return this.c;
    }

    public final FrameLayout getFlPrice() {
        return this.e;
    }

    public final FrameLayout getFlPriceSale() {
        return this.d;
    }

    public final FrameLayout getFlWaist() {
        return this.g;
    }

    public final C0BPH<C2165108Tm> getLabelPriceRecycler() {
        return this.b;
    }

    public final TextView getPriceV2() {
        return this.i;
    }

    public final AutoResizePriceContainer getPriceV2Container() {
        return this.h;
    }

    public final TextView getTvSales() {
        return this.f;
    }

    public final C0BPH<C0DJY> getWaistRecycler() {
        return this.a;
    }

    public final void setCommonPriceRecycler(C0BPH<C341240DJf> c0bph) {
        this.c = c0bph;
    }

    public final void setLabelPriceRecycler(C0BPH<C2165108Tm> c0bph) {
        this.b = c0bph;
    }

    public final void setWaistRecycler(C0BPH<C0DJY> c0bph) {
        this.a = c0bph;
    }

    public final void LIZIZ(PromotionProductStruct product) {
        Long sales;
        Intrinsics.checkNotNullParameter(product, "product");
        if (this.j != null) {
            ActivityVO activityVOLIZJ = C339470DCk.LIZJ(product);
            C0DJY c0djy = this.j;
            if (c0djy != null) {
                PromotionProductBaseStruct baseInfo = product.getBaseInfo();
                if (baseInfo != null) {
                    sales = baseInfo.getSales();
                } else {
                    sales = null;
                }
                c0djy.LJ(activityVOLIZJ, sales, null, product);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.pricesale.ProductCardPriceSale", "com_bytedance_android_shopping_inflow_cardui_product_pricesale_ProductCardPriceSale_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardPriceSale(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d34e8, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x84);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i9f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (AutoResizePriceContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lta);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r26, com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO r27, X.C338820D9x r28, X.C0DQ7 r29) {
        /*
            Method dump skipped, instructions count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.inflow.cardui.product.pricesale.ProductCardPriceSale.LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO, X.0D9x, X.0DQ7):void");
    }
}
