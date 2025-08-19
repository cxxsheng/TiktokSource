package com.lynx.tasm.ui.image;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder;
import com.lynx.tasm.ui.image.fresco.LynxUIThreadImmediateExecutor;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public class LynxDraweeControllerBuilder extends LynxAbstractDraweeControllerBuilder<LynxDraweeControllerBuilder, ImageRequest, CloseableReference<CloseableImage>, ImageInfo> {
    public DrawableFactory mDrawableFactory;
    public ImageOriginListener mImageOriginListener;
    public final ImagePipeline mImagePipeline;

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder
    public /* bridge */ /* synthetic */ LynxAbstractDraweeControllerBuilder reset() {
        reset();
        return this;
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder
    public LynxDraweeControllerBuilder reset() {
        this.mImageOriginListener = null;
        super.reset();
        return this;
    }

    public LynxDraweeController newController() {
        Executor uiThreadImmediateExecutorService;
        AsyncDeferredReleaser asyncDeferredReleaser = AsyncDeferredReleaser.getInstance();
        DrawableFactory drawableFactory = this.mDrawableFactory;
        if (this.mEnableAsyncCallback) {
            uiThreadImmediateExecutorService = LynxUIThreadImmediateExecutor.getInstance();
        } else {
            uiThreadImmediateExecutorService = UiThreadImmediateExecutorService.getInstance();
        }
        return new LynxDraweeController(asyncDeferredReleaser, drawableFactory, uiThreadImmediateExecutorService, this.mImagePipeline.getBitmapMemoryCache());
    }

    /* renamed from: com.lynx.tasm.ui.image.LynxDraweeControllerBuilder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$ui$image$LynxAbstractDraweeControllerBuilder$CacheLevel;

        static {
            int[] iArr = new int[LynxAbstractDraweeControllerBuilder.CacheLevel.values().length];
            $SwitchMap$com$lynx$tasm$ui$image$LynxAbstractDraweeControllerBuilder$CacheLevel = iArr;
            try {
                iArr[LynxAbstractDraweeControllerBuilder.CacheLevel.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ui$image$LynxAbstractDraweeControllerBuilder$CacheLevel[LynxAbstractDraweeControllerBuilder.CacheLevel.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ui$image$LynxAbstractDraweeControllerBuilder$CacheLevel[LynxAbstractDraweeControllerBuilder.CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder
    public LynxAbstractDraweeController obtainController() {
        LynxDraweeController lynxDraweeControllerNewController;
        LynxAbstractDraweeController oldController = getOldController();
        String strGenerateUniqueControllerId = LynxAbstractDraweeControllerBuilder.generateUniqueControllerId();
        if (oldController instanceof LynxDraweeController) {
            lynxDraweeControllerNewController = (LynxDraweeController) oldController;
        } else {
            lynxDraweeControllerNewController = newController();
        }
        lynxDraweeControllerNewController.initialize(obtainDataSourceSupplier(lynxDraweeControllerNewController, strGenerateUniqueControllerId), strGenerateUniqueControllerId, getCallerContext(), this.mImageOriginListener);
        return lynxDraweeControllerNewController;
    }

    public RequestListener getRequestListener(LynxAbstractDraweeController lynxAbstractDraweeController) {
        if (lynxAbstractDraweeController instanceof LynxDraweeController) {
            return ((LynxDraweeController) lynxAbstractDraweeController).getRequestListener();
        }
        return null;
    }

    public LynxDraweeControllerBuilder setImageOriginListener(ImageOriginListener imageOriginListener) {
        this.mImageOriginListener = imageOriginListener;
        getThis();
        return this;
    }

    public static ImageRequest.RequestLevel convertCacheLevelToRequestLevel(LynxAbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$ui$image$LynxAbstractDraweeControllerBuilder$CacheLevel[cacheLevel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cache level");
                sb.append(cacheLevel);
                sb.append("is not supported. ");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
            return ImageRequest.RequestLevel.DISK_CACHE;
        }
        return ImageRequest.RequestLevel.FULL_FETCH;
    }

    public LynxDraweeControllerBuilder(Context context, DrawableFactory drawableFactory) {
        super(context);
        this.mImagePipeline = Fresco.getImagePipeline();
        this.mDrawableFactory = drawableFactory;
    }

    @Override // com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder
    public DataSource<CloseableReference<CloseableImage>> getDataSourceForRequest(LynxAbstractDraweeController lynxAbstractDraweeController, String str, ImageRequest imageRequest, Object obj, LynxAbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        return this.mImagePipeline.fetchDecodedImage(imageRequest, obj, convertCacheLevelToRequestLevel(cacheLevel), getRequestListener(lynxAbstractDraweeController));
    }
}
