package com.ss.android.ugc.aweme.minilunaplayer.views.seek;

import X.C1098904Bk;
import X.C1900440zRf;
import X.InterpolatorC299830BiM;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SeekbarAnimationController {
    public static final int LJIIIZ = C1098904Bk.LIZIZ(5);
    public static final int LJIIJ = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070912);
    public static final float LJIIJJI = C1098904Bk.LIZ(2.5f);
    public static final float LJIIL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070913);
    public static final float LJIILIIL = C1098904Bk.LIZ(6.5f);
    public static final float LJIILJJIL = C1098904Bk.LIZ(4.5f);
    public final SeekBar LIZ;
    public final RectF LIZIZ;
    public float LIZJ;
    public final float LIZLLL;
    public Rect LJ;
    public RectF LJFF;
    public State LJI;
    public Animator LJII;
    public float LJIIIIZZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ZOOM_IN;
        public static final State ZOOM_OUT;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("ZOOM_IN", 0);
            ZOOM_IN = state;
            State state2 = new State("ZOOM_OUT", 1);
            ZOOM_OUT = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZ(boolean z) {
        Pair pair;
        InterpolatorC299830BiM interpolatorC299830BiM;
        if (z) {
            pair = TuplesKt.to(Float.valueOf(this.LJIIIIZZ), Float.valueOf(1.0f));
        } else {
            pair = TuplesKt.to(Float.valueOf(this.LJIIIIZZ), Float.valueOf(0.0f));
        }
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        Animator animator = this.LJII;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        if (z) {
            interpolatorC299830BiM = new InterpolatorC299830BiM(23);
        } else {
            interpolatorC299830BiM = new InterpolatorC299830BiM(24);
        }
        valueAnimatorOfFloat.setInterpolator(interpolatorC299830BiM);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS228S0100000_46(this, 26));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1Ax1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJII = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJII = null;
            }
        });
        valueAnimatorOfFloat.start();
        this.LJII = valueAnimatorOfFloat;
    }

    public SeekbarAnimationController(SeekBar mSeekBar, RectF mBgRect) {
        Intrinsics.checkNotNullParameter(mSeekBar, "mSeekBar");
        Intrinsics.checkNotNullParameter(mBgRect, "mBgRect");
        this.LIZ = mSeekBar;
        this.LIZIZ = mBgRect;
        this.LIZJ = LJIILJJIL;
        this.LIZLLL = LJIIL;
        this.LJI = State.ZOOM_OUT;
    }
}
