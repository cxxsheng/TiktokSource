package com.ss.android.ugc.effectmanager.algorithm;

import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AlgorithmModelManager {
    public static AlgorithmModelManager INSTANCE;
    public static DownloadableModelConfig configRef;
    public final Lazy knAlgorithmRepository$delegate;
    public static final Companion Companion = new Companion();
    public static final Object SINGLETON_LOCK = new Object();

    @JvmStatic
    public static final AlgorithmModelManager getInstance() {
        return Companion.getInstance();
    }

    @JvmStatic
    public static final void initialize(DownloadableModelConfig downloadableModelConfig) {
        Companion.initialize(downloadableModelConfig);
    }

    @JvmStatic
    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isInitialized() {
            if (AlgorithmModelManager.INSTANCE != null) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final AlgorithmModelManager getInstance() {
            if (AlgorithmModelManager.INSTANCE == null) {
                synchronized (AlgorithmModelManager.SINGLETON_LOCK) {
                    if (AlgorithmModelManager.INSTANCE == null) {
                        if (AlgorithmModelManager.configRef != null) {
                            DownloadableModelConfig downloadableModelConfig = AlgorithmModelManager.configRef;
                            Intrinsics.checkNotNull(downloadableModelConfig);
                            AlgorithmModelManager.INSTANCE = new AlgorithmModelManager(downloadableModelConfig);
                            AlgorithmModelManager.configRef = null;
                        } else {
                            throw new IllegalStateException("AlgorithmModelManager has not initialized");
                        }
                    }
                }
            }
            AlgorithmModelManager algorithmModelManager = AlgorithmModelManager.INSTANCE;
            Intrinsics.checkNotNull(algorithmModelManager);
            return algorithmModelManager;
        }

        @JvmStatic
        public final void initialize(DownloadableModelConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            if (isInitialized()) {
                return;
            }
            AlgorithmModelManager.configRef = config;
        }
    }

    private final AlgorithmRepository getKnAlgorithmRepository() {
        return (AlgorithmRepository) this.knAlgorithmRepository$delegate.getValue();
    }

    public final void removeNotInLRU() {
        getKnAlgorithmRepository().LIZLLL.LIZJ();
    }

    public final String findResourceUri(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return findResourceUri(0, modelName);
    }

    public AlgorithmModelManager(DownloadableModelConfig downloadableModelConfig) {
        this.knAlgorithmRepository$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(downloadableModelConfig, 379));
    }

    public final void fetchResourcesWithModelNames(String[] modelNames, FetchResourcesListener fetchResourcesListener) {
        Intrinsics.checkNotNullParameter(modelNames, "modelNames");
        fetchResourcesWithModelNames(0, modelNames, fetchResourcesListener);
    }

    public final String findResourceUri(int i, String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        AlgorithmRepository knAlgorithmRepository = getKnAlgorithmRepository();
        knAlgorithmRepository.getClass();
        return knAlgorithmRepository.LJ().realFindResourceUri(i, null, modelName);
    }

    public final void fetchResourcesWithModelNames(int i, String[] modelNames, final FetchResourcesListener fetchResourcesListener) {
        Intrinsics.checkNotNullParameter(modelNames, "modelNames");
        getKnAlgorithmRepository().LIZJ(i, modelNames, new IEffectPlatformBaseListener<String[]>() { // from class: com.ss.android.ugc.effectmanager.algorithm.AlgorithmModelManager.fetchResourcesWithModelNames.1
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(String[] response) {
                Intrinsics.checkNotNullParameter(response, "response");
                FetchResourcesListener fetchResourcesListener2 = fetchResourcesListener;
                if (fetchResourcesListener2 != null) {
                    fetchResourcesListener2.onSuccess();
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(String[] strArr, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                FetchResourcesListener fetchResourcesListener2 = fetchResourcesListener;
                if (fetchResourcesListener2 != null) {
                    fetchResourcesListener2.onFailed(exception.LIZLLL);
                }
            }
        });
    }
}
