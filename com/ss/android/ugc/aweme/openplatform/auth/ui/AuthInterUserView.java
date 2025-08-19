package com.ss.android.ugc.aweme.openplatform.auth.ui;

import X.C0XNL;
import X.C20606315dS;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AuthInterUserView extends ConstraintLayout {
    public boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final View getDividerLine() {
        return (View) this.d.getValue();
    }

    public final CircleImageView getAuthUserIcon() {
        return (CircleImageView) this.b.getValue();
    }

    public final DmtTextView getAuthUserNick() {
        return (DmtTextView) this.c.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthInterUserView", "com_ss_android_ugc_aweme_openplatform_auth_ui_AuthInterUserView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAlwaysLight(boolean z) {
        this.a = z;
        if (z) {
            getAuthUserNick().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            getDividerLine().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823"));
        } else {
            getAuthUserNick().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            getDividerLine().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0600f2));
        }
    }

    public final void setMode(AuthViewMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        ViewGroup.LayoutParams layoutParams = getAuthUserIcon().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getAuthUserNick().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        switch (C20606315dS.LIZ[mode.ordinal()]) {
            case 1:
            case 2:
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 32.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 12.0f);
                marginLayoutParams.width = iDip2Px;
                marginLayoutParams.height = iDip2Px;
                marginLayoutParams2.setMarginStart(iDip2Px2);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 24.0f);
                int iDip2Px4 = (int) UIUtils.dip2Px(getContext(), 8.0f);
                marginLayoutParams.width = iDip2Px3;
                marginLayoutParams.height = iDip2Px3;
                marginLayoutParams2.setMarginStart(iDip2Px4);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setAlwaysLight(this.a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthInterUserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthInterUserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 512));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d2727, this);
        setMode(AuthViewMode.MODE_ORIGIN);
    }
}
