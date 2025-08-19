package com.ss.android.ugc.aweme.comment.ui;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentMusicSearchLayout extends ConstraintLayout {
    public final ValueAnimator a;
    public final Lazy b;
    public final int c;
    public int d;
    public Function0<Unit> e;

    public final void setAnimating(boolean z) {
    }

    public final void setClosing(boolean z) {
    }

    public final Function0<Unit> getGetFocusAfterLayoutShowing() {
        return this.e;
    }

    public final int getMusicSearchLayoutHeight() {
        return this.d;
    }

    public final ViewGroup.MarginLayoutParams getMarginLayoutParams() {
        return (ViewGroup.MarginLayoutParams) this.b.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.cancel();
    }

    public final int getMusicSearchHeight() {
        return Math.min(this.c, (int) (UIUtils.getScreenHeight(getContext()) * 0.8d));
    }

    public final void setMusicSearchLayoutHeight(int i) {
        this.d = i;
    }

    public final void setGetFocusAfterLayoutShowing(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.e = function0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.CommentMusicSearchLayout", "com_ss_android_ugc_aweme_comment_ui_CommentMusicSearchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentMusicSearchLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentMusicSearchLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ValueAnimator();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 130));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701eb);
        this.c = dimensionPixelSize;
        this.d = dimensionPixelSize;
        this.e = AFLambdaS297S0000000_1.get$arr$(158);
    }
}
