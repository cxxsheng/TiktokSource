package com.lynx.tasm.ui.image;

import android.graphics.ColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.request.ImageRequest;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes32.dex */
public class TemporaryDraweeHolder extends DraweeHolder<GenericDraweeHierarchy> {
    public static Drawable sEmptyDrawable = new ColorDrawable();
    public CloseableReference<CloseableImage> mCurImage;
    public Drawable mDrawable;
    public ForwardingDrawable mForwardingDrawable;
    public Handler mUIHandler;

    @Override // com.facebook.drawee.view.DraweeHolder
    public void onAttach() {
    }

    @Override // com.facebook.drawee.view.DraweeHolder
    public Drawable getTopLevelDrawable() {
        return this.mForwardingDrawable;
    }

    @Override // com.facebook.drawee.view.DraweeHolder
    public void onDetach() {
        this.mForwardingDrawable.setDrawable(sEmptyDrawable);
        this.mUIHandler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.TemporaryDraweeHolder.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CloseableReference.closeSafely(TemporaryDraweeHolder.this.mCurImage);
            }
        });
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.mDrawable;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    public TemporaryDraweeHolder(CloseableReference<CloseableImage> closeableReference) {
        super(null);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TemporaryDraweeHolder_<init>_mUIHandler");
        this.mUIHandler = transmitHandler;
        this.mCurImage = closeableReference;
        this.mDrawable = new BitmapDrawable(LynxEnv.inst().getAppContext().getResources(), ((CloseableBitmap) closeableReference.get()).getUnderlyingBitmap());
        this.mForwardingDrawable = new ForwardingDrawable(this.mDrawable);
    }

    public static CloseableReference<CloseableImage> tryTemporaryDraweeHolder(ImageRequest imageRequest) {
        if (imageRequest == null) {
            return null;
        }
        CloseableReference<CloseableImage> closeableReference = Fresco.getImagePipeline().getBitmapMemoryCache().get(Fresco.getImagePipeline().getCacheKeyFactory().getPostprocessedBitmapCacheKey(imageRequest, null));
        if (closeableReference == null || closeableReference.get() == null || !(closeableReference.get() instanceof CloseableStaticBitmap)) {
            return null;
        }
        return closeableReference;
    }
}
