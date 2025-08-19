package com.bytedance.photodraweeview.transition;

import X.C0XNL;
import X.C16I0;
import X.C337060D3d;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.photodraweeview.gestures.GestureListener;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.photodraweeview.transition.TransitionLayout;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class TransitionLayout extends FrameLayout implements GestureListener<TransformGestureDetector>, TransitionView, ITransitionParams {
    public final Rect a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final RectF e;
    public final Matrix f;
    public View g;
    public final ValueAnimator h;
    public final TransformGestureDetector i;
    public int j;
    public TransitionView k;
    public final LinkedHashSet<TransitionListener> l;

    /* renamed from: m, reason: collision with root package name */
    public final C16I0 f8101m;
    public long n;
    public boolean o;
    public boolean p;
    public final Rect q;
    public IRestoreTransitionProvider r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8102t;
    public boolean u;

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getDismissAnimationType() {
        return this.f8102t;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public Rect getEnterTransitionStartRect() {
        return this.q;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getPos() {
        return this.s;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public IRestoreTransitionProvider getRestoreTransitionProvider() {
        return this.r;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public long getTransitionAnimationDuration() {
        return this.n;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public final boolean isDragTransitionEnabled() {
        return this.o;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public final boolean isSingleTagDismissEnabled() {
        return this.p;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public float getMaxDragTransitionFactor() {
        return this.f8101m.LIZIZ;
    }

    public final View LIZ() {
        if (getChildCount() < 2) {
            if (this.g == null) {
                this.g = getChildAt(0);
            }
            return this.g;
        }
        throw new IllegalStateException("only allow one child view");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.u = z;
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public final void onGestureBegin(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.j = -1;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDismissAnimationType(int i) {
        this.f8102t = i;
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDragTransitionEnabled(boolean z) {
        this.o = z;
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.f8101m.LIZIZ = f;
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setPos(int i) {
        this.s = i;
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setRestoreTransitionProvider(IRestoreTransitionProvider iRestoreTransitionProvider) {
        this.r = iRestoreTransitionProvider;
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setSingleTagDismissEnabled(boolean z) {
        this.p = z;
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.n = j;
        this.h.setDuration(j);
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public void addTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l.add(listener);
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            transitionView.addTransitionListener(listener);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        View viewLIZ = LIZ();
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new FrameLayout.LayoutParams(-1, -1));
            TimonTransmit.android_view_View_post(viewLIZ, new Runnable() { // from class: X.16I2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransitionLayout transitionLayout = this.a;
                    transitionLayout.c.set(transitionLayout.b);
                }
            });
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public final void removeTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l.remove(listener);
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            transitionView.removeTransitionListener(listener);
        }
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setEnterTransitionStartRect(Rect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.q.set(value);
        TransitionView transitionView = this.k;
        if (transitionView != null) {
            ExtensionsKt.LIZJ(transitionView, this);
        }
    }

    public final void LIZJ(Rect rect) {
        View viewLIZ = LIZ();
        if (viewLIZ != null) {
            this.c.set(rect);
            viewLIZ.setX(rect.left);
            viewLIZ.setY(rect.top);
            viewLIZ.getLayoutParams().width = rect.width();
            viewLIZ.getLayoutParams().height = rect.height();
            viewLIZ.requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.h.isRunning()) {
            return false;
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.u = false;
        }
        if (this.k == null && !this.u) {
            if (motionEvent != null) {
                this.i.LIZIZ(motionEvent);
            }
            ViewParent parent = getParent();
            if (parent != null) {
                if (this.j == 3) {
                    z = true;
                }
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, com.bytedance.photodraweeview.transition.TransitionView
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pho1.tra53.TransitionLayout", "com_bytedance_photodraweeview_transition_TransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDelegateDragTransitionView(TransitionView transitionView) {
        Intrinsics.checkNotNullParameter(transitionView, "transitionView");
        TransitionView transitionView2 = this.k;
        if (transitionView2 != null) {
            Iterator<TransitionListener> it = this.l.iterator();
            while (it.hasNext()) {
                transitionView2.removeTransitionListener(it.next());
            }
        }
        this.k = transitionView;
        Iterator<TransitionListener> it2 = this.l.iterator();
        while (it2.hasNext()) {
            TransitionListener next = it2.next();
            TransitionView transitionView3 = this.k;
            if (transitionView3 != null) {
                transitionView3.addTransitionListener(next);
            }
        }
        TransitionView transitionView4 = this.k;
        if (transitionView4 != null) {
            ExtensionsKt.LIZJ(transitionView4, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionLayout(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        this.e = new RectF();
        this.f = new Matrix();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ValueAnimator.ofFloat(0f, 1f)");
        this.h = valueAnimatorOfFloat;
        TransformGestureDetector transformGestureDetector = new TransformGestureDetector();
        this.i = transformGestureDetector;
        this.j = -1;
        this.l = new LinkedHashSet<>();
        this.f8101m = new C16I0(transformGestureDetector, context);
        this.n = 300L;
        this.o = true;
        this.p = true;
        this.q = new Rect();
        this.s = -1;
        AUListenerS225S0100000_42 aUListenerS225S0100000_42 = new AUListenerS225S0100000_42(this, 0);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.16I1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                onAnimationEnd(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Iterator<TransitionListener> it = this.a.l.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(this.a.j);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Iterator<TransitionListener> it = this.a.l.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(this.a.j);
                }
                this.a.j = -1;
            }
        };
        if (!transformGestureDetector.c.contains(2)) {
            transformGestureDetector.c.add(2);
        }
        valueAnimatorOfFloat.addUpdateListener(aUListenerS225S0100000_42);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, animatorListener);
        valueAnimatorOfFloat.setDuration(getTransitionAnimationDuration());
        transformGestureDetector.a.add(this);
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public final void onGestureEnd(TransformGestureDetector detector) {
        View restoreView;
        Rect rectLIZ;
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.f8101m.LIZ();
        if (this.j == 3) {
            Iterator<TransitionListener> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.j);
            }
            C16I0 c16i0 = this.f8101m;
            if (c16i0.LIZJ.f / c16i0.LIZ > c16i0.LIZIZ) {
                this.a.set(this.c);
                IRestoreTransitionProvider restoreTransitionProvider = getRestoreTransitionProvider();
                if (restoreTransitionProvider != null && (restoreView = restoreTransitionProvider.getRestoreView(getPos())) != null && (rectLIZ = C337060D3d.LIZ(restoreView)) != null && !rectLIZ.isEmpty()) {
                    Rect rect = this.b;
                    Intrinsics.checkNotNull(rectLIZ);
                    rect.set(rectLIZ);
                } else {
                    this.f.reset();
                    if (getDismissAnimationType() == 0) {
                        this.f.postScale(0.1f, 0.1f, this.c.centerX(), this.c.centerY());
                    }
                    this.d.set(this.a);
                    LIZIZ(this.f, this.d);
                    this.b.set(this.d);
                }
                this.j = 2;
                this.h.start();
                return;
            }
            this.a.set(this.c);
            this.j = 1;
            this.h.start();
        }
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public final void onGestureUpdate(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (this.i.getGestureIntent() == 4 && this.j != 3 && this.o) {
            this.j = 3;
            Iterator<TransitionListener> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().onTransitionBegin(this.j);
            }
            this.a.set(this.c);
        }
        if (this.j == 3) {
            this.f.reset();
            this.f.postScale(this.f8101m.LIZ(), this.f8101m.LIZ(), this.a.centerX(), this.a.centerY());
            Matrix matrix = this.f;
            TransformGestureDetector transformGestureDetector = this.i;
            matrix.postTranslate(transformGestureDetector.e, transformGestureDetector.f);
            this.d.set(this.a);
            LIZIZ(this.f, this.d);
            LIZJ(this.d);
            Iterator<TransitionListener> it2 = this.l.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChanged(this.j, this.f8101m.LIZJ.f / r2.LIZ);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.j == -1) {
            this.b.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void LIZIZ(Matrix matrix, Rect set) {
        this.e.set(set);
        matrix.mapRect(this.e);
        RectF rectF = this.e;
        Intrinsics.checkNotNullParameter(set, "$this$set");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        set.left = (int) rectF.left;
        set.top = (int) rectF.top;
        set.right = (int) rectF.right;
        set.bottom = (int) rectF.bottom;
    }
}
