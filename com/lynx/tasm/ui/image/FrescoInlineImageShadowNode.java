package com.lynx.tasm.ui.image;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.behavior.ui.text.AbsInlineImageSpan;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.ui.image.fresco.LoopCountModifyingBackend;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes32.dex */
public class FrescoInlineImageShadowNode extends AbsInlineImageShadowNode {
    public static String TAG = "FrescoInlineImageShadowNode";
    public boolean mEnableVSyncAligned;
    public boolean mHasPendingSource;
    public int mLoopCount;
    public CloseableReference<?> mRef;
    public boolean mSkipRedirection;
    public String mSource;
    public Uri mUri;
    public final AbstractDraweeControllerBuilder mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
    public ScalingUtils.ScaleType mScaleType = ImageResizeMode.defaultValue();
    public final BaseControllerListener mControllerListener = new BaseControllerListener() { // from class: com.lynx.tasm.ui.image.FrescoInlineImageShadowNode.1
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFailure(String str, Throwable th) {
            String message;
            super.onFailure(str, th);
            if (th == null) {
                message = "unknown";
            } else {
                message = th.getMessage();
            }
            FrescoInlineImageShadowNode.this.notifyErrorIfNeeded(message);
            LynxError lynxError = new LynxError(ImageErrorCodeUtils.checkImageExceptionCategory(ImageErrorCodeUtils.checkImageException(th)), "Failed to load image", "", "error");
            lynxError.setRootCause(message);
            FrescoInlineImageShadowNode.this.getContext().reportResourceError(FrescoInlineImageShadowNode.this.mSource, "image", lynxError);
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFinalImageSet(String str, Object obj, Animatable animatable) {
            super.onFinalImageSet(str, obj, animatable);
            if (obj instanceof CloseableStaticBitmap) {
                CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference = ((CloseableStaticBitmap) obj).cloneUnderlyingBitmapReference();
                if (closeableReferenceCloneUnderlyingBitmapReference == null) {
                    FrescoInlineImageShadowNode.this.notifyErrorIfNeeded("reference null");
                    FrescoInlineImageShadowNode.this.getContext().reportResourceError(FrescoInlineImageShadowNode.this.mSource, "image", new LynxError(30102, "Failed to load image，the reason is get null bitmap reference from response", "", "error"));
                    return;
                }
                Bitmap bitmap = closeableReferenceCloneUnderlyingBitmapReference.get();
                if (bitmap == null) {
                    FrescoInlineImageShadowNode.this.notifyErrorIfNeeded("bitmap null");
                    FrescoInlineImageShadowNode.this.getContext().reportResourceError(FrescoInlineImageShadowNode.this.mSource, "image", new LynxError(30102, "Failed to load image，the reason is get null bitmap from response", "", "error"));
                    return;
                }
                FrescoInlineImageShadowNode frescoInlineImageShadowNode = FrescoInlineImageShadowNode.this;
                if (frescoInlineImageShadowNode.mEnableVSyncAligned) {
                    frescoInlineImageShadowNode.closeRef();
                    FrescoInlineImageShadowNode.this.mRef = closeableReferenceCloneUnderlyingBitmapReference;
                    String str2 = FrescoInlineImageShadowNode.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clone reference mRef = ");
                    sb.append(FrescoInlineImageShadowNode.this.mRef.hashCode());
                    LLog.i(str2, StringBuilderCache.release(sb));
                }
                FrescoInlineImageShadowNode.this.notifyLoadSuccessIfNeeded(bitmap.getWidth(), bitmap.getHeight());
                return;
            }
            if (animatable instanceof AnimatedDrawable2) {
                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                int intrinsicWidth = animatedDrawable2.getIntrinsicWidth();
                int intrinsicHeight = animatedDrawable2.getIntrinsicHeight();
                animatedDrawable2.setAnimationBackend(new LoopCountModifyingBackend(animatedDrawable2.getAnimationBackend(), FrescoInlineImageShadowNode.this.mLoopCount));
                FrescoInlineImageShadowNode.this.notifyLoadSuccessIfNeeded(intrinsicWidth, intrinsicHeight);
                ByteDanceFrescoUtils.fixSlowBug(animatedDrawable2);
            }
        }
    };

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void onDestroy() {
        super.onDestroy();
        if (this.mEnableVSyncAligned) {
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.ui.image.FrescoInlineImageShadowNode.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FrescoInlineImageShadowNode.this.closeRef();
                }
            });
        }
    }

    public void closeRef() {
        if (this.mRef != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close reference mRef = ");
            sb.append(this.mRef.hashCode());
            LLog.i(str, StringBuilderCache.release(sb));
            this.mRef.close();
            this.mRef = null;
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public AbsInlineImageSpan generateInlineImageSpan() {
        return new FrescoInlineImageSpan(getContext().getResources(), (int) Math.ceil(getStyle().getWidth()), (int) Math.ceil(getStyle().getHeight()), getStyle().getMargins(), this.mUri, this.mScaleType, this.mDraweeControllerBuilder, getContext().getFrescoCallerContext(), this.mControllerListener);
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void onAfterUpdateTransaction() {
        if (this.mHasPendingSource) {
            Uri uri = null;
            if (this.mSource != null) {
                if (!this.mSkipRedirection) {
                    this.mSource = ImageUrlRedirectUtils.redirectUrl(getContext(), this.mSource);
                }
                Uri uri2 = Uri.parse(this.mSource);
                if (uri2.getScheme() == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Image src should not be relative url : ");
                    sb.append(this.mSource);
                    LLog.e("Lynx", StringBuilderCache.release(sb));
                } else {
                    uri = uri2;
                }
            }
            this.mUri = uri;
            this.mHasPendingSource = false;
        }
        markDirty();
    }

    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.mSkipRedirection = z;
    }

    @LynxProp(name = "loop-count")
    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.mLoopCount = i;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public void setMode(String str) {
        this.mScaleType = ImageResizeMode.toScaleType(str);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode, com.lynx.tasm.behavior.shadow.ShadowNode
    public void setContext(LynxContext lynxContext) {
        super.setContext(lynxContext);
        this.mEnableVSyncAligned = lynxContext.getEnableVSyncAligned();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public void setSource(String str) {
        this.mSource = str;
        this.mHasPendingSource = true;
        markDirty();
    }
}
