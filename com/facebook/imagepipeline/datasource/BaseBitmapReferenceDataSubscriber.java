package com.facebook.imagepipeline.datasource;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* loaded from: classes28.dex */
public abstract class BaseBitmapReferenceDataSubscriber extends BaseDataSubscriber<CloseableReference<CloseableImage>> {
    public abstract void onNewResultImpl(CloseableReference<Bitmap> closeableReference);

    @Override // com.facebook.datasource.BaseDataSubscriber
    public void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
        CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference;
        if (!dataSource.isFinished()) {
            return;
        }
        CloseableReference<CloseableImage> result = dataSource.getResult();
        if (result != null && (result.get() instanceof CloseableStaticBitmap)) {
            closeableReferenceCloneUnderlyingBitmapReference = ((CloseableStaticBitmap) result.get()).cloneUnderlyingBitmapReference();
        } else {
            closeableReferenceCloneUnderlyingBitmapReference = null;
        }
        try {
            onNewResultImpl(closeableReferenceCloneUnderlyingBitmapReference);
        } finally {
            CloseableReference.closeSafely(closeableReferenceCloneUnderlyingBitmapReference);
            CloseableReference.closeSafely(result);
        }
    }
}
