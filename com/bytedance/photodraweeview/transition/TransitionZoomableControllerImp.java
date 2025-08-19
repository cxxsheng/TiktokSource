package com.bytedance.photodraweeview.transition;

import X.C16I0;
import X.C337060D3d;
import Y.AUListenerS232S0100000_50;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.photodraweeview.ZoomableControllerImp;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionZoomableControllerImp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class TransitionZoomableControllerImp extends ZoomableControllerImp implements TransitionView {
    public int A;
    public final Matrix B;
    public boolean C;
    public final Matrix D;
    public final C16I0 E;
    public final AUListenerS232S0100000_50 F;
    public long G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Rect f8103J;
    public IRestoreTransitionProvider K;
    public int L;
    public int M;
    public final LinkedHashSet<TransitionListener> z;

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getDismissAnimationType() {
        return this.M;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public Rect getEnterTransitionStartRect() {
        return this.f8103J;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public int getPos() {
        return this.L;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public IRestoreTransitionProvider getRestoreTransitionProvider() {
        return this.K;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public long getTransitionAnimationDuration() {
        return this.G;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public boolean isDragTransitionEnabled() {
        return this.H;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public boolean isSingleTagDismissEnabled() {
        return this.I;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public float getMaxDragTransitionFactor() {
        return this.E.LIZIZ;
    }

    public final void dismissAnimated() {
        this.D.set(getActiveTransform());
        LJIIIIZZ(true);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDismissAnimationType(int i) {
        this.M = i;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setDragTransitionEnabled(boolean z) {
        this.H = z;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setPos(int i) {
        this.L = i;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setRestoreTransitionProvider(IRestoreTransitionProvider iRestoreTransitionProvider) {
        this.K = iRestoreTransitionProvider;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setSingleTagDismissEnabled(boolean z) {
        this.I = z;
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setTransitionAnimationDuration(long j) {
        this.G = j;
    }

    @Override // com.bytedance.photodraweeview.ZoomableControllerImp, com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.gestures.GestureListener
    public final /* bridge */ /* synthetic */ void onGestureBegin(TransformGestureDetector transformGestureDetector) {
        onGestureBegin(transformGestureDetector);
    }

    @Override // com.bytedance.photodraweeview.ZoomableControllerImp, com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.gestures.GestureListener
    public final /* bridge */ /* synthetic */ void onGestureEnd(TransformGestureDetector transformGestureDetector) {
        onGestureEnd(transformGestureDetector);
    }

    @Override // com.bytedance.photodraweeview.ZoomableControllerImp, com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.gestures.GestureListener
    public final /* bridge */ /* synthetic */ void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        onGestureUpdate(transformGestureDetector);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setMaxDragTransitionFactor(float f) {
        this.E.LIZIZ = f;
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public void addTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z.add(listener);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionView
    public final void removeTransitionListener(TransitionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z.remove(listener);
    }

    @Override // com.bytedance.photodraweeview.transition.ITransitionParams
    public void setEnterTransitionStartRect(Rect value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f8103J.set(value);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.photodraweeview.ZoomableControllerImp, com.bytedance.photodraweeview.ABSZoomableController
    public final void onGestureBegin(TransformGestureDetector detector) {
        boolean z;
        Intrinsics.checkNotNullParameter(detector, "detector");
        super.onGestureBegin(detector);
        if (this.y) {
            return;
        }
        this.A = -1;
        if (getViewBounds().top - getTransformedImageBounds().top > 0.001f) {
            z = true;
        } else {
            z = false;
        }
        this.C = !z;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.photodraweeview.ZoomableControllerImp, com.bytedance.photodraweeview.ABSZoomableController
    public final void onGestureEnd(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (!this.y && this.A == 3) {
            Iterator<TransitionListener> it = this.z.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.A);
            }
            C16I0 c16i0 = this.E;
            if (c16i0.LIZJ.f / c16i0.LIZ > c16i0.LIZIZ) {
                LJIIIIZZ(false);
                return;
            }
            this.A = 1;
            this.y = true;
            this.B.set(this.D);
            Iterator<TransitionListener> it2 = this.z.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionBegin(this.A);
            }
            LJI(this.B, getTransitionAnimationDuration(), new Runnable() { // from class: X.1FNY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransitionZoomableControllerImp transitionZoomableControllerImp = this.a;
                    transitionZoomableControllerImp.y = false;
                    Iterator<TransitionListener> it3 = transitionZoomableControllerImp.z.iterator();
                    while (it3.hasNext()) {
                        it3.next().onTransitionEnd(this.a.A);
                    }
                }
            }, this.F);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        View restoreView;
        Rect rectLIZ;
        this.A = 2;
        this.y = true;
        this.B.set(getActiveTransform());
        IRestoreTransitionProvider restoreTransitionProvider = getRestoreTransitionProvider();
        if (restoreTransitionProvider != null && (restoreView = restoreTransitionProvider.getRestoreView(getPos())) != null && (rectLIZ = C337060D3d.LIZ(restoreView)) != null && !rectLIZ.isEmpty()) {
            Intrinsics.checkNotNull(rectLIZ);
            float fWidth = rectLIZ.width() / getTransformedImageBounds().width();
            this.B.postScale(fWidth, fWidth, getTransformedImageBounds().centerX(), getTransformedImageBounds().centerY());
            this.B.postTranslate(rectLIZ.centerX() - getTransformedImageBounds().centerX(), rectLIZ.centerY() - getTransformedImageBounds().centerY());
        } else if (z) {
            this.B.postTranslate(getImageBounds().centerX() - getTransformedImageBounds().centerX(), getImageBounds().centerY() - getTransformedImageBounds().centerY());
            if (getDismissAnimationType() == 0) {
                this.B.postScale(0.1f, 0.1f, getImageBounds().centerX(), getImageBounds().centerY());
            }
        } else if (getDismissAnimationType() == 0) {
            this.B.postScale(0.1f, 0.1f, getTransformedImageBounds().centerX(), getTransformedImageBounds().centerY());
        }
        Iterator<TransitionListener> it = this.z.iterator();
        while (it.hasNext()) {
            it.next().onTransitionBegin(this.A);
        }
        LJI(this.B, getTransitionAnimationDuration(), new Runnable() { // from class: X.1FNX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<TransitionListener> it2 = this.a.z.iterator();
                while (it2.hasNext()) {
                    it2.next().onTransitionEnd(this.a.A);
                }
            }
        }, this.F);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.photodraweeview.ZoomableControllerImp, com.bytedance.photodraweeview.ABSZoomableController
    public final void onGestureUpdate(TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (!this.y && !LIZJ()) {
            if (isDragTransitionEnabled() && detector.getGestureIntent() == 4 && this.C && this.A == -1) {
                this.A = 3;
                this.D.set(getActiveTransform());
                Iterator<TransitionListener> it = this.z.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(this.A);
                }
            }
            if (this.A == 3) {
                Matrix activeTransform = getActiveTransform();
                Intrinsics.checkNotNullExpressionValue(activeTransform, "activeTransform");
                RectF imageBounds = getImageBounds();
                activeTransform.set(this.D);
                float f = getDetector().f;
                float fLIZ = this.E.LIZ();
                activeTransform.postScale(fLIZ, fLIZ, imageBounds.centerX(), imageBounds.centerY());
                Iterator<TransitionListener> it2 = this.z.iterator();
                while (it2.hasNext()) {
                    it2.next().onTransitionChanged(this.A, this.E.LIZJ.f / r2.LIZ);
                }
                if (isTranslationEnabled()) {
                    activeTransform.postTranslate(getDetector().e, f);
                }
                onTransformChanged();
                return;
            }
            super.onGestureUpdate(detector);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionZoomableControllerImp(TransformGestureDetector transformGestureDetector, Context context) {
        super(transformGestureDetector, context);
        Intrinsics.checkNotNullParameter(transformGestureDetector, "transformGestureDetector");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = new LinkedHashSet<>();
        this.A = -1;
        this.B = new Matrix();
        this.C = true;
        this.D = new Matrix();
        this.E = new C16I0(transformGestureDetector, context);
        this.F = new AUListenerS232S0100000_50(this, 6);
        this.G = 300L;
        this.H = true;
        this.I = true;
        this.f8103J = new Rect();
        this.L = -1;
    }
}
