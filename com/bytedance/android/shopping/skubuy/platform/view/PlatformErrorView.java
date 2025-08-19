package com.bytedance.android.shopping.skubuy.platform.view;

import X.C0DU9;
import X.C0XNL;
import X.C1886380z4z;
import X.C354960Dp5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.RoundConstraintLayout;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlatformErrorView extends RoundConstraintLayout {
    public Function0<Unit> c;
    public Function0<Unit> d;
    public final SimpleDraweeView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final ImageView i;

    public final void setOnCloseClickCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
    }

    public final void setOnRetryClickedCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
    }

    @Override // com.bytedance.android.ui.base.widget.round.RoundConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.skubuy.pla.v.PlatformErrorView", "com_bytedance_android_shopping_skubuy_platform_view_PlatformErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(SlcDisplayMetrics displayMetrics) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        SimpleDraweeView simpleDraweeView = this.e;
        if (simpleDraweeView != null) {
            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 80, displayMetrics);
                layoutParams.width = SlcDimensExtensionsKt.slcDp((Number) 80, displayMetrics);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
        }
        TextView textView = this.f;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = SlcDimensExtensionsKt.slcDp((Number) 8, displayMetrics);
            } else {
                marginLayoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            SlcTextUtilKt.setSlcFontWeight$default(textView2, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 0, 2, null);
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            SlcTextUtilKt.setSlcFontWeight$default(textView3, 400, 0, 2, null);
        }
        TextView textView4 = this.h;
        if (textView4 != null) {
            ViewGroup.LayoutParams layoutParams3 = textView4.getLayoutParams();
            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = SlcDimensExtensionsKt.slcDp((Number) 40, displayMetrics);
                marginLayoutParams.width = SlcDimensExtensionsKt.slcDp((Number) 165, displayMetrics);
                marginLayoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 44, displayMetrics);
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, marginLayoutParams);
        }
        TextView textView5 = this.h;
        if (textView5 != null) {
            SlcTextUtilKt.setSlcFontWeight$default(textView5, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 0, 2, null);
            ViewCompat.setBackground(textView5, DrawableDslKt.shapeDrawable(new ALambdaS480S0200000_7(displayMetrics, this, 165)));
        }
    }

    public final void setState(C354960Dp5 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        SimpleDraweeView simpleDraweeView = this.e;
        if (simpleDraweeView != null) {
            ImageHelper.LJ(simpleDraweeView, viewModel.LIZJ, new C1886380z4z("ec_buy_now", "buy_now_error_icon"), -1, -1, 96);
        }
        String str = viewModel.LIZLLL;
        int i = 0;
        if (str != null && str.length() != 0) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setText(viewModel.LIZLLL);
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                C0DU9.LJII(textView2, true);
            }
        }
        String str2 = viewModel.LJ;
        if (str2 != null && str2.length() != 0) {
            TextView textView3 = this.g;
            if (textView3 != null) {
                textView3.setText(viewModel.LJ);
            }
            TextView textView4 = this.g;
            if (textView4 != null) {
                C0DU9.LJII(textView4, true);
            }
        }
        TextView textView5 = this.h;
        if (textView5 != null) {
            textView5.setText(viewModel.LJFF);
        }
        TextView textView6 = this.h;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS40S0100000_2(this, 914));
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            C0DU9.LJII(imageView, viewModel.LIZIZ);
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 915));
        }
        if (!viewModel.LIZ) {
            i = 8;
        }
        setVisibility(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformErrorView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3523, this, true);
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f3a);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hv5);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hv2);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hve);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hvg);
        setVisibility(8);
    }
}
