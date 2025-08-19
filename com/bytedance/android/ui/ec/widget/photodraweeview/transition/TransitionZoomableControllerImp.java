package com.bytedance.android.ui.ec.widget.photodraweeview.transition;

import X.InterfaceC20585815a9;
import Y.AUListenerS225S0100000_42;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.android.ui.ec.widget.photodraweeview.DragActionHelper;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionZoomableControllerImp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class TransitionZoomableControllerImp extends ZoomableControllerImp implements InterfaceC20585815a9 {
    public boolean allowDragTransition;
    public final float dismissScaleFactor;
    public final DragActionHelper dragActionHelper;
    public Function0<Rect> getExitRect;
    public boolean isDragReturnAnimationEnabled;
    public boolean isDragTransitionEnabled;
    public boolean isSingleTagDismissEnabled;
    public final Matrix newTransform;
    public Rect startRect;
    public long transitionAnimationDuration;
    public final ValueAnimator.AnimatorUpdateListener transitionAnimatorListener;
    public final LinkedHashSet<TransitionListener> transitionListeners;
    public final Matrix transitionStartMatrix;
    public int transitionState;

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
        this.transitionStartMatrix.set(getActiveTransform());
        dismissAnimatedInternal(true);
    }

    public final boolean isInDragTransitionState() {
        if (this.transitionState == 3) {
            return true;
        }
        return false;
    }

    private final void resumeAnimated() {
        this.transitionState = 1;
        setDisableGesture(true);
        this.newTransform.set(this.transitionStartMatrix);
        Iterator<TransitionListener> it = this.transitionListeners.iterator();
        while (it.hasNext()) {
            it.next().onTransitionBegin(this.transitionState);
        }
        setTransformAnimated(this.newTransform, getTransitionAnimationDuration(), new Runnable() { // from class: X.15aB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setDisableGesture(false);
                TransitionZoomableControllerImp transitionZoomableControllerImp = this.a;
                Iterator<TransitionListener> it2 = transitionZoomableControllerImp.transitionListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onTransitionEnd(transitionZoomableControllerImp.transitionState);
                }
            }
        }, this.transitionAnimatorListener);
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

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.transitionAnimationDuration = j;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp, com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureBegin(TransformGestureDetector transformGestureDetector) {
        onGestureBegin(transformGestureDetector);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp, com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureEnd(TransformGestureDetector transformGestureDetector) {
        onGestureEnd(transformGestureDetector);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp, com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        onGestureUpdate(transformGestureDetector);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.dragActionHelper.setMaxDragTransitionFactor(f);
    }

    @Override // X.InterfaceC20585815a9
    public void addTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.transitionListeners.add(listener);
    }

    @Override // X.InterfaceC20585815a9
    public void removeTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.transitionListeners.remove(listener);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setStartRect(Rect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.startRect.set(value);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp, com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void onGestureBegin(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        super.onGestureBegin(detector);
        if (isDisableGesture()) {
            return;
        }
        this.transitionState = -1;
        this.allowDragTransition = !isImageOutTopEdge();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp, com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void onGestureEnd(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (isDisableGesture()) {
            return;
        }
        if (this.transitionState == 3) {
            Iterator<TransitionListener> it = this.transitionListeners.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.transitionState);
            }
            if (this.dragActionHelper.isDragOutSatisfied()) {
                dismissAnimatedInternal$default(this, false, 1, null);
                return;
            } else {
                resumeAnimated();
                return;
            }
        }
        super.onGestureEnd(detector);
    }

    private final void calculateDragGestureTransform(Matrix matrix) {
        RectF imageBounds = getImageBounds();
        matrix.set(this.transitionStartMatrix);
        float translationY = getDetector().getTranslationY();
        float scaleFactorWhenDragState = this.dragActionHelper.getScaleFactorWhenDragState();
        matrix.postScale(scaleFactorWhenDragState, scaleFactorWhenDragState, imageBounds.centerX(), imageBounds.centerY());
        Iterator<TransitionListener> it = this.transitionListeners.iterator();
        while (it.hasNext()) {
            it.next().onTransitionChanged(this.transitionState, this.dragActionHelper.getDragFactor());
        }
        if (isTranslationEnabled()) {
            matrix.postTranslate(getDetector().getTranslationX(), translationY);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp, com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void onGestureUpdate(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (!isDisableGesture() && !isAnimatingOrScrolling()) {
            if (isDragTransitionEnabled() && detector.getGestureIntent() == 4 && this.allowDragTransition && this.transitionState == -1) {
                this.transitionState = 3;
                this.transitionStartMatrix.set(getActiveTransform());
                Iterator<TransitionListener> it = this.transitionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(this.transitionState);
                }
            }
            if (this.transitionState == 3) {
                Matrix activeTransform = getActiveTransform();
                Intrinsics.checkNotNullExpressionValue(activeTransform, "getActiveTransform(...)");
                calculateDragGestureTransform(activeTransform);
                onTransformChanged();
                return;
            }
            super.onGestureUpdate(detector);
        }
    }

    private final void dismissAnimatedInternal(boolean z) {
        Rect startRect;
        this.transitionState = 2;
        setDisableGesture(true);
        this.newTransform.set(getActiveTransform());
        Function0<Rect> getExitRect = getGetExitRect();
        if (getExitRect == null || (startRect = getExitRect.invoke()) == null || !(true ^ startRect.isEmpty())) {
            startRect = getStartRect();
        }
        if (!startRect.isEmpty() && isDragReturnAnimationEnabled()) {
            float fWidth = startRect.width() / getTransformedImageBounds().width();
            this.newTransform.postScale(fWidth, fWidth, getTransformedImageBounds().centerX(), getTransformedImageBounds().centerY());
            this.newTransform.postTranslate(startRect.centerX() - getTransformedImageBounds().centerX(), startRect.exactCenterY() - getTransformedImageBounds().centerY());
        } else if (z) {
            this.newTransform.postTranslate(getImageBounds().centerX() - getTransformedImageBounds().centerX(), getImageBounds().centerY() - getTransformedImageBounds().centerY());
            Matrix matrix = this.newTransform;
            float f = this.dismissScaleFactor;
            matrix.postScale(f, f, getImageBounds().centerX(), getImageBounds().centerY());
        } else {
            Matrix matrix2 = this.newTransform;
            float f2 = this.dismissScaleFactor;
            matrix2.postScale(f2, f2, getTransformedImageBounds().centerX(), getTransformedImageBounds().centerY());
        }
        Iterator<TransitionListener> it = this.transitionListeners.iterator();
        while (it.hasNext()) {
            it.next().onTransitionBegin(this.transitionState);
        }
        setTransformAnimated(this.newTransform, getTransitionAnimationDuration(), new Runnable() { // from class: X.15aA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransitionZoomableControllerImp transitionZoomableControllerImp = this.a;
                Iterator<TransitionListener> it2 = transitionZoomableControllerImp.transitionListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onTransitionEnd(transitionZoomableControllerImp.transitionState);
                }
            }
        }, this.transitionAnimatorListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionZoomableControllerImp(TransformGestureDetector transformGestureDetector, Context context) {
        super(transformGestureDetector, context);
        Intrinsics.checkNotNullParameter(transformGestureDetector, "transformGestureDetector");
        Intrinsics.checkNotNullParameter(context, "context");
        this.transitionListeners = new LinkedHashSet<>();
        this.transitionState = -1;
        this.newTransform = new Matrix();
        this.allowDragTransition = true;
        this.transitionStartMatrix = new Matrix();
        this.dismissScaleFactor = 0.1f;
        this.dragActionHelper = new DragActionHelper(context, transformGestureDetector);
        this.transitionAnimatorListener = new AUListenerS225S0100000_42(this, 7);
        this.transitionAnimationDuration = 300L;
        this.isDragTransitionEnabled = true;
        this.isSingleTagDismissEnabled = true;
        this.startRect = new Rect();
    }

    public static /* synthetic */ void dismissAnimatedInternal$default(TransitionZoomableControllerImp transitionZoomableControllerImp, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            transitionZoomableControllerImp.dismissAnimatedInternal(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissAnimatedInternal");
    }
}
