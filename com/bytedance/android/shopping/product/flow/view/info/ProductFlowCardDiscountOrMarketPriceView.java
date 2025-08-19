package com.bytedance.android.shopping.product.flow.view.info;

import X.C0D9W;
import X.C0XNL;
import X.C337190D3q;
import X.C338820D9x;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS0S0100300_7;
import kotlin.jvm.internal.ALambdaS15S0000100_7;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.ALambdaS6S0100200_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFlowCardDiscountOrMarketPriceView extends FrameLayout {
    public static final /* synthetic */ int i = 0;
    public final PriceView a;
    public final ViewGroup b;
    public final PriceView c;
    public final PriceView d;
    public final TextView e;
    public final String f;
    public C338820D9x g;
    public ActivityVO h;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.v.inf7.ProductFlowCardDiscountOrMarketPriceView", "com_bytedance_android_shopping_product_flow_view_info_ProductFlowCardDiscountOrMarketPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductFlowCardDiscountOrMarketPriceView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = PluginResourcesKt.string(context, R.string.__res_0x7f11193c);
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e25, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e25, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.saa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r___res_0x7f0a78fa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ezi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._15t_res_0x7f0ab6c0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._15u_res_0x7f0ab6c1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public final void LIZ(long j, long j2, long j3, long j4) {
        Boolean boolValueOf;
        C338820D9x c338820D9x;
        PromotionDiscountPrice promotionDiscountPrice;
        String header;
        PromotionDiscountPrice promotionDiscountPrice2;
        ActivityVO activityVO = this.h;
        if (activityVO != null) {
            boolValueOf = Boolean.valueOf(activityVO.isDepositActivity());
        } else {
            boolValueOf = null;
        }
        if (j != 0) {
            this.a.updatePrice(new ALambdaS6S0100200_7(j, j2, this, 1));
            if (boolValueOf != null && (!boolValueOf.booleanValue()) && (c338820D9x = this.g) != null && (promotionDiscountPrice = c338820D9x.q) != null && C0D9W.LJIJJLI(Long.valueOf(j), promotionDiscountPrice, Long.valueOf(j3))) {
                this.b.setVisibility(0);
                this.c.setVisibility(8);
                TextView textView = this.e;
                C338820D9x c338820D9x2 = this.g;
                if (c338820D9x2 != null && (promotionDiscountPrice2 = c338820D9x2.q) != null) {
                    header = promotionDiscountPrice2.getHeader();
                } else {
                    header = null;
                }
                textView.setText(header);
                this.d.updatePrice(new ALambdaS36S0100100_7(j3, this, 13));
                return;
            }
            this.b.setVisibility(8);
            if (j4 > j) {
                this.c.setVisibility(0);
                this.c.updatePrice(new ALambdaS15S0000100_7(j4, 5));
            } else {
                this.c.setVisibility(8);
            }
            if (j3 <= 0 || j3 >= j) {
                return;
            }
            this.a.updatePrice(new ALambdaS0S0100300_7(j3, j2, j, this, 0));
            return;
        }
        setVisibility(8);
    }
}
