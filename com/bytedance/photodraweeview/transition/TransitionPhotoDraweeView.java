package com.bytedance.photodraweeview.transition;

import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.photodraweeview.PhotoDraweeView;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.photodraweeview.gestures.TransitionGestureHandler;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TransitionPhotoDraweeView extends PhotoDraweeView implements TransitionView, ITransitionParams {
    public final LinkedHashSet<TransitionListener> k;
    public final TransitionZoomableControllerImp l;

    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getDismissAnimationType() {
        return this.l.getDismissAnimationType();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public Rect getEnterTransitionStartRect() {
        return this.l.getEnterTransitionStartRect();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public float getMaxDragTransitionFactor() {
        return this.l.getMaxDragTransitionFactor();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getPos() {
        return this.l.getPos();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public IRestoreTransitionProvider getRestoreTransitionProvider() {
        return this.l.getRestoreTransitionProvider();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public long getTransitionAnimationDuration() {
        return this.l.getTransitionAnimationDuration();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public final boolean isDragTransitionEnabled() {
        return this.l.isDragTransitionEnabled();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public final boolean isSingleTagDismissEnabled() {
        return this.l.isSingleTagDismissEnabled();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDismissAnimationType(int i) {
        this.l.setDismissAnimationType(i);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDragTransitionEnabled(boolean z) {
        this.l.setDragTransitionEnabled(z);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setEnterTransitionStartRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.l.setEnterTransitionStartRect(rect);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.l.setMaxDragTransitionFactor(f);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setPos(int i) {
        this.l.setPos(i);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setRestoreTransitionProvider(IRestoreTransitionProvider iRestoreTransitionProvider) {
        this.l.setRestoreTransitionProvider(iRestoreTransitionProvider);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setSingleTagDismissEnabled(boolean z) {
        this.l.setSingleTagDismissEnabled(z);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.l.setTransitionAnimationDuration(j);
    }

    public final void dismissAnimated() {
        this.l.dismissAnimated();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public final void addTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k.add(listener);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public final void removeTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k.remove(listener);
    }

    @Override // com.bytedance.photodraweeview.PhotoDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.pho1.tra53.TransitionPhotoDraweeView", "com_bytedance_photodraweeview_transition_TransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        TransitionZoomableControllerImp transitionZoomableControllerImp = new TransitionZoomableControllerImp(new TransformGestureDetector(), context);
        super(context, attributeSet, i);
        this.l = transitionZoomableControllerImp;
        this.k = new LinkedHashSet<>();
        transitionZoomableControllerImp.addTransitionListener(new TransitionListener() { // from class: X.16I7
            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i2) {
                Iterator<TransitionListener> it = this.a.k.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i2);
                }
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i2) {
                Iterator<TransitionListener> it = this.a.k.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i2);
                }
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i2, float f) {
                Iterator<TransitionListener> it = this.a.k.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i2, f);
                }
                if (i2 == 2 && this.a.getDismissAnimationType() == 1) {
                    this.a.setAlpha(1 - f);
                }
            }
        });
        setZoomableControllerImp(transitionZoomableControllerImp);
        setGestureHandler(new TransitionGestureHandler(transitionZoomableControllerImp));
    }

    public /* synthetic */ TransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
