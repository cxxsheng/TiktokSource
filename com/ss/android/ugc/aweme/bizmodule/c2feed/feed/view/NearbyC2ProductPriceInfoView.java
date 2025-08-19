package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view;

import X.C0XNL;
import X.C1009520cGh;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.ugc.aweme.MarketingToolInfo;
import com.ss.ugc.aweme.PriceDiffExpression;
import com.ss.ugc.aweme.PriceExpression;
import defpackage.v2;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class NearbyC2ProductPriceInfoView extends LinearLayout {
    public DuxTextView a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxTextView d;
    public DuxTextView e;
    public MarketingToolInfo f;
    public PriceDiffExpression g;
    public PriceExpression h;
    public final DecimalFormat i;

    public final MarketingToolInfo getCouponInfo() {
        return this.f;
    }

    public final DuxTextView getCouponInfoTv() {
        return this.e;
    }

    public final PriceDiffExpression getCouponSuffixInfo() {
        return this.g;
    }

    public final DuxTextView getCurrency() {
        return this.d;
    }

    public final DecimalFormat getDf() {
        return this.i;
    }

    public final DuxTextView getFinalPrice() {
        return this.a;
    }

    public final DuxTextView getFinalPricePostfix() {
        return this.b;
    }

    public final PriceExpression getMPrice() {
        return this.h;
    }

    public final DuxTextView getSecondPrice() {
        return this.c;
    }

    public void LIZ() {
        View.inflate(getContext(), R.layout.__res_0x7f0d269e, this);
    }

    public void LIZIZ() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String final_price_postfix;
        DuxTextView duxTextView = this.a;
        String final_price_postfix2 = null;
        if (duxTextView != null) {
            layoutParams = duxTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        PriceExpression priceExpression = this.h;
        if (priceExpression != null) {
            final_price_postfix = priceExpression.getFinal_price_postfix();
        } else {
            final_price_postfix = null;
        }
        if (C1009520cGh.LIZ(final_price_postfix)) {
            DuxTextView duxTextView2 = this.b;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.b;
            if (duxTextView3 != null) {
                PriceExpression priceExpression2 = this.h;
                if (priceExpression2 != null) {
                    final_price_postfix2 = priceExpression2.getFinal_price_postfix();
                }
                duxTextView3.setText(final_price_postfix2);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.getDpInt(0);
                return;
            }
            return;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.getDpInt(4);
        }
        DuxTextView duxTextView4 = this.b;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setVisibility(8);
    }

    public final void setCouponInfo(MarketingToolInfo marketingToolInfo) {
        this.f = marketingToolInfo;
    }

    public final void setCouponInfoTv(DuxTextView duxTextView) {
        this.e = duxTextView;
    }

    public final void setCouponSuffixInfo(PriceDiffExpression priceDiffExpression) {
        this.g = priceDiffExpression;
    }

    public final void setCurrency(DuxTextView duxTextView) {
        this.d = duxTextView;
    }

    public final void setFinalPrice(DuxTextView duxTextView) {
        this.a = duxTextView;
    }

    public final void setFinalPricePostfix(DuxTextView duxTextView) {
        this.b = duxTextView;
    }

    public final void setMPrice(PriceExpression priceExpression) {
        this.h = priceExpression;
    }

    public final void setSecondPrice(DuxTextView duxTextView) {
        this.c = duxTextView;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.v.NearbyC2ProductPriceInfoView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_view_NearbyC2ProductPriceInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NearbyC2ProductPriceInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2ProductPriceInfoView(Context context, AttributeSet attributeSet, int i) {
        TextPaint paint;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ();
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xks);
        this.c = duxTextView;
        if (duxTextView != null && (paint = duxTextView.getPaint()) != null) {
            paint.setFlags(duxTextView.getPaintFlags() | 16);
        }
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ipv);
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ipu);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fgk);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_h_res_0x7f0a2676);
        setOrientation(0);
        this.i = new DecimalFormat("#.##");
    }
}
