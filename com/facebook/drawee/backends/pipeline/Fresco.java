package com.facebook.drawee.backends.pipeline;

import X.C1878560ysN;
import X.C1885440z3T;
import X.C1889150z9S;
import X.C2399681Iq3;
import X.InterfaceC1238670iEI;
import X.InterfaceC1885400z3P;
import android.content.Context;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilderSupplier;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.soloader.SoLoader;
import com.fackbook.drawee.DefaultDraweeConfig;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public class Fresco {
    public static final Class<?> TAG = Fresco.class;
    public static boolean sCanReInitialize = true;
    public static PipelineDraweeControllerBuilderSupplier sDraweeControllerBuilderSupplier;
    public static InterfaceC1885400z3P sIDraweeControllerBuilderSupplier;
    public static volatile boolean sIsInitialized;
    public static volatile boolean sIsLazyInit;

    public static boolean isLazyInit() {
        return sIsLazyInit;
    }

    public static PipelineDraweeControllerBuilderSupplier getDraweeControllerBuilderSupplier() {
        tryInitDraweeControllerBuilderSupplier();
        return sDraweeControllerBuilderSupplier;
    }

    public static ImagePipelineFactory getImagePipelineFactory() {
        return ImagePipelineFactory.getInstance();
    }

    public static ImagePipeline getImagePipeline() {
        return getImagePipelineFactory().getImagePipeline();
    }

    public static boolean hasBeenInitialized() {
        if (isLazyInit()) {
            return sIsLazyInit;
        }
        return sIsInitialized;
    }

    public static PipelineDraweeControllerBuilder newDraweeControllerBuilder() {
        tryInitDraweeControllerBuilderSupplier();
        return sDraweeControllerBuilderSupplier.get();
    }

    public static void shutDown() {
        sDraweeControllerBuilderSupplier = null;
        SimpleDraweeView.shutDown();
        ImagePipelineFactory.shutDown();
    }

    public static void tryInitDraweeControllerBuilderSupplier() {
        InterfaceC1885400z3P interfaceC1885400z3P;
        if (sDraweeControllerBuilderSupplier == null) {
            DefaultDraweeConfig.LIZJ.getClass();
            Lazy lazy = DefaultDraweeConfig.LIZIZ;
            KProperty[] kPropertyArr = DefaultDraweeConfig.LIZ;
            if (lazy.getValue() != null) {
                sDraweeControllerBuilderSupplier = (PipelineDraweeControllerBuilderSupplier) ((Supplier) lazy.getValue());
            }
        }
        if (sDraweeControllerBuilderSupplier == null && (interfaceC1885400z3P = sIDraweeControllerBuilderSupplier) != null) {
            sDraweeControllerBuilderSupplier = interfaceC1885400z3P.LIZ();
        }
    }

    public static void setCanReInitialize(boolean z) {
        sCanReInitialize = z;
    }

    public static void setIsLazyInit(boolean z) {
        sIsLazyInit = z;
    }

    public static void initialize(Context context) {
        initialize(context, null, null);
    }

    public static void initialize(Context context, ImagePipelineConfig imagePipelineConfig) {
        initialize(context, imagePipelineConfig, null);
    }

    public static void initialize(Context context, InterfaceC1238670iEI interfaceC1238670iEI) {
        initialize(context, interfaceC1238670iEI, null, null);
    }

    public static void initializeDrawee(final Context context, final C1878560ysN c1878560ysN) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("Fresco.initializeDrawee");
        }
        InterfaceC1885400z3P interfaceC1885400z3P = new InterfaceC1885400z3P() { // from class: X.0z1L
            public volatile PipelineDraweeControllerBuilderSupplier LIZ;

            @Override // X.InterfaceC1885400z3P
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1885400z3P
            public final PipelineDraweeControllerBuilderSupplier LIZ() {
                if (this.LIZ == null) {
                    synchronized (this) {
                        if (this.LIZ == null) {
                            this.LIZ = new PipelineDraweeControllerBuilderSupplier(context, c1878560ysN);
                        }
                    }
                }
                return this.LIZ;
            }
        };
        sIDraweeControllerBuilderSupplier = interfaceC1885400z3P;
        SimpleDraweeView.initialize(interfaceC1885400z3P);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public static void initialize(Context context, ImagePipelineConfig imagePipelineConfig, C1878560ysN c1878560ysN) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("Fresco#initialize");
        }
        if (sIsLazyInit) {
            FLog.d(TAG, "I will not continue initialization，Because lazy loading is set up");
            return;
        }
        if (sIsInitialized) {
            FLog.e(TAG, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
            if (!sCanReInitialize) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                    return;
                }
                return;
            }
        } else {
            sIsInitialized = true;
        }
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("Fresco.initialize->SoLoader.init");
            }
            if (C1885440z3T.LIZIZ != null) {
                C1885440z3T.LIZJ = true;
            } else {
                try {
                    SoLoader.init(context, 0);
                    C1885440z3T.LIZJ = true;
                } catch (Throwable th) {
                    FLog.w(C1885440z3T.LIZ, th, "Could not initialize SoLoader", new Object[0]);
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        } catch (Exception e) {
            FLog.w(TAG, e, "Could not initialize SoLoader", new Object[0]);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (imagePipelineConfig == null) {
            ImagePipelineFactory.initialize(applicationContext);
        } else {
            ImagePipelineFactory.initialize(imagePipelineConfig);
            getImagePipelineFactory().setSplitMemCache(C1889150z9S.isSplitMemCache());
            getImagePipelineFactory().setEnableBigImgCache(C1889150z9S.isEnableBigImgCache());
            getImagePipelineFactory().setBigImgSizeLimit(C1889150z9S.getBigImgSizeLimit());
            getImagePipelineFactory().setSplitPrefetchCache(C1889150z9S.isSplitPrefetchCache());
            getImagePipelineFactory().setNewLocalVideoThumbnailOptEnabled(C1889150z9S.isNewLocalVideoThumbnailOptEnabled());
        }
        initializeDrawee(applicationContext, c1878560ysN);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public static void initialize(Context context, InterfaceC1238670iEI interfaceC1238670iEI, C1878560ysN c1878560ysN, Boolean bool) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("Fresco#initialize");
        }
        if (sIsLazyInit) {
            FLog.d(TAG, "I will not continue initialization，Because lazy loading is set up");
            return;
        }
        if (sIsInitialized) {
            FLog.w(TAG, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            sIsInitialized = true;
        }
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("Fresco.initialize->SoLoader.init");
            }
            if (C1885440z3T.LIZIZ != null) {
                C1885440z3T.LIZJ = true;
            } else {
                try {
                    SoLoader.init(context, 0);
                    C1885440z3T.LIZJ = true;
                } catch (Throwable th) {
                    FLog.w(C1885440z3T.LIZ, th, "Could not initialize SoLoader", new Object[0]);
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        } catch (Exception e) {
            FLog.w(TAG, e, "Could not initialize SoLoader", new Object[0]);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (interfaceC1238670iEI == null) {
            ImagePipelineFactory.initialize(applicationContext);
        } else {
            ImagePipelineFactory.initialize(interfaceC1238670iEI, bool);
            getImagePipelineFactory().setSplitMemCache(C1889150z9S.isSplitMemCache());
            getImagePipelineFactory().setEnableBigImgCache(C1889150z9S.isEnableBigImgCache());
            getImagePipelineFactory().setBigImgSizeLimit(C1889150z9S.getBigImgSizeLimit());
            getImagePipelineFactory().setSplitPrefetchCache(C1889150z9S.isSplitPrefetchCache());
            getImagePipelineFactory().setNewLocalVideoThumbnailOptEnabled(C1889150z9S.isNewLocalVideoThumbnailOptEnabled());
        }
        initializeDrawee(applicationContext, c1878560ysN);
        if (Boolean.TRUE.equals(bool)) {
            tryInitDraweeControllerBuilderSupplier();
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }
}
