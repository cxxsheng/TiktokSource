package com.bytedance.android.shopping.buynow.widgets;

import X.C0XNL;
import X.C350060DhB;
import X.InterfaceC352640DlL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowErrorView extends LinearLayout {
    public Map<Integer, View> a;
    public InterfaceC352640DlL b;
    public Long c;

    public final void setCallback(InterfaceC352640DlL callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.wid.BuyNowErrorView", "com_bytedance_android_shopping_buynow_widgets_BuyNowErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C350060DhB buyNowPageConfig) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(buyNowPageConfig, "buyNowPageConfig");
        SlcDisplayMetrics slcDisplayMetricsLIZ = buyNowPageConfig.LIZ();
        View viewLIZ = LIZ(R.id.f3a);
        ViewGroup.LayoutParams layoutParams3 = LIZ(R.id.f3a).getLayoutParams();
        layoutParams3.height = SlcDimensExtensionsKt.slcDp((Number) 80, slcDisplayMetricsLIZ);
        layoutParams3.width = SlcDimensExtensionsKt.slcDp((Number) 80, slcDisplayMetricsLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams3);
        View viewLIZ2 = LIZ(R.id.hv5);
        ViewGroup.LayoutParams layoutParams4 = LIZ(R.id.hv5).getLayoutParams();
        if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.topMargin = SlcDimensExtensionsKt.slcDp((Number) 8, slcDisplayMetricsLIZ);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams);
        SlcTextUtilKt.setSlcFontWeight$default((TextView) LIZ(R.id.hv5), Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 0, 2, null);
        SlcTextUtilKt.setSlcFontWeight$default((TextView) LIZ(R.id.hv2), 400, 0, 2, null);
        View viewLIZ3 = LIZ(R.id.hve);
        ViewGroup.LayoutParams layoutParams5 = LIZ(R.id.hve).getLayoutParams();
        if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams5) != null) {
            layoutParams2.topMargin = SlcDimensExtensionsKt.slcDp((Number) 40, slcDisplayMetricsLIZ);
            layoutParams2.width = SlcDimensExtensionsKt.slcDp((Number) 165, slcDisplayMetricsLIZ);
            layoutParams2.height = SlcDimensExtensionsKt.slcDp((Number) 44, slcDisplayMetricsLIZ);
        } else {
            layoutParams2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ3, layoutParams2);
        SlcTextUtilKt.setSlcFontWeight$default((TextView) LIZ(R.id.hve), Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 0, 2, null);
        ViewCompat.setBackground(LIZ(R.id.hve), DrawableDslKt.shapeDrawable(new ALambdaS480S0200000_7(slcDisplayMetricsLIZ, this, 84)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyNowErrorView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d05f3, this, true);
        setVisibility(8);
        setGravity(17);
        setOrientation(1);
    }
}
