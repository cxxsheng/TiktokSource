package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import android.graphics.Bitmap;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class b<T> implements SingleOnSubscribe {
    public final /* synthetic */ DataSource<CloseableReference<CloseableImage>> LIZ;
    public final /* synthetic */ ImageRequest LIZIZ;

    public b(DataSource<CloseableReference<CloseableImage>> dataSource, ImageRequest imageRequest) {
        this.LIZ = dataSource;
        this.LIZIZ = imageRequest;
    }

    public static final class a extends BaseBitmapDataSubscriber {
        public final /* synthetic */ ImageRequest LIZ;
        public final /* synthetic */ SingleEmitter<String> LIZIZ;

        @Override // com.facebook.datasource.BaseDataSubscriber
        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            this.LIZIZ.tryOnError(new RuntimeException("loadFailed"));
        }

        @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
        public final void onNewResultImpl(Bitmap bitmap) {
            String absolutePath;
            File file;
            BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(this.LIZ, this));
            if ((resource instanceof FileBinaryResource) && (file = ((FileBinaryResource) resource).getFile()) != null) {
                absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            } else {
                absolutePath = "";
            }
            if (absolutePath.length() > 0) {
                this.LIZIZ.onSuccess(absolutePath);
            } else {
                this.LIZIZ.tryOnError(new RuntimeException("empty filePath"));
            }
        }

        public a(ImageRequest imageRequest, SingleEmitter<String> singleEmitter) {
            this.LIZ = imageRequest;
            this.LIZIZ = singleEmitter;
        }
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<String> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this.LIZ.subscribe(new a(this.LIZIZ, emitter), TTExecutors.getNormalExecutor());
    }
}
