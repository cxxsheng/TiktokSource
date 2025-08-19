package com.bytedance.android.shopping.inflow.cardui.product.abilitybar;

import X.C0XNL;
import X.C2399551Ipq;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductCardAbilityBuyAndCart extends RoundedLinearLayout {
    public final ProductCardAbilityBuy a;
    public final ProductCardAbilityAddCart b;

    public final ProductCardAbilityAddCart getAbilityAddCart() {
        return this.b;
    }

    public final ProductCardAbilityBuy getAbilityBuy() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityBuyAndCart(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ProductCardAbilityBuyAndCart", "com_bytedance_android_shopping_inflow_cardui_product_abilitybar_ProductCardAbilityBuyAndCart_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityBuyAndCart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityBuyAndCart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setRadius(C357840Dtj.LIZIZ(4));
        LinearLayout.inflate(context, R.layout.__res_0x7f0d34db, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ProductCardAbilityAddCart) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ProductCardAbilityBuy productCardAbilityBuy = (ProductCardAbilityBuy) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.a = productCardAbilityBuy;
        C2399551Ipq.LIZIZ.setViewNoZoom(productCardAbilityBuy);
    }
}
