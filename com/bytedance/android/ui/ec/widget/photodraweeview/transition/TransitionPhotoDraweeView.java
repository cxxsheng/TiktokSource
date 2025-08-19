package com.bytedance.android.ui.ec.widget.photodraweeview.transition;

import X.C0XNL;
import X.InterfaceC20585815a9;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.PhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.DefaultGestureHandler;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionZoomableControllerImp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TransitionPhotoDraweeView extends PhotoDraweeView implements InterfaceC20585815a9, ITransitionParams {
    public final TransitionZoomableControllerImp controllerImp;
    public final TransitionListener transitionListenerWrapper;
    public final LinkedHashSet<TransitionListener> transitionListeners;

    public void com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public Function0<Rect> getGetExitRect() {
        return this.controllerImp.getGetExitRect();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public float getMaxDragTransitionFactor() {
        return this.controllerImp.getMaxDragTransitionFactor();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public Rect getStartRect() {
        return this.controllerImp.getStartRect();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public long getTransitionAnimationDuration() {
        return this.controllerImp.getTransitionAnimationDuration();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public boolean isDragReturnAnimationEnabled() {
        return this.controllerImp.isDragReturnAnimationEnabled();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public boolean isDragTransitionEnabled() {
        return this.controllerImp.isDragTransitionEnabled();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public boolean isSingleTagDismissEnabled() {
        return this.controllerImp.isSingleTagDismissEnabled();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setDragReturnAnimationEnabled(boolean z) {
        this.controllerImp.setDragReturnAnimationEnabled(z);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setDragTransitionEnabled(boolean z) {
        this.controllerImp.setDragTransitionEnabled(z);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setGetExitRect(Function0<Rect> function0) {
        this.controllerImp.setGetExitRect(function0);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.controllerImp.setMaxDragTransitionFactor(f);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setSingleTagDismissEnabled(boolean z) {
        this.controllerImp.setSingleTagDismissEnabled(z);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setStartRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.controllerImp.setStartRect(rect);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.controllerImp.setTransitionAnimationDuration(j);
    }

    @Override // X.InterfaceC20585815a9
    public void dismissAnimated() {
        this.controllerImp.dismissAnimated();
    }

    public final float getScaleFactor() {
        return this.controllerImp.getScaleFactor();
    }

    public static void com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(TransitionPhotoDraweeView transitionPhotoDraweeView) {
        transitionPhotoDraweeView.com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(transitionPhotoDraweeView);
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionPhotoDraweeView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setZoomListener(final Function1<? super Float, Unit> scaleListener) {
        Intrinsics.checkNotNullParameter(scaleListener, "scaleListener");
        final ZoomableController.Listener listener = this.controllerImp.getListener();
        this.controllerImp.setListener(new ZoomableController.Listener() { // from class: X.15aC
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController.Listener
            public final void onTransformChanged(Matrix matrix) {
                ZoomableController.Listener listener2 = listener;
                if (listener2 != null) {
                    listener2.onTransformChanged(matrix);
                }
                scaleListener.invoke(Float.valueOf(this.controllerImp.getScaleFactor()));
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TransitionPhotoDraweeView transitionPhotoDraweeView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(transitionPhotoDraweeView.com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, transitionPhotoDraweeView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.pho1.tra53.TransitionPhotoDraweeView", "com_bytedance_android_ui_ec_widget_photodraweeview_transition_TransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, new TransitionZoomableControllerImp(new TransformGestureDetector(), context));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i, final TransitionZoomableControllerImp transitionZoomableControllerImp) {
        super(context, attributeSet, i, false);
        this.controllerImp = transitionZoomableControllerImp;
        this.transitionListeners = new LinkedHashSet<>();
        TransitionListener transitionListener = new TransitionListener() { // from class: X.0DT0
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i2) {
                Iterator<TransitionListener> it = this.a.transitionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i2);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i2) {
                Iterator<TransitionListener> it = this.a.transitionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i2);
                }
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i2, float f) {
                Iterator<TransitionListener> it = this.a.transitionListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i2, f);
                }
            }
        };
        this.transitionListenerWrapper = transitionListener;
        transitionZoomableControllerImp.addTransitionListener(transitionListener);
        setZoomableControllerImp(transitionZoomableControllerImp);
        setGestureHandler(new DefaultGestureHandler(transitionZoomableControllerImp) { // from class: X.15aD
            public final TransitionZoomableControllerImp a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(transitionZoomableControllerImp);
                Intrinsics.checkNotNullParameter(transitionZoomableControllerImp, "transitionZoomableControllerImp");
                this.a = transitionZoomableControllerImp;
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.DefaultGestureHandler, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.isSingleTagDismissEnabled()) {
                    this.a.dismissAnimated();
                    return true;
                }
                return true;
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.DefaultGestureHandler, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.a.isInDragTransitionState()) {
                    return false;
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }
}
