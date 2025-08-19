package com.ss.android.ugc.cut_imageloader_fresco_dmt;

import Y.ARunnableS373S0100000_37;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.animated.factory.AnimatedFactory;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Request {
    public final TransmitHandler LIZ;
    public final WeakReference<ImageView> LIZIZ;
    public final DataSource<CloseableReference<CloseableImage>> LIZJ;
    public final CutSubscriber LIZLLL;
    public CloseableReference<CloseableImage> LJ;

    public final class CutSubscriber extends BaseDataSubscriber<CloseableReference<CloseableImage>> {
        public final /* synthetic */ Request LIZ;

        @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
        public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
        }

        @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
        public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        }

        public CutSubscriber(Request this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.LIZ = this$0;
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            Throwable failureCause;
            if (dataSource == null) {
                failureCause = null;
            } else {
                failureCause = dataSource.getFailureCause();
            }
            Intrinsics.stringPlus("onFailureImpl : ", failureCause);
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            CloseableReference<CloseableImage> closeableReference;
            DrawableFactory animatedDrawableFactory;
            if (dataSource != null && dataSource.isFinished()) {
                CloseableReference<CloseableImage> result = dataSource.getResult();
                ImageView imageView = this.LIZ.LIZIZ.get();
                if (result != null) {
                    if (imageView != null) {
                        try {
                            CloseableImage closeableImage = result.get();
                            Intrinsics.checkNotNullExpressionValue(closeableImage, "ref.get()");
                            CloseableImage closeableImage2 = closeableImage;
                            if (closeableImage2 instanceof CloseableBitmap) {
                                this.LIZ.LIZ(new ALambdaS562S0200000_37(imageView, closeableImage2, 122));
                            } else if (closeableImage2 instanceof CloseableAnimatedImage) {
                                AnimatedFactory animatedFactory = Fresco.getImagePipelineFactory().getAnimatedFactory();
                                if (animatedFactory != null && (animatedDrawableFactory = animatedFactory.getAnimatedDrawableFactory(imageView.getContext())) != null) {
                                    Request request = this.LIZ;
                                    Drawable drawableCreateDrawable = animatedDrawableFactory.createDrawable(closeableImage2);
                                    if (drawableCreateDrawable != null) {
                                        request.LIZ(new ALambdaS562S0200000_37(imageView, drawableCreateDrawable, 123));
                                    }
                                }
                            } else {
                                int sizeInBytes = closeableImage2.getSizeInBytes();
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(new byte[sizeInBytes], 0, sizeInBytes);
                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                                    this.LIZ.LIZ(new ALambdaS562S0200000_37(imageView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, 124));
                                }
                            }
                            closeableReference = this.LIZ.LJ;
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.cut_imageloader_fresco_dmt.Request$CutSubscriber", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                                CloseableReference.closeSafely(result);
                                closeableReference = this.LIZ.LJ;
                                if (closeableReference != null) {
                                }
                            } catch (Throwable th2) {
                                CloseableReference<CloseableImage> closeableReference2 = this.LIZ.LJ;
                                if (closeableReference2 != null) {
                                    CloseableReference.closeSafely(closeableReference2);
                                }
                                this.LIZ.LJ = result;
                                throw th2;
                            }
                        }
                        if (closeableReference != null) {
                            CloseableReference.closeSafely(closeableReference);
                        }
                        this.LIZ.LJ = result;
                        return;
                    }
                    CloseableReference.closeSafely(result);
                }
            }
        }
    }

    public final void LIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.invoke();
        } else {
            this.LIZ.post(new ARunnableS373S0100000_37(runnable, 11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Request(android.net.Uri r6, android.widget.ImageView r7) {
        /*
            r5 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "Request_<init>_mainHandler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1
            r5.LIZ = r1
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r7)
            r5.LIZIZ = r0
            com.facebook.imagepipeline.request.ImageRequestBuilder r4 = com.facebook.imagepipeline.request.ImageRequestBuilder.newBuilderWithSource(r6)
            com.facebook.imagepipeline.common.ResizeOptions r3 = new com.facebook.imagepipeline.common.ResizeOptions
            r2 = 100
            if (r7 == 0) goto L7d
            int r0 = r7.getMeasuredWidth()
            if (r0 == 0) goto L7d
            int r1 = r7.getMeasuredWidth()
        L35:
            int r0 = r7.getMeasuredHeight()
            if (r0 == 0) goto L3f
            int r2 = r7.getMeasuredHeight()
        L3f:
            r3.<init>(r1, r2)
            r4.setResizeOptions(r3)
            com.facebook.imagepipeline.common.RotationOptions r0 = com.facebook.imagepipeline.common.RotationOptions.autoRotate()
            r4.setRotationOptions(r0)
            com.facebook.imagepipeline.request.ImageRequest r2 = r4.build()
            com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            boolean r0 = r0.isInBitmapMemoryCache(r2)
            java.lang.String r1 = "{\n            Fresco.get…eRequest, this)\n        }"
            if (r0 == 0) goto L71
            com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            com.facebook.datasource.DataSource r0 = r0.fetchImageFromBitmapCache(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L67:
            r5.LIZJ = r0
            com.ss.android.ugc.cut_imageloader_fresco_dmt.Request$CutSubscriber r0 = new com.ss.android.ugc.cut_imageloader_fresco_dmt.Request$CutSubscriber
            r0.<init>(r5)
            r5.LIZLLL = r0
            return
        L71:
            com.facebook.imagepipeline.core.ImagePipeline r0 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            com.facebook.datasource.DataSource r0 = r0.fetchDecodedImage(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L67
        L7d:
            r1 = 100
            if (r7 == 0) goto L3f
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.cut_imageloader_fresco_dmt.Request.<init>(android.net.Uri, android.widget.ImageView):void");
    }
}
