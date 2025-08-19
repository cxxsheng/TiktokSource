package com.ss.android.ugc.aweme.social.at.ui;

import X.C0XNL;
import X.C1053000dOp;
import X.C1062820def;
import X.C1383480lzr;
import X.C778680UZr;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentAtSearchLayout extends FrameLayout {
    public ValueAnimator a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public final Lazy f;

    public final int getAdjustMargin() {
        return this.e;
    }

    public final ViewGroup.MarginLayoutParams getMarginLayoutParams() {
        return (ViewGroup.MarginLayoutParams) this.f.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.cancel();
    }

    public final void LIZ() {
        if (this.b) {
            this.b = false;
            LIZIZ(getMarginLayoutParams().bottomMargin, (-getHeight()) - this.e);
        }
        ((LinkedHashMap) C1062820def.LIZIZ).clear();
        ((ArrayList) C1062820def.LIZJ).clear();
        ((LinkedHashMap) C778680UZr.LIZIZ).clear();
    }

    public final void setAnimating(boolean z) {
        this.c = z;
    }

    public final void setClosing(boolean z) {
        this.d = z;
    }

    public final void setInitValue(int i) {
        getMarginLayoutParams().bottomMargin = (-i) - this.e;
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.ui.CommentAtSearchLayout", "com_ss_android_ugc_aweme_social_at_ui_CommentAtSearchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAdjustMargin(int i) {
        this.e = i;
        getMarginLayoutParams().bottomMargin = (-getLayoutParams().height) - i;
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom() + i);
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAtSearchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ValueAnimator();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 722));
    }

    public final void LIZIZ(int i, int i2) {
        final boolean z;
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAtSearchLayout startAnimation isToShow: ");
        sb.append(z);
        sb.append(", margin ");
        sb.append(getMarginLayoutParams().bottomMargin);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        this.a.cancel();
        ValueAnimator valueAnimator = new ValueAnimator();
        this.a = valueAnimator;
        valueAnimator.setIntValues(i, i2);
        this.a.setInterpolator(new C1383480lzr());
        this.a.setDuration(350L);
        TimonTransmit.android_animation_Animator_addListener(this.a, new Animator.AnimatorListener() { // from class: X.0dem
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    this.a.setClosing(true);
                }
                this.a.setAnimating(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommentAtSearchLayout onAnimationCancel isShow: ");
                sb2.append(this.a.b);
                sb2.append(", margin ");
                sb2.append(this.a.getMarginLayoutParams().bottomMargin);
                C1053000dOp.LJI(StringBuilderCache.release(sb2));
                this.a.setClosing(false);
                this.a.setAnimating(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setClosing(false);
                this.a.setAnimating(false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommentAtSearchLayout onAnimationEnd isShow: ");
                sb2.append(this.a.b);
                sb2.append(", margin ");
                sb2.append(this.a.getMarginLayoutParams().bottomMargin);
                C1053000dOp.LJI(StringBuilderCache.release(sb2));
            }
        });
        this.a.addUpdateListener(new AUListenerS209S0100000_24(this, 39));
        this.a.start();
    }
}
