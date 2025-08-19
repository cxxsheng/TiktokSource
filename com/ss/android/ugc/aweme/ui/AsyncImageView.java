package com.ss.android.ugc.aweme.ui;

import X.C0XNL;
import X.C1885600z3j;
import X.C1900440zRf;
import X.InterfaceC1885610z3k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.common.internal.ImmutableList;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AsyncImageView extends SimpleDraweeView {
    public static final int k;
    public static final Bitmap.Config l;
    public final C1885600z3j a;
    public ImageInfo b;
    public final ArrayList<InterfaceC1885610z3k> c;
    public Uri d;
    public Bitmap.Config e;
    public boolean f;
    public final Matrix g;
    public DrawableFactory h;
    public ResizeOptions i;
    public Method j;

    public final Bitmap.Config getBitmapConfig() {
        return this.e;
    }

    public final ImageInfo getImageInfo() {
        return this.b;
    }

    public final Uri getMLastSetUri() {
        return this.d;
    }

    public final boolean getTapToRetryEnable() {
        return this.f;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    static {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = C1900440zRf.LIZ;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        k = 33554432 | i;
        l = Bitmap.Config.ARGB_8888;
    }

    public final void setBitmapConfig(Bitmap.Config config) {
        this.e = config;
    }

    public final void setMLastSetUri(Uri uri) {
        this.d = uri;
    }

    public final void setResizeOption(ResizeOptions resizeOptions) {
        this.i = resizeOptions;
    }

    public final void setTapToRetryEnable(boolean z) {
        this.f = z;
    }

    public final void setFailureImage(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        getHierarchy().setFailureImage(drawable);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int i) {
        EnsureManager.ensureNotReachHere(new IllegalAccessException("Please use setActualImageResource"));
    }

    public final void setPlaceHolderImage(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        getHierarchy().setPlaceholderImage(drawable);
    }

    public final void setActualScaleType(ScalingUtils.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        getHierarchy().setActualImageScaleType(scaleType);
        requestLayout();
    }

    public final void setDrawableFactory(DrawableFactory drawableFactory) {
        PipelineDraweeController pipelineDraweeController;
        this.h = drawableFactory;
        ImmutableList<DrawableFactory> immutableListOf = ImmutableList.of((Object[]) new DrawableFactory[]{drawableFactory});
        DraweeController controller = getController();
        if ((controller instanceof PipelineDraweeController) && (pipelineDraweeController = (PipelineDraweeController) controller) != null) {
            pipelineDraweeController.i = immutableListOf;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            int iSave = canvas.save();
            canvas.concat(this.g);
            super.onDraw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ui.asy2", "odra", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.asy2", "com_ss_android_ugc_aweme_ui_AsyncImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCornersRadius(float f) {
        if (getHierarchy().getRoundingParams() == null) {
            getHierarchy().setRoundingParams(new RoundingParams());
        }
        RoundingParams roundingParams = getHierarchy().getRoundingParams();
        if (roundingParams != null) {
            roundingParams.setCornersRadius(f);
        }
        invalidate();
    }

    public final void setRoundAsCircle(boolean z) {
        RoundingParams roundingParams = getHierarchy().getRoundingParams();
        if (z && roundingParams == null) {
            getHierarchy().setRoundingParams(new RoundingParams());
        }
        RoundingParams roundingParams2 = getHierarchy().getRoundingParams();
        if (roundingParams2 != null) {
            roundingParams2.setRoundAsCircle(z);
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0z3j] */
    public AsyncImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ControllerListener<ImageInfo>(this) { // from class: X.0z3j
            public final WeakReference<AsyncImageView> LIZ;

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            {
                Intrinsics.checkNotNullParameter(this, "host");
                this.LIZ = new WeakReference<>(this);
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                AsyncImageView asyncImageView = this.LIZ.get();
                if (asyncImageView == null) {
                    return;
                }
                Iterator<InterfaceC1885610z3k> it = asyncImageView.c.iterator();
                while (it.hasNext()) {
                    it.next().LJ();
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
                AsyncImageView asyncImageView = this.LIZ.get();
                if (asyncImageView == null) {
                    return;
                }
                Iterator<InterfaceC1885610z3k> it = asyncImageView.c.iterator();
                while (it.hasNext()) {
                    it.next().onSubmit(str, obj);
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                String string;
                ImageInfo imageInfo2 = imageInfo;
                AsyncImageView asyncImageView = this.LIZ.get();
                if (asyncImageView != null) {
                    int i = AsyncImageView.k;
                    Uri mLastSetUri = asyncImageView.getMLastSetUri();
                    if (mLastSetUri != null) {
                        string = mLastSetUri.toString();
                    } else {
                        string = null;
                    }
                    asyncImageView.setTag(i, string);
                    asyncImageView.b = imageInfo2;
                    Iterator<InterfaceC1885610z3k> it = asyncImageView.c.iterator();
                    while (it.hasNext()) {
                        it.next().LIZLLL(imageInfo2);
                    }
                }
            }
        };
        this.c = new ArrayList<>();
        this.e = l;
        this.g = new Matrix();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ac9, R.attr.__res_0x7f040d6b});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        setLegacyVisibilityHandlingEnabled(true);
        DraweeView.setGlobalLegacyVisibilityHandlingEnabled(true);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView
    public final void setImageURI(Uri uri, Object obj) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder;
        if (uri == null || Intrinsics.areEqual(this.d, uri)) {
            return;
        }
        this.d = uri;
        Bitmap.Config config = this.e;
        if (config == null) {
            config = l;
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setFrom(ImageDecodeOptions.defaults());
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(config);
        imageDecodeOptionsBuilderNewBuilder.setDecodeContext(obj);
        ImageDecodeOptions imageDecodeOptionsBuild = imageDecodeOptionsBuilderNewBuilder.build();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(this.d);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuild);
        imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(this.i);
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        AbstractDraweeControllerBuilder controllerBuilder = getControllerBuilder();
        controllerBuilder.setImageRequest(imageRequestBuild);
        controllerBuilder.setCallerContext(obj);
        controllerBuilder.setAutoPlayAnimations(true);
        controllerBuilder.setTapToRetryEnabled(this.f);
        Intrinsics.checkNotNull(controllerBuilder);
        DrawableFactory drawableFactory = this.h;
        if (drawableFactory != null && (controllerBuilder instanceof PipelineDraweeControllerBuilder) && (pipelineDraweeControllerBuilder = (PipelineDraweeControllerBuilder) controllerBuilder) != null) {
            pipelineDraweeControllerBuilder.setCustomDrawableFactory(drawableFactory);
        }
        if (controllerBuilder instanceof PipelineDraweeControllerBuilder) {
            controllerBuilder.setControllerListener(this.a);
        }
        setController(controllerBuilder.build());
    }
}
