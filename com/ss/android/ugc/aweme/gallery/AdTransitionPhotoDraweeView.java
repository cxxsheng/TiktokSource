package com.ss.android.ugc.aweme.gallery;

import X.C0XNL;
import X.C1HIC;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.photodraweeview.PhotoDraweeView;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.photodraweeview.gestures.TransitionGestureHandler;
import com.bytedance.photodraweeview.transition.ITransitionParams;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionView;
import com.bytedance.photodraweeview.transition.TransitionZoomableControllerImp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AdTransitionPhotoDraweeView extends PhotoDraweeView implements TransitionView, ITransitionParams {
    public final TransitionZoomableControllerImp k;
    public final LinkedHashSet<TransitionListener> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10315m;

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getDismissAnimationType() {
        return this.k.getDismissAnimationType();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public Rect getEnterTransitionStartRect() {
        return this.k.getEnterTransitionStartRect();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public float getMaxDragTransitionFactor() {
        return this.k.getMaxDragTransitionFactor();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getPos() {
        return this.k.getPos();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public IRestoreTransitionProvider getRestoreTransitionProvider() {
        return this.k.getRestoreTransitionProvider();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public long getTransitionAnimationDuration() {
        return this.k.getTransitionAnimationDuration();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public final boolean isDragTransitionEnabled() {
        return this.k.isDragTransitionEnabled();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public final boolean isSingleTagDismissEnabled() {
        return this.k.isSingleTagDismissEnabled();
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDismissAnimationType(int i) {
        this.k.setDismissAnimationType(i);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDragTransitionEnabled(boolean z) {
        this.k.setDragTransitionEnabled(z);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setEnterTransitionStartRect(Rect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.k.setEnterTransitionStartRect(value);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.k.setMaxDragTransitionFactor(f);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setPos(int i) {
        this.k.setPos(i);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setRestoreTransitionProvider(IRestoreTransitionProvider iRestoreTransitionProvider) {
        this.k.setRestoreTransitionProvider(iRestoreTransitionProvider);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setSingleTagDismissEnabled(boolean z) {
        this.k.setSingleTagDismissEnabled(z);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.k.setTransitionAnimationDuration(j);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LJI() {
        if (this.f10315m) {
            return;
        }
        RectF viewBounds = this.k.getViewBounds();
        Intrinsics.checkNotNullExpressionValue(viewBounds, "getViewBounds(...)");
        RectF imageBounds = this.k.getImageBounds();
        Intrinsics.checkNotNullExpressionValue(imageBounds, "getImageBounds(...)");
        if ((imageBounds.height() * 1.0f) / imageBounds.width() > (viewBounds.height() * 1.0f) / viewBounds.width()) {
            float maxScaleFactor = this.k.getMaxScaleFactor();
            if (maxScaleFactor != 0.0f && Float.POSITIVE_INFINITY != maxScaleFactor && maxScaleFactor != 1.0f) {
                this.k.zoomToPoint(maxScaleFactor, new PointF(0.0f, UIUtils.getScreenWidth(getContext()) / 2), null, null);
                this.f10315m = true;
            }
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public final void addTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l.add(listener);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public final void removeTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l.remove(listener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gal.AdTransitionPhotoDraweeView", "com_ss_android_ugc_aweme_gallery_AdTransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTransitionPhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public AdTransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        TransitionZoomableControllerImp transitionZoomableControllerImp = new TransitionZoomableControllerImp(new TransformGestureDetector(), context);
        super(context, attributeSet, i);
        this.k = transitionZoomableControllerImp;
        this.l = new LinkedHashSet<>();
        transitionZoomableControllerImp.addTransitionListener(new TransitionListener() { // from class: X.16I8
            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i2) {
                Iterator<TransitionListener> it = this.a.l.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i2);
                }
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i2) {
                Iterator<TransitionListener> it = this.a.l.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i2);
                }
            }

            @Override // com.bytedance.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i2, float f) {
                Iterator<TransitionListener> it = this.a.l.iterator();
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
        transitionZoomableControllerImp.setImageBoundsListener(new C1HIC() { // from class: X.1HI9
            @Override // X.C1HIC
            public final void LIZ() {
                this.LIZ.LJI();
            }
        });
    }

    @Override // com.bytedance.photodraweeview.PhotoDraweeView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LJI();
    }
}
