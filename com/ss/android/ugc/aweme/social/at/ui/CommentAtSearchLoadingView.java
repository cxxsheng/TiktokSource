package com.ss.android.ugc.aweme.social.at.ui;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentAtSearchLoadingView extends FrameLayout {
    public final boolean a;
    public final Lazy b;
    public final Lazy c;

    private final ObjectAnimator getLoadingAnimator() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final View getView() {
        return (View) this.b.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getLoadingAnimator().cancel();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentAtSearchLoadingView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
    }

    public final void setTextColor(int i) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2mj_res_0x7f0aba06)).setTextColor(i);
    }

    public final void LIZ(boolean z) {
        if (z != getLoadingAnimator().isRunning()) {
            if (z) {
                getLoadingAnimator().setDuration(1000L);
                getLoadingAnimator().setRepeatCount(-1);
                getLoadingAnimator().setInterpolator(new LinearInterpolator());
                getLoadingAnimator().start();
                return;
            }
            getLoadingAnimator().cancel();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.ui.CommentAtSearchLoadingView", "com_ss_android_ugc_aweme_social_at_ui_CommentAtSearchLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentAtSearchLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAtSearchLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(context, this, 98));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 654));
    }
}
