package com.bytedance.lighten.loader;

import X.C0XNL;
import X.C1888460z8L;
import X.C1891750zDe;
import X.C1892340zEb;
import X.C1892360zEd;
import X.C1892380zEf;
import X.C1892410zEi;
import X.C1892540zEv;
import X.C438810H2m;
import X.C679100Qdd;
import X.InterfaceC1331420kdt;
import X.InterfaceC1892620zF3;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartHierarchy;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.config.DefaultLightenConfig;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.image.experiment.ABIgnoreCacheOnlyFirst;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public class SmartImageView extends SimpleDraweeView implements ISmartImageView, ISmartHierarchy {
    public WeakReference<InterfaceC1892620zF3> animationListenerWeakReference;
    public String mAnimPreviewFrameCacheKey;
    public boolean mAttached;
    public CloseableReference<Bitmap> mBitmapCloseableReference;
    public C1892380zEf mControllerListenerAdapter;
    public boolean mIsCheckDup;
    public C1892360zEd mRequest;
    public boolean mUserVisibleHint;

    private void setControllerInner(ImageRequest[] imageRequestArr, ImageRequest imageRequest, boolean z) {
        com_bytedance_lighten_loader_SmartImageView_com_ss_android_ugc_aweme_lancet_image_IgnoreCacheOnlyFirstLancet_setControllerInner(this, imageRequestArr, imageRequest, z);
    }

    public boolean com_bytedance_lighten_loader_SmartImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.lighten.core.ISmartImageView
    public ISmartHierarchy getSmartHierarchy() {
        return this;
    }

    public void init() {
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_lighten_loader_SmartImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public String getAnimPreviewFrameCacheKey() {
        return this.mAnimPreviewFrameCacheKey;
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void onDetach() {
        super.onDetach();
        this.mIsCheckDup = false;
    }

    public boolean isAnimatedReady() {
        C1892380zEf c1892380zEf = this.mControllerListenerAdapter;
        if (c1892380zEf != null && c1892380zEf.LJ) {
            return true;
        }
        return false;
    }

    public boolean isDrawableReady() {
        C1892380zEf c1892380zEf = this.mControllerListenerAdapter;
        if (c1892380zEf != null && c1892380zEf.LJFF) {
            return true;
        }
        return false;
    }

    public void dropCaches() {
        if (getController() == null || getController().getAnimatable() == null) {
            return;
        }
        Animatable animatable = getController().getAnimatable();
        if (animatable instanceof InterfaceC1331420kdt) {
            ((InterfaceC1331420kdt) animatable).dropCaches();
        }
    }

    public void startAnimation() {
        C1892380zEf c1892380zEf;
        Animatable animatable;
        if (getController() != null && (c1892380zEf = this.mControllerListenerAdapter) != null && this.mAttached && c1892380zEf.LJ && this.mUserVisibleHint && (animatable = getController().getAnimatable()) != null && !animatable.isRunning()) {
            animatable.start();
            WeakReference<InterfaceC1892620zF3> weakReference = this.animationListenerWeakReference;
            if (weakReference != null && weakReference.get() != null) {
                this.animationListenerWeakReference.get().LIZ();
            }
        }
    }

    public void stopAnimation() {
        Animatable animatable;
        if (getController() != null && (animatable = getController().getAnimatable()) != null && animatable.isRunning()) {
            animatable.stop();
            WeakReference<InterfaceC1892620zF3> weakReference = this.animationListenerWeakReference;
            if (weakReference != null && weakReference.get() != null) {
                this.animationListenerWeakReference.get().LIZIZ();
            }
        }
    }

    private void setBackgroundImage() {
        getHierarchy().setBackgroundImage(null);
        CloseableReference<Bitmap> closeableReferenceLIZJ = C679100Qdd.LIZ.LIZJ(this.mAnimPreviewFrameCacheKey);
        this.mBitmapCloseableReference = closeableReferenceLIZJ;
        if (closeableReferenceLIZJ != null && closeableReferenceLIZJ.isValid()) {
            Bitmap bitmap = this.mBitmapCloseableReference.get();
            if (!bitmap.isRecycled()) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
                ScaleType scaleType = this.mRequest.LJIL;
                if (scaleType != null) {
                    getHierarchy().setBackgroundImage(new ScaleTypeDrawable(bitmapDrawable, C1892410zEi.LIZ(scaleType)));
                    return;
                } else {
                    getHierarchy().setBackgroundImage(new ScaleTypeDrawable(bitmapDrawable, ScalingUtils.ScaleType.CENTER_CROP));
                    return;
                }
            }
            getHierarchy().setBackgroundImage(null);
        }
    }

    public void onImageLoaded(boolean z) {
        this.mIsCheckDup = z;
    }

    public void setAttached(boolean z) {
        this.mAttached = z;
    }

    public void setUserVisibleHint(boolean z) {
        this.mUserVisibleHint = z;
    }

    private void configBlurHash(C1892360zEd c1892360zEd) {
        if (c1892360zEd == null) {
            return;
        }
        TextUtils.isEmpty(null);
    }

    public void setAnimationListener(InterfaceC1892620zF3 interfaceC1892620zF3) {
        this.animationListenerWeakReference = new WeakReference<>(interfaceC1892620zF3);
    }

    @Override // com.bytedance.lighten.core.ISmartImageView
    public void setImageDisplayListener(ImageDisplayListener imageDisplayListener) {
        C1892380zEf c1892380zEf = this.mControllerListenerAdapter;
        if (c1892380zEf != null) {
            c1892380zEf.LIZIZ = imageDisplayListener;
        }
    }

    @Override // com.bytedance.lighten.core.ISmartHierarchy
    public void setActualImageScaleType(ScaleType scaleType) {
        if (scaleType != null) {
            getHierarchy().setActualImageScaleType(C1892410zEi.LIZ(scaleType));
        }
    }

    @Override // com.bytedance.lighten.core.ISmartHierarchy
    public void setPlaceholderImage(Drawable drawable) {
        getHierarchy().setPlaceholderImage(drawable);
    }

    public SmartImageView(Context context) {
        super(context);
        init();
    }

    @Override // com.bytedance.lighten.core.ISmartHierarchy
    public void setPlaceholderImage(int i) {
        if (i > 0) {
            getHierarchy().setPlaceholderImage(i);
        }
    }

    private CacheKey generateCacheKey(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (C1891750zDe.LIZLLL()) {
            return DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(ImageRequest.fromUri(uri), null);
        }
        return new C1888460z8L(uri.toString(), null, RotationOptions.autoRotate(), ImageDecodeOptions.defaults(), null, null, null);
    }

    private boolean checkDupRequest(C1892360zEd c1892360zEd) {
        boolean zBooleanValue;
        try {
            if (C1891750zDe.LIZ) {
                DefaultLightenConfig.LJLJI.getClass();
                Lazy lazy = DefaultLightenConfig.LJLI;
                KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
                zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
            } else {
                zBooleanValue = Lighten.LIZIZ().LJJZ;
            }
            if (!zBooleanValue || this.mRequest == null || getHierarchy() == null || !this.mIsCheckDup) {
                return false;
            }
            return compareRequest(this.mRequest, c1892360zEd);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lig21.loa.SmartImageView", "checkDupRequest", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public void display(C1892360zEd c1892360zEd) {
        ImageRequest imageRequestLJ;
        if (checkDupRequest(c1892360zEd)) {
            return;
        }
        this.mRequest = c1892360zEd;
        if (c1892360zEd.LJJIJL) {
            BaseImageUrlModel baseImageUrlModel = c1892360zEd.LJJIZ;
            if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
                this.mAnimPreviewFrameCacheKey = (String) ((ArrayList) c1892360zEd.LJJIZ.LIZ).get(0);
            } else {
                this.mAnimPreviewFrameCacheKey = c1892360zEd.LIZ.toString();
            }
            setBackgroundImage();
        }
        ImageRequest imageRequestLIZ = C1892340zEb.LIZ(c1892360zEd, c1892360zEd.LIZIZ);
        BaseImageUrlModel baseImageUrlModel2 = c1892360zEd.LJJIZ;
        if (baseImageUrlModel2 != null && !baseImageUrlModel2.LIZ()) {
            if (C1891750zDe.LIZJ().intValue() > 0 && (imageRequestLJ = C1892340zEb.LJ(c1892360zEd)) != null) {
                setController(imageRequestLJ, imageRequestLIZ);
            } else {
                setController(C1892340zEb.LIZJ(c1892360zEd), imageRequestLIZ);
            }
        } else {
            setController(C1892340zEb.LIZ(c1892360zEd, c1892360zEd.LIZ), imageRequestLIZ);
        }
        configBlurHash(c1892360zEd);
    }

    @Override // com.bytedance.lighten.core.ISmartHierarchy
    public void setCircleOptions(CircleOptions circleOptions) {
        RoundingParams roundingParams;
        RoundingParams.RoundingMethod roundingMethod;
        if (circleOptions == null) {
            return;
        }
        if (getHierarchy().getRoundingParams() != null) {
            roundingParams = getHierarchy().getRoundingParams();
        } else {
            roundingParams = new RoundingParams();
        }
        C1892540zEv c1892540zEv = circleOptions.LJFF;
        if (c1892540zEv != null) {
            roundingParams.setCornersRadii(c1892540zEv.LIZ, c1892540zEv.LIZIZ, c1892540zEv.LIZJ, c1892540zEv.LIZLLL);
        }
        roundingParams.setRoundAsCircle(circleOptions.LIZJ);
        roundingParams.setCornersRadius(circleOptions.LIZLLL);
        roundingParams.setBorderWidth(circleOptions.LIZ);
        roundingParams.setBorderColor(circleOptions.LIZIZ);
        roundingParams.setOverlayColor(0);
        roundingParams.setPadding(circleOptions.LJ);
        if (circleOptions.LJI == CircleOptions.RoundingMethod.OVERLAY_COLOR) {
            roundingMethod = RoundingParams.RoundingMethod.OVERLAY_COLOR;
        } else {
            roundingMethod = RoundingParams.RoundingMethod.BITMAP_ONLY;
        }
        roundingParams.setRoundingMethod(roundingMethod);
        getHierarchy().setRoundingParams(roundingParams);
    }

    public SmartImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    private void setController(ImageRequest[] imageRequestArr, ImageRequest imageRequest) {
        setControllerInner(imageRequestArr, imageRequest, true);
    }

    public SmartImageView(Context context, GenericDraweeHierarchy genericDraweeHierarchy) {
        super(context, genericDraweeHierarchy);
        setHierarchy(genericDraweeHierarchy);
        init();
    }

    public static boolean com_bytedance_lighten_loader_SmartImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SmartImageView smartImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(smartImageView.com_bytedance_lighten_loader_SmartImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, smartImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lig21.loa.SmartImageView", "com_bytedance_lighten_loader_SmartImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private boolean compareRequest(C1892360zEd c1892360zEd, C1892360zEd c1892360zEd2) {
        Uri uri = c1892360zEd.LIZ;
        Uri uri2 = c1892360zEd2.LIZ;
        if (uri == null) {
            if (uri2 != null) {
                return false;
            }
        } else if (uri2 == null) {
            if (uri != null) {
                return false;
            }
        } else if (uri != null && uri2 != null) {
            if (uri.getPath() != uri2.getPath()) {
                return false;
            }
            return true;
        }
        BaseImageUrlModel baseImageUrlModel = c1892360zEd.LJJIZ;
        BaseImageUrlModel baseImageUrlModel2 = c1892360zEd2.LJJIZ;
        if (baseImageUrlModel == null || baseImageUrlModel2 == null) {
            return false;
        }
        return compareUrlModel(baseImageUrlModel, baseImageUrlModel2);
    }

    private boolean compareUrlModel(BaseImageUrlModel baseImageUrlModel, BaseImageUrlModel baseImageUrlModel2) {
        if (baseImageUrlModel != null && baseImageUrlModel2 != null) {
            List<String> list = baseImageUrlModel.LIZ;
            List<String> list2 = baseImageUrlModel2.LIZ;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (list != null && list2 != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(Uri.parse(str).getPath());
                    }
                }
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList2.add(Uri.parse(str2).getPath());
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (!arrayList2.contains(it3.next())) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private void setController(ImageRequest imageRequest, ImageRequest imageRequest2) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(this.mRequest.LIZLLL);
        this.mRequest.getClass();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(false);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequest);
        final PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        if (imageRequest2 != null) {
            pipelineDraweeControllerBuilder.setLowResImageRequest(imageRequest2);
        }
        if (!TextUtils.isEmpty(this.mRequest.LJJIIJ)) {
            pipelineDraweeControllerBuilder.setCallerContext((Object) this.mRequest.LJJIIJ);
        }
        C1892380zEf c1892380zEf = this.mControllerListenerAdapter;
        if (c1892380zEf != null) {
            c1892380zEf.LIZIZ(this.mRequest);
            pipelineDraweeControllerBuilder.setControllerListener(this.mControllerListenerAdapter);
            pipelineDraweeControllerBuilder.setImageOriginListener(this.mControllerListenerAdapter);
        } else {
            C1892380zEf c1892380zEf2 = new C1892380zEf();
            this.mControllerListenerAdapter = c1892380zEf2;
            c1892380zEf2.LIZIZ(this.mRequest);
            pipelineDraweeControllerBuilder.setControllerListener(this.mControllerListenerAdapter);
            pipelineDraweeControllerBuilder.setImageOriginListener(this.mControllerListenerAdapter);
        }
        C438810H2m.LIZ.execute(new Runnable() { // from class: X.05b3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.setController(pipelineDraweeControllerBuilder.build());
            }
        });
    }

    public SmartImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public void com_bytedance_lighten_loader_SmartImageView__setControllerInner$___twin___(ImageRequest[] imageRequestArr, ImageRequest imageRequest, boolean z) {
        if (imageRequestArr.length == 0) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(this.mRequest.LIZLLL);
        this.mRequest.getClass();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(false);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) this.mRequest.LJJIIJ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr, z);
        final PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        if (imageRequest != null) {
            pipelineDraweeControllerBuilder.setLowResImageRequest(imageRequest);
        }
        if (!TextUtils.isEmpty(this.mRequest.LJJIIJ)) {
            pipelineDraweeControllerBuilder.setCallerContext((Object) this.mRequest.LJJIIJ);
        }
        C1892380zEf c1892380zEf = this.mControllerListenerAdapter;
        if (c1892380zEf != null) {
            c1892380zEf.LIZIZ(this.mRequest);
            pipelineDraweeControllerBuilder.setControllerListener(this.mControllerListenerAdapter);
            pipelineDraweeControllerBuilder.setImageOriginListener(this.mControllerListenerAdapter);
        } else {
            C1892380zEf c1892380zEf2 = new C1892380zEf();
            this.mControllerListenerAdapter = c1892380zEf2;
            c1892380zEf2.LIZIZ(this.mRequest);
            pipelineDraweeControllerBuilder.setControllerListener(this.mControllerListenerAdapter);
            pipelineDraweeControllerBuilder.setImageOriginListener(this.mControllerListenerAdapter);
        }
        C438810H2m.LIZ.execute(new Runnable() { // from class: X.0BZo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.setController(pipelineDraweeControllerBuilder.build());
            }
        });
    }

    public static void com_bytedance_lighten_loader_SmartImageView_com_ss_android_ugc_aweme_lancet_image_IgnoreCacheOnlyFirstLancet_setControllerInner(SmartImageView smartImageView, ImageRequest[] imageRequestArr, ImageRequest imageRequest, boolean z) {
        if (ABIgnoreCacheOnlyFirst.LIZ().LIZ() == 1) {
            z = false;
        }
        smartImageView.com_bytedance_lighten_loader_SmartImageView__setControllerInner$___twin___(imageRequestArr, imageRequest, z);
    }
}
