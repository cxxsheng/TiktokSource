package com.facebook.drawee.backends.pipeline;

import X.C1878560ysN;
import X.C1884100z1J;
import X.InterfaceC1885390z3O;
import android.content.Context;
import android.content.res.Resources;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Supplier;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.Set;

/* loaded from: classes32.dex */
public class PipelineDraweeControllerBuilderSupplier implements Supplier<PipelineDraweeControllerBuilder> {
    public final Set<ControllerListener> mBoundControllerListeners;
    public final Context mContext;
    public final InterfaceC1885390z3O mDraweePlaceHolderConfig;
    public final ImagePipeline mImagePipeline;
    public final PipelineDraweeControllerFactory mPipelineDraweeControllerFactory;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.facebook.common.internal.Supplier
    public PipelineDraweeControllerBuilder get() {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = new PipelineDraweeControllerBuilder(this.mContext, this.mPipelineDraweeControllerFactory, this.mImagePipeline, this.mBoundControllerListeners);
        pipelineDraweeControllerBuilder.setDraweePlaceHolderConfig(this.mDraweePlaceHolderConfig);
        return pipelineDraweeControllerBuilder;
    }

    public PipelineDraweeControllerBuilderSupplier(Context context) {
        this(context, null);
    }

    public PipelineDraweeControllerBuilderSupplier(Context context, C1878560ysN c1878560ysN) {
        this(context, ImagePipelineFactory.getInstance(), c1878560ysN);
    }

    public PipelineDraweeControllerBuilderSupplier(Context context, ImagePipelineFactory imagePipelineFactory, C1878560ysN c1878560ysN) {
        this(context, imagePipelineFactory, null, c1878560ysN);
    }

    public PipelineDraweeControllerBuilderSupplier(Context context, ImagePipelineFactory imagePipelineFactory, Set<ControllerListener> set, C1878560ysN c1878560ysN) {
        C1884100z1J c1884100z1J;
        Set<ControllerListener> set2;
        this.mContext = context;
        ImagePipeline imagePipeline = imagePipelineFactory.getImagePipeline();
        this.mImagePipeline = imagePipeline;
        PipelineDraweeControllerFactory pipelineDraweeControllerFactory = new PipelineDraweeControllerFactory();
        this.mPipelineDraweeControllerFactory = pipelineDraweeControllerFactory;
        Resources resources = context.getResources();
        DeferredReleaser deferredReleaser = DeferredReleaser.getInstance();
        DrawableFactory animatedDrawableFactory = imagePipelineFactory.getAnimatedDrawableFactory(context);
        UiThreadImmediateExecutorService uiThreadImmediateExecutorService = UiThreadImmediateExecutorService.getInstance();
        MemoryCache<CacheKey, CloseableImage> bitmapMemoryCache = imagePipeline.getBitmapMemoryCache();
        if (c1878560ysN != null) {
            c1884100z1J = c1878560ysN.LIZ;
            set2 = c1878560ysN.LIZIZ;
        } else {
            c1884100z1J = null;
            set2 = null;
        }
        pipelineDraweeControllerFactory.init(resources, deferredReleaser, animatedDrawableFactory, uiThreadImmediateExecutorService, bitmapMemoryCache, null, c1884100z1J, set2);
        this.mBoundControllerListeners = set;
        this.mDraweePlaceHolderConfig = null;
    }
}
