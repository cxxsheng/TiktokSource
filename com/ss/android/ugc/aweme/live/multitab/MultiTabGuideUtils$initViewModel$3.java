package com.ss.android.ugc.aweme.live.multitab;

import X.C1621630sBy;
import X.C839660Wq1;
import X.C858480XfH;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final /* synthetic */ class MultiTabGuideUtils$initViewModel$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public MultiTabGuideUtils$initViewModel$3(Object obj) {
        super(1, obj, MultiTabGuideUtils.class, "showGuide", "showGuide(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        MultiTabGuideUtils multiTabGuideUtils = (MultiTabGuideUtils) this.receiver;
        if (i != 1) {
            if (i != 2) {
                multiTabGuideUtils.getClass();
                return;
            }
            final C858480XfH c858480XfH = multiTabGuideUtils.LIZJ;
            RecyclerView recyclerView = multiTabGuideUtils.LJII;
            MultiTabPageFragment multiTabPageFragment = multiTabGuideUtils.LIZIZ.d.c;
            c858480XfH.getClass();
            if (recyclerView == null || multiTabPageFragment == null) {
                return;
            }
            c858480XfH.LIZIZ();
            c858480XfH.LIZJ = recyclerView;
            c858480XfH.LIZLLL = multiTabPageFragment;
            Context context = recyclerView.getContext();
            if (context != null) {
                c858480XfH.LJI = ViewConfiguration.get(context).getScaledPagingTouchSlop() * 2;
            }
            RecyclerView recyclerView2 = c858480XfH.LIZJ;
            if (recyclerView2 != null) {
                recyclerView2.addOnItemTouchListener(c858480XfH.LJII);
            }
            RecyclerView recyclerView3 = c858480XfH.LIZJ;
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(c858480XfH.LJIIIIZZ);
            }
            RecyclerView recyclerView4 = c858480XfH.LIZJ;
            if (recyclerView4 != null) {
                C839660Wq1.LIZ(recyclerView4, true);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C1621630sBy.LJJI() - 20, ((C1621630sBy.LJJI() - 20) - C1621630sBy.LIZJ(40.0f)) - c858480XfH.LJI);
            valueAnimatorOfFloat.setDuration(5450L);
            valueAnimatorOfFloat.setInterpolator(new TimeInterpolator() { // from class: X.0XfM
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    if (f < 0.119266056f) {
                        return f / 0.119266056f;
                    }
                    return 1.0f;
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(c858480XfH, 69));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0XfI
                public DelegateAnimatorListener _d_p;
                public boolean a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!this.a) {
                        C858480XfH c858480XfH2 = c858480XfH;
                        if (c858480XfH2.LIZIZ) {
                            MotionEvent motionEventLIZ = c858480XfH2.LIZ(c858480XfH2.LJFF, 1);
                            RecyclerView recyclerView5 = c858480XfH2.LIZJ;
                            if (recyclerView5 != null) {
                                recyclerView5.onTouchEvent(motionEventLIZ);
                            }
                            motionEventLIZ.recycle();
                            c858480XfH2.LIZIZ();
                        }
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a = false;
                }
            });
            c858480XfH.LIZ = valueAnimatorOfFloat;
            c858480XfH.LIZIZ = true;
            c858480XfH.LJ = System.currentTimeMillis();
            MotionEvent motionEventLIZ = c858480XfH.LIZ(C1621630sBy.LJJI() - 20, 0);
            RecyclerView recyclerView5 = c858480XfH.LIZJ;
            if (recyclerView5 != null) {
                recyclerView5.onTouchEvent(motionEventLIZ);
            }
            motionEventLIZ.recycle();
            Animator animator = c858480XfH.LIZ;
            if (animator == null) {
                return;
            }
            animator.start();
            return;
        }
        MultiTabPageFragment multiTabPageFragment2 = multiTabGuideUtils.LIZIZ.d.c;
        if (multiTabPageFragment2 == null) {
            return;
        }
        MultiTabPageFragment.vV(multiTabPageFragment2, true, 300L, true, 2);
    }
}
