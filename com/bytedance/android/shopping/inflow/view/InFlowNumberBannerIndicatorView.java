package com.bytedance.android.shopping.inflow.view;

import X.C0D55;
import X.C0XNL;
import X.InterfaceC341840DLn;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.product.flow.banner.BannerView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InFlowNumberBannerIndicatorView extends LinearLayout implements InterfaceC341840DLn {
    public final TextView a;
    public final TextView b;

    @Override // X.InterfaceC341840DLn
    public final void LIZIZ(BannerView bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
    }

    public final void setDescription(String str) {
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.a;
            if (textView2 != null) {
                ExtensionsKt.visible(textView2);
                return;
            }
            return;
        }
        TextView textView3 = this.a;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.InFlowNumberBannerIndicatorView", "com_bytedance_android_shopping_inflow_view_InFlowNumberBannerIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(TextView textView) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{ViewCompat.MEASURED_STATE_MASK, -1});
        int dp = ExtensionsKt.getDp(10);
        int dp2 = ExtensionsKt.getDp(2);
        textView.setTextSize(11.0f);
        textView.setTextColor(colorStateList);
        textView.setPadding(dp, dp2, dp, dp2);
    }

    @Override // X.InterfaceC341840DLn
    public final void LIZ(int i, int i2) {
        TextView textView = this.b;
        if (textView != null) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(companion.getString(context, com.ss.android.ugc.aweme.R.string.__res_0x7f118236, "", Integer.valueOf(i + 1), Integer.valueOf(i2)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFlowNumberBannerIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0df6, this, true);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.yrg);
        TextView textView2 = null;
        if (textView != null) {
            LIZJ(textView);
            textView.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085a88);
            textView.setVisibility(4);
        } else {
            textView = null;
        }
        this.a = textView;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.lq0);
        if (textView3 != null) {
            LIZJ(textView3);
            textView3.setText(ResourceHelper.Companion.getString(context, com.ss.android.ugc.aweme.R.string.__res_0x7f118236, "", 1, 0));
            textView3.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085a88);
            textView2 = textView3;
        }
        this.b = textView2;
        if (textView2 != null) {
            C0D55.LIZJ(textView2, 2, 11.0f);
        }
    }
}
