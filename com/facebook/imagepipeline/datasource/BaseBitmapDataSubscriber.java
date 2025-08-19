package com.facebook.imagepipeline.datasource;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;

/* loaded from: classes28.dex */
public abstract class BaseBitmapDataSubscriber extends BaseDataSubscriber<CloseableReference<CloseableImage>> {
    public abstract void onNewResultImpl(Bitmap bitmap);

    @Override // com.facebook.datasource.BaseDataSubscriber
    public void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
        Bitmap underlyingBitmap;
        if (!dataSource.isFinished()) {
            return;
        }
        CloseableReference<CloseableImage> result = dataSource.getResult();
        if (result != null && (result.get() instanceof CloseableBitmap)) {
            underlyingBitmap = ((CloseableBitmap) result.get()).getUnderlyingBitmap();
        } else {
            underlyingBitmap = null;
        }
        try {
            onNewResultImpl(underlyingBitmap);
        } finally {
            CloseableReference.closeSafely(result);
        }
    }
}
