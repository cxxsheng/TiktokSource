package com.bytedance.photodraweeview;

import X.C0XNL;
import X.C1HI4;
import X.C1HI8;
import X.C1HID;
import X.C2359511HHu;
import X.InterfaceC2351651Gum;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.view.ScrollingView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.photodraweeview.PhotoDraweeView;
import com.bytedance.photodraweeview.ZoomableControllerImp;
import com.bytedance.photodraweeview.gestures.DefaultGestureHandler;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchyInflater;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class PhotoDraweeView extends GenericDraweeView implements ScrollingView {
    public final RectF a;
    public final RectF b;
    public ZoomableControllerImp c;
    public GestureDetector d;
    public C1HI4 e;
    public BaseControllerListener<Object> f;
    public DefaultGestureHandler g;
    public C1HID h;
    public final C2359511HHu i;
    public final C1HI8 j;

    public final BaseControllerListener<Object> getControllerListener() {
        return this.f;
    }

    public final C1HID getScaleFactorRetriever() {
        return this.h;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public final void computeScroll() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.computeScroll();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.computeVerticalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.computeVerticalScrollRange();
    }

    public final long getAnimationDuration() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.u;
    }

    public final float getMaxScaleFactor() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.getMaxScaleFactor();
    }

    public final float getMinScaleFactor() {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        return zoomableControllerImp.getMinScaleFactor();
    }

    public final GestureDetector.SimpleOnGestureListener getTapListener() {
        C1HI4 c1hi4 = this.e;
        if (c1hi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
        }
        return c1hi4.a;
    }

    public final void updateZoomableControllerBounds() {
        getHierarchy().getActualImageBounds(this.a);
        RectF outBounds = this.b;
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        outBounds.set(0.0f, 0.0f, getWidth(), getHeight());
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.setImageBounds(this.a);
        ZoomableControllerImp zoomableControllerImp2 = this.c;
        if (zoomableControllerImp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp2.setViewBounds(this.b);
    }

    public final void setControllerListener(BaseControllerListener<Object> baseControllerListener) {
        this.f = baseControllerListener;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return super.canScrollVertically(i);
    }

    public final void setAnimationDuration(long j) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.u = j;
    }

    public final void setDoubleClickScaleEnabled(boolean z) {
        DefaultGestureHandler defaultGestureHandler = this.g;
        if (defaultGestureHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
        }
        defaultGestureHandler.c = z;
    }

    public final void setHorizontalNestedScrollEnabled(boolean z) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.s = z;
    }

    public final void setMaxScaleFactor(float f) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.setMaxScaleFactor(f);
    }

    public final void setMinScaleFactor(float f) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.setMinScaleFactor(f);
    }

    public final void setScaleEnabled(boolean z) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.setScaleEnabled(z);
    }

    public final void setScaleFactorRetriever(C1HID c1hid) {
        this.h = c1hid;
        DefaultGestureHandler defaultGestureHandler = this.g;
        if (defaultGestureHandler != null) {
            defaultGestureHandler.b = c1hid;
        }
    }

    public final void setTapListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        C1HI4 c1hi4 = this.e;
        if (c1hi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
        }
        c1hi4.a = simpleOnGestureListener;
    }

    public final void setTranslationEnabled(boolean z) {
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        zoomableControllerImp.setTranslationEnabled(z);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        canvas.concat(zoomableControllerImp.getActiveTransform());
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        DraweeController controller = getController();
        if (controller instanceof AbstractDraweeController) {
            ((AbstractDraweeController) controller).removeControllerListener(this.i);
        }
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).addControllerListener(this.i);
        }
        super.setController(draweeController);
    }

    public final void setZoomableControllerImp(final ZoomableControllerImp zoomableController) {
        Intrinsics.checkNotNullParameter(zoomableController, "zoomableController");
        this.c = zoomableController;
        zoomableController.setListener(this.j);
        setScaleFactorRetriever(new C1HID(zoomableController) { // from class: X.1HI5
            public final ZoomableControllerImp LIZ;

            {
                Intrinsics.checkNotNullParameter(zoomableController, "zc");
                this.LIZ = zoomableController;
            }

            @Override // X.C1HID
            public final float nextFactor(float f) {
                float maxScaleFactor = this.LIZ.getMaxScaleFactor();
                float minScaleFactor = this.LIZ.getMinScaleFactor();
                if (f >= (maxScaleFactor + minScaleFactor) / 2) {
                    return minScaleFactor;
                }
                return maxScaleFactor;
            }
        });
    }

    public final void setGestureHandler(DefaultGestureHandler gestureHandler) {
        Intrinsics.checkNotNullParameter(gestureHandler, "gestureHandler");
        this.g = gestureHandler;
        DefaultGestureHandler defaultGestureHandler = this.g;
        if (defaultGestureHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
        }
        this.e = new C1HI4(defaultGestureHandler);
        Context context = getContext();
        C1HI4 c1hi4 = this.e;
        if (c1hi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
        }
        GestureDetector gestureDetector = new GestureDetector(context, c1hi4);
        this.d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        gestureHandler.b = getScaleFactorRetriever();
    }

    @Override // com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        GestureDetector gestureDetector = this.d;
        if (gestureDetector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
        }
        gestureDetector.onTouchEvent(event);
        ZoomableControllerImp zoomableControllerImp = this.c;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        }
        if (zoomableControllerImp.onTouchEvent(event)) {
            z = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
            MotionEvent cancelEvent = MotionEvent.obtain(event);
            Intrinsics.checkNotNullExpressionValue(cancelEvent, "cancelEvent");
            cancelEvent.setAction(3);
            GestureDetector gestureDetector2 = this.d;
            if (gestureDetector2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
            }
            gestureDetector2.onTouchEvent(cancelEvent);
            ZoomableControllerImp zoomableControllerImp2 = this.c;
            if (zoomableControllerImp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            }
            zoomableControllerImp2.onTouchEvent(cancelEvent);
            cancelEvent.recycle();
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pho1.PhotoDraweeView", "com_bytedance_photodraweeview_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.facebook.drawee.view.GenericDraweeView
    public final void inflateHierarchy(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        GenericDraweeHierarchyInflater.updateBuilder(genericDraweeHierarchyBuilder, context, attributeSet);
        setAspectRatio(genericDraweeHierarchyBuilder.getDesiredAspectRatio());
        setHierarchy(genericDraweeHierarchyBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HHu] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1HI8] */
    public PhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.i = new BaseControllerListener<Object>() { // from class: X.1HHu
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ZoomableControllerImp zoomableControllerImp = this.LIZ.c;
                if (zoomableControllerImp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
                }
                zoomableControllerImp.setEnabled(false);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onRelease(id);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onFailure(str, th);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
                super.onIntermediateImageFailed(str, th);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageFailed(str, th);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
                super.onSubmit(str, obj);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onSubmit(str, obj);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String id, Object obj) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onIntermediateImageSet(id, obj);
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageSet(id, obj);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                PhotoDraweeView photoDraweeView = this.LIZ;
                ZoomableControllerImp zoomableControllerImp = photoDraweeView.c;
                if (zoomableControllerImp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
                }
                if (!zoomableControllerImp.isEnabled()) {
                    ZoomableControllerImp zoomableControllerImp2 = photoDraweeView.c;
                    if (zoomableControllerImp2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
                    }
                    zoomableControllerImp2.setEnabled(true);
                    photoDraweeView.updateZoomableControllerBounds();
                }
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onFinalImageSet(id, obj, animatable);
                }
            }
        };
        this.j = new InterfaceC2351651Gum() { // from class: X.1HI8
            @Override // X.InterfaceC2351651Gum
            public final void LIZ() {
                this.LIZ.invalidate();
            }
        };
        ZoomableControllerImp zoomableControllerImp = new ZoomableControllerImp(new TransformGestureDetector(), context);
        setZoomableControllerImp(zoomableControllerImp);
        setGestureHandler(new DefaultGestureHandler(zoomableControllerImp));
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateZoomableControllerBounds();
    }
}
