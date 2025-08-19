package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C0XNL;
import X.C1ALS;
import X.C1ALW;
import X.C1ALY;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.SizeSlider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class SizeSlider extends AppCompatSeekBar {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public boolean b;
    public final AnimatorHelper c;
    public final C1ALW d;

    public final boolean getAttachToRight() {
        return this.b;
    }

    public final boolean getCollapseDown() {
        return this.a;
    }

    public static final class AnimatorHelper {
        public final View LIZ;
        public boolean LIZIZ;
        public float LIZJ;
        public float LIZLLL;
        public float LJ;
        public float LJFF;
        public float LJI;
        public Animator LJII;
        public final C1ALS LJIIIIZZ;
        public final FastOutSlowInInterpolator LJIIIZ;
        public final ValueAnimator LJIIJ;
        public final Lazy LJIIJJI;
        public final Lazy LJIIL;
        public final Lazy LJIILIIL;
        public final C1ALY LJIILJJIL;
        public State LJIILL;
        public final LinearInterpolator LJIILLIIL;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class State {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ State[] $VALUES;
            public static final State Hidden;
            public static final State Shown;
            public static final State Unknown;

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            static {
                State state = new State("Unknown", 0);
                Unknown = state;
                State state2 = new State("Shown", 1);
                Shown = state2;
                State state3 = new State("Hidden", 2);
                Hidden = state3;
                State[] stateArr = {state, state2, state3};
                $VALUES = stateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public State(String str, int i) {
            }
        }

        public final void LIZ() {
            float f;
            if (this.LJIILL == State.Shown) {
                TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJIILJJIL);
                Animator animator = this.LJII;
                if (animator != null) {
                    animator.cancel();
                }
                ValueAnimator valueAnimator = (ValueAnimator) this.LJIILIIL.getValue();
                valueAnimator.setFloatValues(this.LJ, this.LJFF);
                Intrinsics.checkNotNull(valueAnimator);
                float f2 = this.LIZJ;
                float f3 = this.LJ;
                float f4 = this.LJFF;
                if (f4 == f3) {
                    f = 0.0f;
                } else {
                    f = (f2 - f3) / (f4 - f3);
                }
                TimeInterpolator interpolator = valueAnimator.getInterpolator();
                valueAnimator.setInterpolator(this.LJIILLIIL);
                valueAnimator.setCurrentFraction(f);
                valueAnimator.setInterpolator(interpolator);
                valueAnimator.start();
                this.LJII = valueAnimator;
            }
        }

        /* JADX WARN: Type inference failed for: r0v13, types: [X.1ALY] */
        /* JADX WARN: Type inference failed for: r4v0, types: [X.1ALS, android.animation.Animator$AnimatorListener] */
        public AnimatorHelper(View target, boolean z) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.LIZ = target;
            this.LIZIZ = z;
            this.LIZLLL = 1.0f;
            this.LJFF = 0.5f;
            this.LJI = 1.0f;
            ?? r4 = new AnimatorListenerAdapter() { // from class: X.1ALS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (Intrinsics.areEqual(this.a.LJII, animation)) {
                        this.a.LJII = null;
                    }
                }
            };
            this.LJIIIIZZ = r4;
            FastOutSlowInInterpolator fastOutSlowInInterpolator = new FastOutSlowInInterpolator();
            this.LJIIIZ = fastOutSlowInInterpolator;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.setInterpolator(fastOutSlowInInterpolator);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, r4);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1ALX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    SizeSlider.AnimatorHelper animatorHelper = this.a;
                    TimonTransmit.android_view_View_postDelayed(animatorHelper.LIZ, animatorHelper.LJIILJJIL, 1000L);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.a.LIZ.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS228S0100000_46(this, 13));
            this.LJIIJ = valueAnimatorOfFloat;
            this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 396));
            this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 395));
            this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 394));
            this.LJIILJJIL = new Runnable() { // from class: X.1ALY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            };
            this.LJIILL = State.Unknown;
            this.LJIILLIIL = new LinearInterpolator();
        }
    }

    public final void LIZIZ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.d);
        AnimatorHelper animatorHelper = this.c;
        AnimatorHelper.State state = animatorHelper.LJIILL;
        AnimatorHelper.State state2 = AnimatorHelper.State.Hidden;
        if (state != state2) {
            TimonTransmit.android_view_View_removeCallbacks(animatorHelper.LIZ, animatorHelper.LJIILJJIL);
            Animator animator = animatorHelper.LJII;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimator = (ValueAnimator) animatorHelper.LJIIJJI.getValue();
            valueAnimator.start();
            animatorHelper.LJII = valueAnimator;
            animatorHelper.LJIILL = state2;
        }
    }

    public final void setAttachToRight(boolean z) {
        this.b = z;
    }

    public final void setCollapseDown(boolean z) {
        if (this.a != z) {
            this.a = z;
            this.c.LIZIZ = z;
            requestLayout();
        }
    }

    public final void LIZJ(long j) {
        if (j <= 0) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.d);
            this.d.run();
        } else {
            TimonTransmit.android_view_View_postDelayed(this, this.d, j);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float height = this.c.LIZJ * getHeight();
        if (Math.abs(height) < 1.0f) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        if (this.b) {
            canvas.translate(0.0f, -height);
        } else {
            canvas.translate(0.0f, height);
        }
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    this.c.LIZ();
                }
            } else {
                AnimatorHelper animatorHelper = this.c;
                if (animatorHelper.LJIILL == AnimatorHelper.State.Shown) {
                    TimonTransmit.android_view_View_removeCallbacks(animatorHelper.LIZ, animatorHelper.LJIILJJIL);
                    Animator animator = animatorHelper.LJII;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator valueAnimator = (ValueAnimator) animatorHelper.LJIIL.getValue();
                    valueAnimator.setFloatValues(animatorHelper.LJFF, animatorHelper.LJ);
                    Intrinsics.checkNotNull(valueAnimator);
                    float f2 = animatorHelper.LIZJ;
                    float f3 = animatorHelper.LJFF;
                    float f4 = animatorHelper.LJ;
                    if (f4 == f3) {
                        f = 0.0f;
                    } else {
                        f = (f2 - f3) / (f4 - f3);
                    }
                    TimeInterpolator interpolator = valueAnimator.getInterpolator();
                    valueAnimator.setInterpolator(animatorHelper.LJIILLIIL);
                    valueAnimator.setCurrentFraction(f);
                    valueAnimator.setInterpolator(interpolator);
                    valueAnimator.start();
                    animatorHelper.LJII = valueAnimator;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.tex.v.SizeSlider", "com_ss_android_ugc_aweme_editSticker_text_view_SizeSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SizeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final float fApplyDimension = TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics()) / 2;
        setProgressDrawable(new Drawable(fApplyDimension) { // from class: X.0XdE
            public final float LIZ;
            public final Paint LIZIZ;
            public final Paint LIZJ;
            public final Path LIZLLL;
            public final RectF LJ;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                int alpha = this.LIZIZ.getAlpha();
                if (alpha != 0) {
                    if (alpha != 255) {
                        return -3;
                    }
                    return -1;
                }
                return -2;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
                this.LIZIZ.setAlpha(i);
                invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LIZIZ.setColorFilter(colorFilter);
                invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.drawPath(this.LIZLLL, this.LIZJ);
                canvas.drawPath(this.LIZLLL, this.LIZIZ);
            }

            {
                this.LIZ = fApplyDimension;
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(-2130706433);
                this.LIZIZ = paint;
                Paint paint2 = new Paint(1);
                paint2.setColor(1073741824);
                paint2.setStyle(Paint.Style.FILL_AND_STROKE);
                paint2.setMaskFilter(new BlurMaskFilter(2.236068f, BlurMaskFilter.Blur.OUTER));
                this.LIZJ = paint2;
                this.LIZLLL = new Path();
                this.LJ = new RectF();
            }

            @Override // android.graphics.drawable.Drawable
            public final void onBoundsChange(Rect bounds) {
                Intrinsics.checkNotNullParameter(bounds, "bounds");
                Path path = this.LIZLLL;
                path.rewind();
                RectF rectF = this.LJ;
                int i = bounds.left;
                float f = this.LIZ;
                int i2 = bounds.top;
                int i3 = bounds.bottom;
                rectF.set(i - f, ((i2 + i3) / 2.0f) - f, i + f, ((i2 + i3) / 2.0f) + f);
                path.arcTo(this.LJ, 90.0f, 180.0f, false);
                this.LJ.set(bounds.right - (bounds.height() / 2.0f), bounds.top, bounds.right + (bounds.height() / 2.0f), bounds.bottom);
                path.arcTo(this.LJ, -90.0f, 180.0f, false);
                path.close();
                path.setFillType(Path.FillType.WINDING);
            }
        });
        this.c = new AnimatorHelper(this, this.a);
        this.d = new C1ALW(this);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int iMax = Math.max(getThumb().getBounds().height(), getProgressDrawable().getBounds().height());
            AnimatorHelper animatorHelper = this.c;
            float fCoerceIn = RangesKt___RangesKt.coerceIn(iMax / getHeight(), 0.0f, 1.0f);
            if (animatorHelper.LIZLLL != fCoerceIn) {
                animatorHelper.LIZLLL = fCoerceIn;
                float f = fCoerceIn / 2.0f;
                if (animatorHelper.LIZIZ) {
                    animatorHelper.LJ = f - 0.5f;
                    animatorHelper.LJFF = 0.5f;
                    animatorHelper.LJI = f + 0.5f;
                } else {
                    animatorHelper.LJ = 0.5f - f;
                    animatorHelper.LJFF = -0.5f;
                    animatorHelper.LJI = (-0.5f) - f;
                }
            }
        }
    }
}
