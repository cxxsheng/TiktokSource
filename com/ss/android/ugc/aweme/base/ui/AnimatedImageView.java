package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import X.C1883690z0e;
import X.C679100Qdd;
import X.InterfaceC1883700z0f;
import X.InterfaceC1883710z0g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes32.dex */
public class AnimatedImageView extends RemoteImageView {
    public WeakReference<InterfaceC1883710z0g> a;
    public InterfaceC1883700z0f b;
    public CloseableReference<Bitmap> c;
    public UrlModel d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final C1883690z0e h;

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView
    public void init() {
    }

    public ControllerListener<ImageInfo> getControllerListener() {
        return this.h;
    }

    public String getUrl() {
        UrlModel urlModel = this.d;
        if (urlModel != null && urlModel.getUrlList() != null && this.d.getUrlList().size() != 0) {
            return this.d.getUrlList().get(0);
        }
        return "";
    }

    public void setAttached(boolean z) {
        this.e = z;
    }

    public void setImageLoadFinishListener(InterfaceC1883700z0f interfaceC1883700z0f) {
        this.b = interfaceC1883700z0f;
    }

    public void setUserVisibleHint(boolean z) {
        this.g = z;
    }

    public void setAnimationListener(InterfaceC1883710z0g interfaceC1883710z0g) {
        this.a = new WeakReference<>(interfaceC1883710z0g);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0z0e] */
    public AnimatedImageView(Context context) {
        super(context);
        this.h = new BaseControllerListener<ImageInfo>() { // from class: X.0z0e
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                super.onRelease(str);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                super.onIntermediateImageSet(str, obj);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2;
                ImageInfo imageInfo = (ImageInfo) obj;
                InterfaceC1883700z0f interfaceC1883700z0f = this.LIZ.b;
                if (interfaceC1883700z0f != null) {
                    interfaceC1883700z0f.onLoadFinish();
                    this.LIZ.b.LIZ(imageInfo);
                }
                String url = this.LIZ.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    C1887150z6E c1887150z6E = C679100Qdd.LIZ;
                    if (c1887150z6E.LIZJ(url) == null && (imageInfo instanceof CloseableAnimatedImage)) {
                        c1887150z6E.LIZ(url, (CloseableAnimatedImage) imageInfo);
                    }
                }
                if (animatable != null) {
                    AnimatedImageView animatedImageView = this.LIZ;
                    animatedImageView.f = true;
                    if (animatedImageView.e && animatedImageView.getController() != null && animatedImageView.e && animatedImageView.f && animatedImageView.g && (animatable2 = animatedImageView.getController().getAnimatable()) != null && !animatable2.isRunning()) {
                        animatable2.start();
                        WeakReference<InterfaceC1883710z0g> weakReference = animatedImageView.a;
                        if (weakReference != null && weakReference.get() != null) {
                            animatedImageView.a.get().LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LIZ.f = false;
            }
        };
        init();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.AnimatedImageView", "com_ss_android_ugc_aweme_base_ui_AnimatedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(UrlModel urlModel) {
        if (urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            this.d = urlModel;
            getHierarchy().setBackgroundImage(null);
            CloseableReference<Bitmap> closeableReferenceLIZJ = C679100Qdd.LIZ.LIZJ(getUrl());
            this.c = closeableReferenceLIZJ;
            if (closeableReferenceLIZJ != null && closeableReferenceLIZJ.isValid()) {
                Bitmap bitmap = this.c.get();
                if (!bitmap.isRecycled()) {
                    getHierarchy().setBackgroundImage(new ScaleTypeDrawable(new BitmapDrawable(bitmap), ScalingUtils.ScaleType.CENTER_CROP));
                } else {
                    getHierarchy().setBackgroundImage(null);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0z0e] */
    public AnimatedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new BaseControllerListener<ImageInfo>() { // from class: X.0z0e
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                super.onRelease(str);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                super.onIntermediateImageSet(str, obj);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2;
                ImageInfo imageInfo = (ImageInfo) obj;
                InterfaceC1883700z0f interfaceC1883700z0f = this.LIZ.b;
                if (interfaceC1883700z0f != null) {
                    interfaceC1883700z0f.onLoadFinish();
                    this.LIZ.b.LIZ(imageInfo);
                }
                String url = this.LIZ.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    C1887150z6E c1887150z6E = C679100Qdd.LIZ;
                    if (c1887150z6E.LIZJ(url) == null && (imageInfo instanceof CloseableAnimatedImage)) {
                        c1887150z6E.LIZ(url, (CloseableAnimatedImage) imageInfo);
                    }
                }
                if (animatable != null) {
                    AnimatedImageView animatedImageView = this.LIZ;
                    animatedImageView.f = true;
                    if (animatedImageView.e && animatedImageView.getController() != null && animatedImageView.e && animatedImageView.f && animatedImageView.g && (animatable2 = animatedImageView.getController().getAnimatable()) != null && !animatable2.isRunning()) {
                        animatable2.start();
                        WeakReference<InterfaceC1883710z0g> weakReference = animatedImageView.a;
                        if (weakReference != null && weakReference.get() != null) {
                            animatedImageView.a.get().LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LIZ.f = false;
            }
        };
        init();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0z0e] */
    public AnimatedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new BaseControllerListener<ImageInfo>() { // from class: X.0z0e
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                super.onRelease(str);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                super.onIntermediateImageSet(str, obj);
                this.LIZ.f = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2;
                ImageInfo imageInfo = (ImageInfo) obj;
                InterfaceC1883700z0f interfaceC1883700z0f = this.LIZ.b;
                if (interfaceC1883700z0f != null) {
                    interfaceC1883700z0f.onLoadFinish();
                    this.LIZ.b.LIZ(imageInfo);
                }
                String url = this.LIZ.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    C1887150z6E c1887150z6E = C679100Qdd.LIZ;
                    if (c1887150z6E.LIZJ(url) == null && (imageInfo instanceof CloseableAnimatedImage)) {
                        c1887150z6E.LIZ(url, (CloseableAnimatedImage) imageInfo);
                    }
                }
                if (animatable != null) {
                    AnimatedImageView animatedImageView = this.LIZ;
                    animatedImageView.f = true;
                    if (animatedImageView.e && animatedImageView.getController() != null && animatedImageView.e && animatedImageView.f && animatedImageView.g && (animatable2 = animatedImageView.getController().getAnimatable()) != null && !animatable2.isRunning()) {
                        animatable2.start();
                        WeakReference<InterfaceC1883710z0g> weakReference = animatedImageView.a;
                        if (weakReference != null && weakReference.get() != null) {
                            animatedImageView.a.get().LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LIZ.f = false;
            }
        };
        init();
    }
}
