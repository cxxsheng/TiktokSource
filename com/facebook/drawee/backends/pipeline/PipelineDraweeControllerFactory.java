package com.facebook.drawee.backends.pipeline;

import X.C1884100z1J;
import X.C209400kb;
import android.content.res.Resources;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.Supplier;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public class PipelineDraweeControllerFactory {
    public DrawableFactory mAnimatedDrawableFactory;
    public Supplier<Boolean> mDebugOverlayEnabledSupplier;
    public DeferredReleaser mDeferredReleaser;
    public ImmutableList<DrawableFactory> mDrawableFactories;
    public Set<ControllerListener> mGlobalControllerListeners;
    public MemoryCache<CacheKey, CloseableImage> mMemoryCache;
    public Resources mResources;
    public Executor mUiThreadExecutor;

    public void init(Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache memoryCache, ImmutableList immutableList, Supplier supplier) {
        com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory_com_ss_android_ugc_aweme_lancet_FrescoMonitorLancet_init(this, resources, deferredReleaser, drawableFactory, executor, memoryCache, immutableList, supplier);
    }

    public void init(Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache memoryCache, ImmutableList immutableList, Supplier supplier, Set set) {
        com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory_com_ss_android_ugc_aweme_lancet_FrescoMonitorLancet_init(this, resources, deferredReleaser, drawableFactory, executor, memoryCache, immutableList, supplier, set);
    }

    public Set<ControllerListener> getGlobalControllerListeners() {
        return this.mGlobalControllerListeners;
    }

    public PipelineDraweeController newController() {
        PipelineDraweeController pipelineDraweeControllerInternalCreateController = internalCreateController(this.mResources, this.mDeferredReleaser, this.mAnimatedDrawableFactory, this.mUiThreadExecutor, this.mMemoryCache, this.mDrawableFactories);
        Supplier<Boolean> supplier = this.mDebugOverlayEnabledSupplier;
        if (supplier != null) {
            pipelineDraweeControllerInternalCreateController.h = supplier.get().booleanValue();
        }
        return pipelineDraweeControllerInternalCreateController;
    }

    public PipelineDraweeController internalCreateController(Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache<CacheKey, CloseableImage> memoryCache, ImmutableList<DrawableFactory> immutableList) {
        return new PipelineDraweeController(resources, deferredReleaser, drawableFactory, executor, memoryCache, immutableList);
    }

    public void com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory__init$___twin___(Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache<CacheKey, CloseableImage> memoryCache, ImmutableList<DrawableFactory> immutableList, Supplier<Boolean> supplier) {
        this.mResources = resources;
        this.mDeferredReleaser = deferredReleaser;
        this.mAnimatedDrawableFactory = drawableFactory;
        this.mUiThreadExecutor = executor;
        this.mMemoryCache = memoryCache;
        this.mDrawableFactories = immutableList;
        this.mDebugOverlayEnabledSupplier = supplier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory_com_ss_android_ugc_aweme_lancet_FrescoMonitorLancet_init(PipelineDraweeControllerFactory pipelineDraweeControllerFactory, Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache memoryCache, ImmutableList immutableList, Supplier supplier) {
        boolean z = C209400kb.LIZ;
        if (C209400kb.LIZ) {
            supplier = new C1884100z1J(Boolean.TRUE);
        }
        pipelineDraweeControllerFactory.com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory__init$___twin___(resources, deferredReleaser, drawableFactory, executor, memoryCache, immutableList, supplier);
    }

    public void com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory__init$___twin___(Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache<CacheKey, CloseableImage> memoryCache, ImmutableList<DrawableFactory> immutableList, Supplier<Boolean> supplier, Set<ControllerListener> set) {
        this.mResources = resources;
        this.mDeferredReleaser = deferredReleaser;
        this.mAnimatedDrawableFactory = drawableFactory;
        this.mUiThreadExecutor = executor;
        this.mMemoryCache = memoryCache;
        this.mDrawableFactories = immutableList;
        this.mDebugOverlayEnabledSupplier = supplier;
        this.mGlobalControllerListeners = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory_com_ss_android_ugc_aweme_lancet_FrescoMonitorLancet_init(PipelineDraweeControllerFactory pipelineDraweeControllerFactory, Resources resources, DeferredReleaser deferredReleaser, DrawableFactory drawableFactory, Executor executor, MemoryCache memoryCache, ImmutableList immutableList, Supplier supplier, Set set) {
        boolean z = C209400kb.LIZ;
        if (C209400kb.LIZ) {
            supplier = new C1884100z1J(Boolean.TRUE);
        }
        pipelineDraweeControllerFactory.com_facebook_drawee_backends_pipeline_PipelineDraweeControllerFactory__init$___twin___(resources, deferredReleaser, drawableFactory, executor, memoryCache, immutableList, supplier, set);
    }
}
