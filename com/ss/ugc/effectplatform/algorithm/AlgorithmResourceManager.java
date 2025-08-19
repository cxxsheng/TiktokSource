package com.ss.ugc.effectplatform.algorithm;

import X.C0SDT;
import X.C2314861FcX;
import X.C2314921Fcd;
import X.C2315271FdC;
import X.C2315471FdW;
import X.C2315971FeK;
import X.C2316561FfH;
import X.C2316971Ffw;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import X.InterfaceC2316321Fet;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AlgorithmResourceManager {
    public static final Companion Companion = new Companion();
    public static AlgorithmResourceManager LJII;
    public final EffectConfig LIZ;
    public final C2314921Fcd LIZIZ;
    public final C2315271FdC LIZJ;
    public AlgorithmModelResourceFinder LIZLLL;
    public C2314861FcX LJ;
    public final AlgorithmRepository LJFF;
    public InterfaceC2316321Fet LJI;

    @JvmStatic
    public static final AlgorithmResourceManager getInstance() {
        return Companion.getInstance();
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isInitialized() {
            if (AlgorithmResourceManager.LJII != null) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final AlgorithmResourceManager getInstance() {
            AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.LJII;
            if (algorithmResourceManager != null) {
                return algorithmResourceManager;
            }
            throw new IllegalStateException("AlgorithmManager has not initialized,call AlgorithmManager#initialize first!");
        }

        @JvmStatic
        public final synchronized void initialize(EffectConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            if (AlgorithmResourceManager.LJII == null) {
                AlgorithmResourceManager.LJII = new AlgorithmResourceManager(config);
            } else {
                throw new IllegalStateException("Duplicate initialization");
            }
        }
    }

    public final C2314861FcX LIZJ() {
        C2314861FcX c2314861FcX = this.LJ;
        if (c2314861FcX == null) {
            EffectConfig effectConfig = this.LIZ;
            ModelConfigArbiter.Companion.getClass();
            C2314861FcX c2314861FcX2 = new C2314861FcX(effectConfig, ModelConfigArbiter.Companion.LIZIZ(effectConfig), this.LIZJ, this.LIZIZ);
            this.LJ = c2314861FcX2;
            return c2314861FcX2;
        }
        return c2314861FcX;
    }

    public final AlgorithmModelResourceFinder getResourceFinder() {
        AlgorithmModelResourceFinder algorithmModelResourceFinder = this.LIZLLL;
        if (algorithmModelResourceFinder == null) {
            C2314921Fcd c2314921Fcd = this.LIZIZ;
            C2315271FdC c2315271FdC = this.LIZJ;
            this.LIZ.getClass();
            AlgorithmModelResourceFinder algorithmModelResourceFinder2 = new AlgorithmModelResourceFinder(c2314921Fcd, c2315271FdC, null, this.LIZ);
            this.LIZLLL = algorithmModelResourceFinder2;
            return algorithmModelResourceFinder2;
        }
        return algorithmModelResourceFinder;
    }

    public AlgorithmResourceManager(EffectConfig effectConfig) {
        Object obj;
        this.LIZ = effectConfig;
        C2315271FdC c2315271FdC = new C2315271FdC(effectConfig.LJJIJIIJI, effectConfig.LJJIJIL, effectConfig.LJJLIIIIJ);
        this.LIZJ = c2315271FdC;
        InterfaceC2315181Fd3 interfaceC2315181Fd3LIZ = C2315471FdW.LIZ(effectConfig.LJJIJLIJ);
        if (interfaceC2315181Fd3LIZ != null && (interfaceC2315181Fd3LIZ instanceof C2314921Fcd)) {
            this.LIZIZ = (C2314921Fcd) interfaceC2315181Fd3LIZ;
        } else {
            C2314921Fcd c2314921Fcd = new C2314921Fcd(effectConfig, effectConfig.LJJIJLIJ, effectConfig.LJIIJ, effectConfig.LJJJJ.hashCode(), c2315271FdC);
            this.LIZIZ = c2314921Fcd;
            String dirPath = effectConfig.LJJIJLIJ;
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            C2315471FdW.LIZ.put(dirPath, c2314921Fcd);
        }
        if (AlgorithmRepository.LJI == null) {
            AlgorithmRepository.LJI = new AlgorithmRepository(effectConfig);
        }
        if (effectConfig.LJJJJJ && (obj = effectConfig.LJJIJIIJI) != null) {
            C2315971FeK.LIZ(obj);
        }
        this.LJFF = C0SDT.LIZ();
        EpABConfig.INSTANCE.getClass();
        if (EpABConfig.LJIILIIL) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZJ("JKL", "[UnzipNative][注入SoLoader][AlgorithmResourceManager]");
            FileManager fileManager = FileManager.LIZ;
            AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(717);
            fileManager.getClass();
            FileManager.LIZIZ = aFLambdaS348S0000000_50;
        }
    }

    public final void LIZIZ(final IEffectPlatformBaseListener iEffectPlatformBaseListener, final List requirements) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        final AlgorithmRepository algorithmRepository = this.LJFF;
        algorithmRepository.getClass();
        EpABConfig.INSTANCE.getClass();
        C2316561FfH c2316561FfH = algorithmRepository.LIZ.LJJIIZ;
        final String strLIZ = C2316971Ffw.LIZ();
        c2316561FfH.LIZ(new BaseTask(strLIZ) { // from class: X.1Fcw
            @Override // com.ss.ugc.effectplatform.task.BaseTask
            public final void LJFF() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.ugc.effectplatform.task.BaseTask
            public final void LIZLLL() {
                try {
                    algorithmRepository.LIZLLL().LIZIZ(requirements, null);
                    IEffectPlatformBaseListener<String[]> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener2 != 0) {
                        Object[] array = requirements.toArray(new String[0]);
                        if (array != null) {
                            iEffectPlatformBaseListener2.onSuccess(array);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.rep.AlgorithmRepository$fetchResourcesNeededByRequirements$1", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    IEffectPlatformBaseListener<String[]> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener3 != null) {
                        iEffectPlatformBaseListener3.onFail(null, new ExceptionResult(e));
                    }
                }
            }
        });
    }

    public final void LIZ(final String[] requirements, final Map<String, ? extends List<String>> modelNames, final IEffectPlatformBaseListener<Long> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(modelNames, "modelNames");
        final AlgorithmRepository algorithmRepository = this.LJFF;
        algorithmRepository.getClass();
        EpABConfig.INSTANCE.getClass();
        C2316561FfH c2316561FfH = algorithmRepository.LIZ.LJJIIZ;
        final String strLIZ = C2316971Ffw.LIZ();
        c2316561FfH.LIZIZ("DownloadModelDirectly", new BaseTask(strLIZ) { // from class: X.1Fcv
            @Override // com.ss.ugc.effectplatform.task.BaseTask
            public final void LJFF() {
            }

            @Override // com.ss.ugc.effectplatform.task.BaseTask
            public final void LIZLLL() {
                try {
                    algorithmRepository.LIZLLL().LIZIZ(ArraysKt___ArraysKt.toList(requirements), modelNames);
                    IEffectPlatformBaseListener<Long> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener2 != null) {
                        iEffectPlatformBaseListener2.onSuccess(Long.valueOf(algorithmRepository.LJ().getEffectHandle()));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.rep.AlgorithmRepository$fetchResourcesByRequirementsAndModelNames$1", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    IEffectPlatformBaseListener<Long> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener3 != null) {
                        iEffectPlatformBaseListener3.onFail(null, new ExceptionResult(e));
                    }
                }
            }
        });
    }
}
