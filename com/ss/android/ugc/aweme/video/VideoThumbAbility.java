package com.ss.android.ugc.aweme.video;

import X.C1887080z67;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.video.experiment.ProgressThumbSRExp;
import com.ss.android.ugc.aweme.video.experiment.ThumbChangeFrescoLoadExp;
import com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes32.dex */
public class VideoThumbAbility implements IVideoThumbAbility {
    @Override // com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility
    public boolean enable() {
        return ((Boolean) ThumbChangeFrescoLoadExp.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility
    public void startDownloadThumbs(String str) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(ApplicationHolder.getApplication());
        lightenImageRequestBuilderLoad.callerId("progress_thumb");
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilderLoad.LJJJJI = "progress_thumb_fresco_cache";
        lightenImageRequestBuilderLoad.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility
    public void startDownloadThumbs(ArrayList<String> arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            startDownloadThumbs(arrayList.get(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility
    public Bitmap getThumbBitmap(String str, Rect rect) throws InterruptedException {
        int iIntValue;
        final Bitmap[] bitmapArr = {null};
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setRegionToDecode(rect);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("progress_thumb_fresco_cache");
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
        if (((Boolean) ProgressThumbSRExp.LIZIZ.getValue()).booleanValue() && (iIntValue = ((Number) ProgressThumbSRExp.LIZJ.getValue()).intValue()) > 0) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(C1887080z67.LIZ(iIntValue));
        }
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "progress_thumb");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L51
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    countDownLatch.countDown();
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap != null) {
                        bitmapArr[0] = bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
                    }
                    countDownLatch.countDown();
                }
            }, CallerThreadExecutor.getInstance());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.vid107", "gthubit", "java/lang/Throwable", ProfileManager.VERSION);
            countDownLatch.countDown();
        }
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.vid107", "gthubit", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return bitmapArr[0];
    }
}
