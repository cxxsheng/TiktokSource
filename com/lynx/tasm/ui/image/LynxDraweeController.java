package com.lynx.tasm.ui.image;

import X.C1885730z3w;
import X.InterfaceC1331420kdt;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public class LynxDraweeController extends LynxAbstractDraweeController<CloseableReference<CloseableImage>, ImageInfo> {
    public Supplier<DataSource<CloseableReference<CloseableImage>>> mDataSourceSupplier;
    public final DrawableFactory mDefaultDrawableFactory;
    public ImageOriginListener mImageOriginListener;
    public final MemoryCache<CacheKey, CloseableImage> mMemoryCache;

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public DataSource<CloseableReference<CloseableImage>> getDataSource() {
        return this.mDataSourceSupplier.get();
    }

    public synchronized RequestListener getRequestListener() {
        C1885730z3w c1885730z3w;
        if (this.mImageOriginListener != null) {
            c1885730z3w = new C1885730z3w(getId(), this.mImageOriginListener);
        } else {
            c1885730z3w = null;
        }
        return c1885730z3w;
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("super", super.toString());
        stringHelper.add("dataSourceSupplier", this.mDataSourceSupplier);
        return stringHelper.toString();
    }

    private void init(Supplier<DataSource<CloseableReference<CloseableImage>>> supplier) {
        this.mDataSourceSupplier = supplier;
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public void releaseImage(CloseableReference<CloseableImage> closeableReference) {
        CloseableReference.closeSafely(closeableReference);
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public int getImageHash(CloseableReference<CloseableImage> closeableReference) {
        if (closeableReference != null) {
            return closeableReference.getValueHash();
        }
        return 0;
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public ImageInfo getImageInfo(CloseableReference<CloseableImage> closeableReference) {
        Preconditions.checkState(CloseableReference.isValid(closeableReference));
        return closeableReference.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public void releaseDrawable(Drawable drawable) {
        if (drawable instanceof InterfaceC1331420kdt) {
            ((InterfaceC1331420kdt) drawable).dropCaches();
        }
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeController
    public Drawable createDrawable(CloseableReference<CloseableImage> closeableReference) {
        Preconditions.checkState(CloseableReference.isValid(closeableReference));
        CloseableImage closeableImage = closeableReference.get();
        Drawable drawableCreateDrawable = this.mDefaultDrawableFactory.createDrawable(closeableImage);
        if (drawableCreateDrawable != null) {
            return drawableCreateDrawable;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unrecognized image class: ");
        sb.append(closeableImage);
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }

    public LynxDraweeController(AsyncDeferredReleaser asyncDeferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache<CacheKey, CloseableImage> memoryCache) {
        super(asyncDeferredReleaser, executor, null, null);
        this.mDefaultDrawableFactory = drawableFactory;
        this.mMemoryCache = memoryCache;
    }

    public void initialize(Supplier<DataSource<CloseableReference<CloseableImage>>> supplier, String str, Object obj, ImageOriginListener imageOriginListener) {
        this.mImageOriginListener = imageOriginListener;
        super.initialize(str, obj);
        init(supplier);
    }
}
