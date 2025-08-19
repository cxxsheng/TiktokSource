package com.bytedance.android.ui.ec.widget.photodraweeview;

import X.C0XNL;
import X.C1HI6;
import X.C1HI7;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ScrollingView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.DefaultGestureHandler;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListenerWrapper;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchyInflater;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class PhotoDraweeView extends GenericDraweeView implements ScrollingView {
    public long animationDuration;
    public final Set<Function2<View, RectF, Unit>> boundsChangeListeners;
    public C1HI6 callback;
    public BaseControllerListener<Object> controllerListener;
    public final ControllerListener<Object> controllerListenerInternal;
    public DefaultGestureHandler defaultGestureHandler;
    public GestureDetector gestureDetector;
    public boolean hasSetImage;
    public final RectF imageBounds;
    public boolean isDoubleClickScaleEnabled;
    public boolean isScaleEnabled;
    public boolean isTranslationEnabled;
    public final RectF lastImageBounds;
    public float maxScaleFactor;
    public float minScaleFactor;
    public ScaleFactorRetriever scaleFactorRetriever;
    public GestureDetector.SimpleOnGestureListener tapListener;
    public GestureListenerWrapper tapListenerWrapper;
    public final RectF viewBounds;
    public ZoomableControllerImp zoomableController;
    public final ZoomableController.Listener zoomableListener;

    @Override // com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ui_ec_widget_photodraweeview_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final C1HI6 getCallback() {
        return this.callback;
    }

    public final BaseControllerListener<Object> getControllerListener() {
        return this.controllerListener;
    }

    public final ScaleFactorRetriever getScaleFactorRetriever() {
        return this.scaleFactorRetriever;
    }

    public final boolean isScaleEnabled() {
        return this.isScaleEnabled;
    }

    public final boolean isTranslationEnabled() {
        return this.isTranslationEnabled;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.computeScroll();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.computeVerticalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.computeVerticalScrollRange();
    }

    public final long getAnimationDuration() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.getAnimationDuration();
    }

    public final RectF getAvailableImageBounds() {
        if (this.hasSetImage) {
            return this.imageBounds;
        }
        return null;
    }

    public final float getMaxScaleFactor() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.getMaxScaleFactor();
    }

    public final float getMinScaleFactor() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        return zoomableControllerImp.getMinScaleFactor();
    }

    public final GestureDetector.SimpleOnGestureListener getTapListener() {
        GestureListenerWrapper gestureListenerWrapper = this.tapListenerWrapper;
        if (gestureListenerWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
            gestureListenerWrapper = null;
        }
        return gestureListenerWrapper.getListener();
    }

    public final boolean isDoubleClickScaleEnabled() {
        DefaultGestureHandler defaultGestureHandler = this.defaultGestureHandler;
        if (defaultGestureHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
            defaultGestureHandler = null;
        }
        return defaultGestureHandler.isDoubleClickScaleEnabled();
    }

    public final void onRelease() {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setEnabled(false);
    }

    private final void setupZoomController() {
        ZoomableControllerImp zoomableControllerImp = new ZoomableControllerImp(new TransformGestureDetector(), getContext());
        setZoomableControllerImp(zoomableControllerImp);
        setGestureHandler(new DefaultGestureHandler(zoomableControllerImp));
    }

    public final void onFinalImageSet() {
        this.hasSetImage = true;
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        ZoomableControllerImp zoomableControllerImp2 = null;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        if (!zoomableControllerImp.isEnabled()) {
            ZoomableControllerImp zoomableControllerImp3 = this.zoomableController;
            if (zoomableControllerImp3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            } else {
                zoomableControllerImp2 = zoomableControllerImp3;
            }
            zoomableControllerImp2.setEnabled(true);
            updateZoomableControllerBounds();
        }
    }

    public final void updateZoomableControllerBounds() {
        Matrix matrixLIZ;
        getImageBounds(this.imageBounds);
        getLimitBounds(this.viewBounds);
        C1HI7 c1hi7 = C1HI6.LIZ;
        c1hi7.getClass();
        RectF rectF = C1HI7.LIZIZ;
        rectF.set(this.imageBounds);
        C1HI6 c1hi6 = this.callback;
        if (c1hi6 != null) {
            c1hi7.getClass();
            c1hi6.LIZIZ(this, rectF);
        }
        C1HI6 c1hi62 = this.callback;
        if (c1hi62 != null && (matrixLIZ = c1hi62.LIZ()) != null) {
            matrixLIZ.mapRect(this.imageBounds);
        }
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        ZoomableControllerImp zoomableControllerImp2 = null;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setImageBounds(this.imageBounds);
        ZoomableControllerImp zoomableControllerImp3 = this.zoomableController;
        if (zoomableControllerImp3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        } else {
            zoomableControllerImp2 = zoomableControllerImp3;
        }
        zoomableControllerImp2.setViewBounds(this.viewBounds);
        if (!Intrinsics.areEqual(this.lastImageBounds, this.imageBounds)) {
            this.lastImageBounds.set(this.imageBounds);
            if (this.hasSetImage) {
                Iterator<T> it = this.boundsChangeListeners.iterator();
                while (it.hasNext()) {
                    ((Function2) it.next()).invoke(this, this.imageBounds);
                }
            }
        }
    }

    public final void setCallback(C1HI6 c1hi6) {
        this.callback = c1hi6;
    }

    public final void setControllerListener(BaseControllerListener<Object> baseControllerListener) {
        this.controllerListener = baseControllerListener;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return super.canScrollVertically(i);
    }

    private final void addControllerListener(DraweeController draweeController) {
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).addControllerListener(this.controllerListenerInternal);
        }
    }

    private final void removeControllerListener(DraweeController draweeController) {
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).removeControllerListener(this.controllerListenerInternal);
        }
    }

    public final void addBoundsChangeListener(Function2<? super View, ? super RectF, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.boundsChangeListeners.add(listener);
    }

    public final void getImageBounds(RectF rectF) {
        getHierarchy().getActualImageBounds(rectF);
    }

    public final void removeBoundsChangeListener(Function2<? super View, ? super RectF, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.boundsChangeListeners.remove(listener);
    }

    public final void setAnimationDuration(long j) {
        this.animationDuration = j;
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setAnimationDuration(j);
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        removeControllerListener(getController());
        addControllerListener(draweeController);
        super.setController(draweeController);
    }

    public final void setDoubleClickScaleEnabled(boolean z) {
        DefaultGestureHandler defaultGestureHandler = this.defaultGestureHandler;
        if (defaultGestureHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
            defaultGestureHandler = null;
        }
        defaultGestureHandler.setDoubleClickScaleEnabled(z);
        this.isDoubleClickScaleEnabled = z;
    }

    public final void setHorizontalNestedScrollEnabled(boolean z) {
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setHorizontalNestedScrollEnabled(z);
    }

    public final void setMaxScaleFactor(float f) {
        this.maxScaleFactor = f;
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setMaxScaleFactor(f);
    }

    public final void setMinScaleFactor(float f) {
        this.minScaleFactor = f;
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setMinScaleFactor(f);
    }

    public final void setScaleEnabled(boolean z) {
        this.isScaleEnabled = z;
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setScaleEnabled(z);
    }

    public final void setScaleFactorRetriever(ScaleFactorRetriever scaleFactorRetriever) {
        this.scaleFactorRetriever = scaleFactorRetriever;
        DefaultGestureHandler defaultGestureHandler = this.defaultGestureHandler;
        if (defaultGestureHandler != null) {
            defaultGestureHandler.setScaleFactorRetriever(scaleFactorRetriever);
        }
    }

    public final void setTapListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        GestureListenerWrapper gestureListenerWrapper = this.tapListenerWrapper;
        if (gestureListenerWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
            gestureListenerWrapper = null;
        }
        gestureListenerWrapper.setListener(simpleOnGestureListener);
        this.tapListener = simpleOnGestureListener;
    }

    public final void setTranslationEnabled(boolean z) {
        this.isTranslationEnabled = z;
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        zoomableControllerImp.setTranslationEnabled(z);
    }

    public PhotoDraweeView(Context context) {
        this(context, null, 0, true);
    }

    public final void getLimitBounds(RectF outBounds) {
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        outBounds.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public final void setZoomableControllerImp(ZoomableControllerImp zoomableController) {
        Intrinsics.checkNotNullParameter(zoomableController, "zoomableController");
        this.zoomableController = zoomableController;
        zoomableController.setListener(this.zoomableListener);
        setScaleFactorRetriever(new DefaultScaleFactorRetrieverImp(zoomableController));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Matrix matrixLIZ;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        ZoomableControllerImp zoomableControllerImp = this.zoomableController;
        if (zoomableControllerImp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp = null;
        }
        canvas.concat(zoomableControllerImp.getActiveTransform());
        C1HI6 c1hi6 = this.callback;
        if (c1hi6 != null && (matrixLIZ = c1hi6.LIZ()) != null) {
            canvas.concat(matrixLIZ);
        }
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final void setGestureHandler(DefaultGestureHandler gestureHandler) {
        Intrinsics.checkNotNullParameter(gestureHandler, "gestureHandler");
        this.defaultGestureHandler = gestureHandler;
        DefaultGestureHandler defaultGestureHandler = this.defaultGestureHandler;
        GestureListenerWrapper gestureListenerWrapper = null;
        if (defaultGestureHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultGestureHandler");
            defaultGestureHandler = null;
        }
        this.tapListenerWrapper = new GestureListenerWrapper(defaultGestureHandler);
        Context context = getContext();
        GestureListenerWrapper gestureListenerWrapper2 = this.tapListenerWrapper;
        if (gestureListenerWrapper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapListenerWrapper");
        } else {
            gestureListenerWrapper = gestureListenerWrapper2;
        }
        GestureDetector gestureDetector = new GestureDetector(context, gestureListenerWrapper);
        this.gestureDetector = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        gestureHandler.setScaleFactorRetriever(getScaleFactorRetriever());
    }

    public boolean com_bytedance_android_ui_ec_widget_photodraweeview_PhotoDraweeView__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        GestureDetector gestureDetector = this.gestureDetector;
        ZoomableControllerImp zoomableControllerImp = null;
        if (gestureDetector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
            gestureDetector = null;
        }
        gestureDetector.onTouchEvent(event);
        ZoomableControllerImp zoomableControllerImp2 = this.zoomableController;
        if (zoomableControllerImp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
            zoomableControllerImp2 = null;
        }
        if (zoomableControllerImp2.onTouchEvent(event)) {
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        MotionEvent motionEventObtain = MotionEvent.obtain(event);
        motionEventObtain.setAction(3);
        GestureDetector gestureDetector2 = this.gestureDetector;
        if (gestureDetector2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
            gestureDetector2 = null;
        }
        gestureDetector2.onTouchEvent(motionEventObtain);
        ZoomableControllerImp zoomableControllerImp3 = this.zoomableController;
        if (zoomableControllerImp3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomableController");
        } else {
            zoomableControllerImp = zoomableControllerImp3;
        }
        zoomableControllerImp.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return false;
    }

    public PhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, true);
    }

    public static boolean com_bytedance_android_ui_ec_widget_photodraweeview_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PhotoDraweeView photoDraweeView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(photoDraweeView.com_bytedance_android_ui_ec_widget_photodraweeview_PhotoDraweeView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, photoDraweeView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.pho1.PhotoDraweeView", "com_bytedance_android_ui_ec_widget_photodraweeview_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.facebook.drawee.view.GenericDraweeView
    public void inflateHierarchy(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        GenericDraweeHierarchyInflater.updateBuilder(genericDraweeHierarchyBuilder, context, attributeSet);
        setAspectRatio(genericDraweeHierarchyBuilder.getDesiredAspectRatio());
        setHierarchy(genericDraweeHierarchyBuilder.build());
    }

    public PhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, true);
    }

    public PhotoDraweeView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i);
        this.imageBounds = new RectF();
        this.viewBounds = new RectF();
        this.isDoubleClickScaleEnabled = true;
        this.maxScaleFactor = 1.0f;
        this.minScaleFactor = 1.0f;
        this.controllerListenerInternal = new BaseControllerListener<Object>() { // from class: X.0zGB
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.LIZ.onRelease();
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
                this.LIZ.onFinalImageSet();
                BaseControllerListener<Object> controllerListener = this.LIZ.getControllerListener();
                if (controllerListener != null) {
                    controllerListener.onFinalImageSet(id, obj, animatable);
                }
            }
        };
        this.zoomableListener = new ZoomableController.Listener() { // from class: X.15aE
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController.Listener
            public final void onTransformChanged(Matrix matrix) {
                this.LIZ.invalidate();
            }
        };
        if (z) {
            setupZoomController();
        }
        this.isScaleEnabled = true;
        this.isTranslationEnabled = true;
        this.lastImageBounds = new RectF();
        this.boundsChangeListeners = new LinkedHashSet();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateZoomableControllerBounds();
    }
}
