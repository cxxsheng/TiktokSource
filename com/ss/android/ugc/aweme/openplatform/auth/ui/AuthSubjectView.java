package com.ss.android.ugc.aweme.openplatform.auth.ui;

import X.C0XNL;
import X.C20606115dQ;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.openplatform.view.AuthLinkTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class AuthSubjectView extends ConstraintLayout {
    public AuthViewMode a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    private final DmtTextView getAuthApplyTv() {
        return (DmtTextView) this.d.getValue();
    }

    public final AuthLinkTextView getAuthCommentDescTv() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AuthLinkTextView) value;
    }

    public final DmtTextView getAuthDescTv() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final RemoteImageView getAuthRightIconIV() {
        return (RemoteImageView) this.h.getValue();
    }

    public final RemoteImageView getClientIconIv() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    public final DmtTextView getClientNameIv() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthSubjectView", "com_ss_android_ugc_aweme_openplatform_auth_ui_AuthSubjectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAlwaysLight(boolean z) {
        this.b = z;
        if (z) {
            getClientNameIv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            getAuthApplyTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            getAuthDescTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            getAuthCommentDescTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            if (C20606115dQ.LIZ[this.a.ordinal()] == 1) {
                Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f083021);
                if (drawable != null) {
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    getAuthRightIconIV().setImageDrawable(drawableMutate);
                    return;
                }
                return;
            }
            Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082d44);
            if (drawable2 == null) {
                return;
            }
            DrawableCompat.wrap(drawable2);
            Drawable drawableMutate2 = drawable2.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
            DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            getAuthRightIconIV().setImageDrawable(drawableMutate2);
            return;
        }
        getClientNameIv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        getAuthApplyTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        getAuthDescTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        getAuthCommentDescTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
        if (C20606115dQ.LIZ[this.a.ordinal()] == 1) {
            Drawable drawable3 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f083021);
            if (drawable3 == null) {
                return;
            }
            DrawableCompat.wrap(drawable3);
            Drawable drawableMutate3 = drawable3.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate3, "mutate(...)");
            DrawableCompat.setTint(drawableMutate3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
            getAuthRightIconIV().setImageDrawable(drawableMutate3);
            return;
        }
        Drawable drawable4 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082d44);
        if (drawable4 == null) {
            return;
        }
        DrawableCompat.wrap(drawable4);
        Drawable drawableMutate4 = drawable4.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate4, "mutate(...)");
        DrawableCompat.setTint(drawableMutate4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
        getAuthRightIconIV().setImageDrawable(drawableMutate4);
    }

    public final void setMode(AuthViewMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.a = mode;
        ViewGroup.LayoutParams layoutParams = getClientIconIv().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getClientNameIv().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = getAuthApplyTv().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        ViewGroup.LayoutParams layoutParams4 = getAuthCommentDescTv().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
        switch (C20606115dQ.LIZ[mode.ordinal()]) {
            case 1:
            case 2:
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 12.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 32.0f);
                int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 8.0f);
                int iDip2Px4 = (int) UIUtils.dip2Px(getContext(), 24.0f);
                marginLayoutParams.width = iDip2Px2;
                marginLayoutParams.height = iDip2Px2;
                marginLayoutParams2.setMarginStart(iDip2Px);
                marginLayoutParams3.setMarginStart(iDip2Px);
                getAuthApplyTv().setText(R.string.__res_0x7f1164eb);
                marginLayoutParams4.topMargin = iDip2Px3;
                getAuthRightIconIV().setVisibility(8);
                if (mode == AuthViewMode.MODE_ORIGIN_HALF) {
                    getAuthRightIconIV().setVisibility(0);
                    getAuthRightIconIV().getLayoutParams().width = iDip2Px4;
                    getAuthRightIconIV().getLayoutParams().height = iDip2Px4;
                    getAuthDescTv().setTextSize(17.0f);
                    break;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                int iDip2Px5 = (int) UIUtils.dip2Px(getContext(), 24.0f);
                int iDip2Px6 = (int) UIUtils.dip2Px(getContext(), 8.0f);
                int iDip2Px7 = (int) UIUtils.dip2Px(getContext(), 16.0f);
                int iDip2Px8 = (int) UIUtils.dip2Px(getContext(), 4.0f);
                marginLayoutParams.width = iDip2Px5;
                marginLayoutParams.height = iDip2Px5;
                marginLayoutParams2.setMarginStart(iDip2Px6);
                marginLayoutParams3.setMarginStart(iDip2Px6);
                getAuthApplyTv().setText(R.string.__res_0x7f1164f0);
                ViewGroup.LayoutParams layoutParams5 = getAuthRightIconIV().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                getAuthRightIconIV().setVisibility(0);
                marginLayoutParams4.topMargin = iDip2Px8;
                marginLayoutParams5.width = iDip2Px7;
                marginLayoutParams5.height = iDip2Px7;
                getClientNameIv().setTextSize(14.0f);
                getAuthApplyTv().setTextSize(14.0f);
                getAuthCommentDescTv().setTextSize(14.0f);
                if (mode == AuthViewMode.MODE_NEW_A_HALF || mode == AuthViewMode.MODE_NEW_B_HALF) {
                    getAuthDescTv().setTextSize(17.0f);
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setAlwaysLight(this.b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthSubjectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSubjectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        AuthViewMode authViewMode = AuthViewMode.MODE_ORIGIN;
        this.a = authViewMode;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 434));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 430));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 435));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 432));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 431));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 433));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d2732, this);
        final RemoteImageView authRightIconIV = getAuthRightIconIV();
        Intrinsics.checkNotNullExpressionValue(authRightIconIV, "<get-authRightIconIV>(...)");
        final int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        final View view = (View) authRightIconIV.getParent();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.045O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(authRightIconIV, rect);
                    int i2 = rect.left;
                    int i3 = iDip2Px;
                    rect.left = i2 - i3;
                    rect.top -= i3;
                    rect.right += i3;
                    rect.bottom += i3;
                    view.setTouchDelegate(new TouchDelegate(rect, authRightIconIV));
                }
            });
        }
        setMode(authViewMode);
    }
}
