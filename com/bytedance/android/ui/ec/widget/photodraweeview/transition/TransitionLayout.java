package com.bytedance.android.ui.ec.widget.photodraweeview.transition;

import X.C0XNL;
import X.C20585615a7;
import X.InterfaceC20585815a9;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.DragActionHelper;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class TransitionLayout extends FrameLayout implements GestureListener<TransformGestureDetector>, InterfaceC20585815a9, ITransitionParams {
    public final ValueAnimator alphaAnimator;
    public final ValueAnimator animator;
    public final C20585615a7 animatorListener;
    public final ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
    public View childView;
    public ViewGroup.LayoutParams childViewLayoutParams;
    public final TransformGestureDetector detector;
    public final ValueAnimator.AnimatorUpdateListener dismissAlphaAnimatorUpdateListener;
    public final DragActionHelper dragActionHelper;
    public Rect endWorkingRect;
    public Function0<Rect> getExitRect;
    public boolean isChildViewRequestDisallowInterceptTouchEvent;
    public boolean isDragReturnAnimationEnabled;
    public boolean isDragTransitionEnabled;
    public boolean isSingleTagDismissEnabled;
    public float maxDragTransitionFactor;
    public float savedScaleFactor;
    public Rect startRect;
    public final FrameLayout.LayoutParams tempLayoutParams;
    public long transitionAnimationDuration;
    public final LinkedHashSet<TransitionListener> transitionListeners;
    public int transitionState;
    public InterfaceC20585815a9 transitionViewDelegate;
    public final Rect workingRect;
    public final RectF workingRectF;
    public Rect workingStartRect;
    public final Matrix workingTransform;

    public boolean com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionLayout__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public Function0<Rect> getGetExitRect() {
        return this.getExitRect;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public Rect getStartRect() {
        return this.startRect;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public long getTransitionAnimationDuration() {
        return this.transitionAnimationDuration;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public boolean isDragReturnAnimationEnabled() {
        return this.isDragReturnAnimationEnabled;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public boolean isDragTransitionEnabled() {
        return this.isDragTransitionEnabled;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public boolean isSingleTagDismissEnabled() {
        return this.isSingleTagDismissEnabled;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public float getMaxDragTransitionFactor() {
        return this.dragActionHelper.getMaxDragTransitionFactor();
    }

    @Override // X.InterfaceC20585815a9
    public void dismissAnimated() {
        InterfaceC20585815a9 interfaceC20585815a9 = this.transitionViewDelegate;
        if (interfaceC20585815a9 != null) {
            interfaceC20585815a9.dismissAnimated();
        } else {
            useTempLayoutParams();
            dismissAnimatedInternal();
        }
    }

    private final Rect getExitRectInner() {
        Rect rectInvoke;
        Function0<Rect> getExitRect = getGetExitRect();
        if (getExitRect != null && (rectInvoke = getExitRect.invoke()) != null && (!rectInvoke.isEmpty())) {
            return rectInvoke;
        }
        return getStartRect();
    }

    public final View checkAndGetChildView() {
        if (getChildCount() < 2) {
            if (this.childView == null) {
                this.childView = getChildAt(0);
            }
            return this.childView;
        }
        throw new IllegalStateException("only allow one child view");
    }

    public final boolean isEnableDismissTransition() {
        if (this.transitionViewDelegate == null && getExitRectInner().isEmpty()) {
            return false;
        }
        return true;
    }

    public final void useTempLayoutParams() {
        View viewCheckAndGetChildView = checkAndGetChildView();
        if (viewCheckAndGetChildView != null) {
            this.childViewLayoutParams = viewCheckAndGetChildView.getLayoutParams();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCheckAndGetChildView, this.tempLayoutParams);
        }
    }

    private final void dismissAnimatedInternal() {
        Rect exitRectInner = getExitRectInner();
        View viewCheckAndGetChildView = checkAndGetChildView();
        if (viewCheckAndGetChildView != null) {
            this.workingStartRect.set(0, 0, viewCheckAndGetChildView.getMeasuredWidth(), viewCheckAndGetChildView.getMeasuredHeight());
        }
        this.endWorkingRect.set(exitRectInner);
        this.transitionState = 2;
        setChildExitSize(exitRectInner);
        this.animator.start();
        if (exitRectInner.isEmpty() || this.workingStartRect.isEmpty()) {
            this.alphaAnimator.start();
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setDragReturnAnimationEnabled(boolean z) {
        this.isDragReturnAnimationEnabled = z;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setDragTransitionEnabled(boolean z) {
        this.isDragTransitionEnabled = z;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setGetExitRect(Function0<Rect> function0) {
        this.getExitRect = function0;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setSingleTagDismissEnabled(boolean z) {
        this.isSingleTagDismissEnabled = z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.isChildViewRequestDisallowInterceptTouchEvent = z;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.maxDragTransitionFactor = f;
        this.dragActionHelper.setMaxDragTransitionFactor(f);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureBegin(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.transitionState = -1;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setStartRect(Rect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.startRect.set(value);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.transitionAnimationDuration = j;
        this.animator.setDuration(j);
        this.alphaAnimator.setDuration(j);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionLayout(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setChildExitSize(Rect rect) {
        if (!rect.isEmpty()) {
            ViewGroup.LayoutParams layoutParams = this.childViewLayoutParams;
            if (layoutParams != null) {
                layoutParams.height = rect.height();
            }
            ViewGroup.LayoutParams layoutParams2 = this.childViewLayoutParams;
            if (layoutParams2 != null) {
                layoutParams2.width = rect.width();
            }
        }
    }

    @Override // X.InterfaceC20585815a9
    public void addTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.transitionListeners.add(listener);
        InterfaceC20585815a9 interfaceC20585815a9 = this.transitionViewDelegate;
        if (interfaceC20585815a9 != null) {
            interfaceC20585815a9.addTransitionListener(listener);
        }
    }

    @Override // X.InterfaceC20585815a9
    public void removeTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.transitionListeners.remove(listener);
        InterfaceC20585815a9 interfaceC20585815a9 = this.transitionViewDelegate;
        if (interfaceC20585815a9 != null) {
            interfaceC20585815a9.removeTransitionListener(listener);
        }
    }

    public final void startEnterTransition(final Rect startRect) {
        Intrinsics.checkNotNullParameter(startRect, "startRect");
        if (this.animator.isRunning()) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.15a8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransitionLayout transitionLayout = this.a;
                transitionLayout.transitionState = 0;
                transitionLayout.workingStartRect.set(startRect);
                this.a.setStartRect(startRect);
                this.a.animator.start();
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (this.animator.isRunning()) {
            return false;
        }
        if (ev.getAction() == 0) {
            this.isChildViewRequestDisallowInterceptTouchEvent = false;
        }
        if (this.transitionViewDelegate == null && !this.isChildViewRequestDisallowInterceptTouchEvent) {
            this.detector.onTouchEvent(ev);
            ViewParent parent = getParent();
            if (parent != null) {
                if (this.transitionState == 3) {
                    z = true;
                }
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void setDelegateDragTransitionView(InterfaceC20585815a9 transitionView) {
        Intrinsics.checkNotNullParameter(transitionView, "transitionView");
        this.transitionViewDelegate = transitionView;
        Iterator<TransitionListener> it = this.transitionListeners.iterator();
        while (it.hasNext()) {
            TransitionListener next = it.next();
            InterfaceC20585815a9 interfaceC20585815a9 = this.transitionViewDelegate;
            if (interfaceC20585815a9 != null) {
                interfaceC20585815a9.addTransitionListener(next);
            }
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureEnd(TransformGestureDetector detector) {
        Rect startRect;
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.savedScaleFactor = this.dragActionHelper.getScaleFactorWhenDragState();
        if (this.transitionState == 3) {
            Iterator<TransitionListener> it = this.transitionListeners.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.transitionState);
            }
            if (this.dragActionHelper.isDragOutSatisfied()) {
                this.workingStartRect.set(this.workingRect);
                Function0<Rect> getExitRect = getGetExitRect();
                if (getExitRect == null || (startRect = getExitRect.invoke()) == null || !(true ^ startRect.isEmpty())) {
                    startRect = getStartRect();
                }
                if (!startRect.isEmpty() && isDragReturnAnimationEnabled()) {
                    this.endWorkingRect.set(startRect);
                    setChildExitSize(startRect);
                } else {
                    this.workingTransform.reset();
                    this.workingTransform.postScale(0.1f, 0.1f, this.workingRect.centerX(), this.workingRect.centerY());
                    this.workingRectF.set(this.endWorkingRect);
                    this.workingTransform.mapRect(this.workingRectF);
                    set(this.workingRect, this.workingRectF);
                    this.endWorkingRect.set(this.workingRect);
                }
                this.transitionState = 2;
                this.animator.start();
                if (startRect.isEmpty()) {
                    this.alphaAnimator.start();
                    return;
                }
                return;
            }
            this.workingStartRect.set(this.workingRect);
            this.transitionState = 1;
            this.animator.start();
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureUpdate(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (this.detector.getGestureIntent() == 4 && this.transitionState != 3 && isDragTransitionEnabled()) {
            this.transitionState = 3;
            Iterator<TransitionListener> it = this.transitionListeners.iterator();
            while (it.hasNext()) {
                it.next().onTransitionBegin(this.transitionState);
            }
            useTempLayoutParams();
        }
        if (this.transitionState == 3) {
            this.workingTransform.reset();
            this.workingTransform.postTranslate(this.detector.getTranslationX(), this.detector.getTranslationY());
            this.workingTransform.postScale(this.dragActionHelper.getScaleFactorWhenDragState(), this.dragActionHelper.getScaleFactorWhenDragState(), this.workingRect.centerX(), this.workingRect.centerY());
            this.workingRectF.set(this.endWorkingRect);
            this.workingTransform.mapRect(this.workingRectF);
            set(this.workingRect, this.workingRectF);
            View viewCheckAndGetChildView = checkAndGetChildView();
            if (viewCheckAndGetChildView != null) {
                transformView(this.workingRect, viewCheckAndGetChildView);
            }
            Iterator<TransitionListener> it2 = this.transitionListeners.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChanged(this.transitionState, this.dragActionHelper.getDragFactor());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View viewCheckAndGetChildView = checkAndGetChildView();
        if (viewCheckAndGetChildView != null && this.transitionState == -1) {
            this.endWorkingRect.set(0, 0, viewCheckAndGetChildView.getMeasuredWidth(), viewCheckAndGetChildView.getMeasuredHeight());
        }
    }

    public final void set(Rect rect, RectF rectF) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        rect.left = (int) rectF.left;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
    }

    public static boolean com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TransitionLayout transitionLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(transitionLayout.com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, transitionLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.pho1.tra53.TransitionLayout", "com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void transformView(Rect rect, View view) {
        view.setX(rect.left);
        view.setY(rect.top);
        view.getLayoutParams().width = rect.width();
        view.getLayoutParams().height = rect.height();
        view.requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.15a7, android.animation.Animator$AnimatorListener] */
    public TransitionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.workingStartRect = new Rect();
        this.endWorkingRect = new Rect();
        this.workingRect = new Rect();
        this.workingRectF = new RectF();
        this.workingTransform = new Matrix();
        this.tempLayoutParams = new FrameLayout.LayoutParams(0, 0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.animator = valueAnimatorOfFloat;
        TransformGestureDetector transformGestureDetector = new TransformGestureDetector();
        this.detector = transformGestureDetector;
        this.transitionState = -1;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.alphaAnimator = valueAnimatorOfFloat2;
        this.transitionListeners = new LinkedHashSet<>();
        AUListenerS225S0100000_42 aUListenerS225S0100000_42 = new AUListenerS225S0100000_42(this, 6);
        this.dismissAlphaAnimatorUpdateListener = aUListenerS225S0100000_42;
        this.dragActionHelper = new DragActionHelper(context, transformGestureDetector);
        this.savedScaleFactor = 1.0f;
        this.transitionAnimationDuration = 300L;
        this.isDragTransitionEnabled = true;
        this.maxDragTransitionFactor = 0.4f;
        this.isSingleTagDismissEnabled = true;
        this.startRect = new Rect();
        AUListenerS225S0100000_42 aUListenerS225S0100000_422 = new AUListenerS225S0100000_42(this, 5);
        this.animatorUpdateListener = aUListenerS225S0100000_422;
        ?? r0 = new Animator.AnimatorListener() { // from class: X.15a7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TransitionLayout transitionLayout = this.a;
                Iterator<TransitionListener> it = transitionLayout.transitionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(transitionLayout.transitionState);
                }
                View viewCheckAndGetChildView = this.a.checkAndGetChildView();
                if (viewCheckAndGetChildView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCheckAndGetChildView, this.a.childViewLayoutParams);
                }
                this.a.transitionState = -1;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TransitionLayout transitionLayout = this.a;
                Iterator<TransitionListener> it = transitionLayout.transitionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(transitionLayout.transitionState);
                }
                TransitionLayout transitionLayout2 = this.a;
                if (transitionLayout2.transitionState == 0) {
                    transitionLayout2.useTempLayoutParams();
                }
            }
        };
        this.animatorListener = r0;
        transformGestureDetector.ignoreInitGestureIntent(2);
        valueAnimatorOfFloat.addUpdateListener(aUListenerS225S0100000_422);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, r0);
        valueAnimatorOfFloat.setDuration(getTransitionAnimationDuration());
        valueAnimatorOfFloat2.setDuration(getTransitionAnimationDuration());
        valueAnimatorOfFloat2.addUpdateListener(aUListenerS225S0100000_42);
        transformGestureDetector.addListener(this);
    }
}
