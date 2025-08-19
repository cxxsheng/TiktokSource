package com.im.infra.utils;

import X.C1776650wE0;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.im.infra.abtest.AbTestMonitorImage;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ImFrescoUtils {
    public static final ImFrescoUtils INSTANCE = new ImFrescoUtils();

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("%%from=im");
        return StringBuilderCache.release(sb);
    }

    public static void LJFF(String str, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            FrescoHelper.LJIJJ(str, LIZIZ(callerId));
        } else {
            FrescoHelper.LJIJJ(str, null);
        }
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            FrescoHelper.LJI(simpleDraweeView, urlModel, -1, -1, LIZIZ(callerId));
        } else {
            FrescoHelper.LIZJ(simpleDraweeView, urlModel);
        }
    }

    public final void bindImage(SimpleDraweeView simpleDraweeView, String str, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            FrescoHelper.LJIIJ(simpleDraweeView, str, -1, -1, Bitmap.Config.ARGB_8888, LIZIZ(callerId));
        } else {
            FrescoHelper.bindImage(simpleDraweeView, str);
        }
    }

    public static void LJ(int i, int i2, ConsumerC consumerC, UrlModel urlModel, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LIZJ(i, i2, consumerC, urlModel, LIZIZ(callerId));
        } else {
            LIZJ(i, i2, consumerC, urlModel, null);
        }
    }

    public static void LIZJ(int i, int i2, final ConsumerC consumerC, UrlModel urlModel, String str) {
        ResizeOptions resizeOptions;
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        ImageRequest[] imageRequestArrLJIILJJIL = FrescoHelper.LJIILJJIL(urlModel, resizeOptions, Priority.MEDIUM, new C1776650wE0(), Bitmap.Config.ARGB_8888);
        if (imageRequestArrLJIILJJIL.length == 0) {
            return;
        }
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestArrLJIILJJIL[0], str);
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3s
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                dataSource.close();
                ConsumerC<Bitmap> consumerC2 = consumerC;
                if (consumerC2 != null) {
                    consumerC2.accept(null);
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    ConsumerC<Bitmap> consumerC2 = consumerC;
                    if (consumerC2 != null) {
                        consumerC2.accept(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    }
                    dataSourceFetchDecodedImage.close();
                    return;
                }
                ConsumerC<Bitmap> consumerC3 = consumerC;
                if (consumerC3 == null) {
                    return;
                }
                consumerC3.accept(null);
            }
        }, UiThreadImmediateExecutorService.getInstance());
    }

    public static void LIZLLL(int i, int i2, ConsumerC postRunnable, UrlModel urlModel, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        Intrinsics.checkNotNullParameter(postRunnable, "postRunnable");
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            FrescoHelper.LJIILLIIL(i, i2, postRunnable, urlModel, LIZIZ(callerId));
        } else {
            FrescoHelper.loadBitmapSynchronized(urlModel, i, i2, postRunnable);
        }
    }
}
