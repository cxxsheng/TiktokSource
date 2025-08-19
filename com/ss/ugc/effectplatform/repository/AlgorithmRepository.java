package com.ss.ugc.effectplatform.repository;

import X.C028C;
import X.C1394680mHv;
import X.C2314681FcF;
import X.C2314831FcU;
import X.C2314861FcX;
import X.C2314871FcY;
import X.C2314881FcZ;
import X.C2314921Fcd;
import X.C2315081Fct;
import X.C2315271FdC;
import X.C2315471FdW;
import X.C2315481FdX;
import X.C2315741Fdx;
import X.C2316561FfH;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import X.InterfaceC2316841Ffj;
import bytekn.foundation.task.TaskStrategyType;
import bytekn.foundation.utils.Transmitter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.task.algorithm.FetchModelTask;
import com.ss.ugc.effectplatform.util.PlatformType;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AlgorithmRepository {
    public static AlgorithmRepository LJI;
    public final EffectConfig LIZ;
    public final ModelConfigArbiter LIZIZ;
    public C2314861FcX LIZJ;
    public final C2314921Fcd LIZLLL;
    public final C2315271FdC LJ;
    public C2314881FcZ LJFF;

    public final C2314861FcX LIZLLL() {
        C2314861FcX c2314861FcX = this.LIZJ;
        if (c2314861FcX == null) {
            C2314861FcX c2314861FcX2 = new C2314861FcX(this.LIZ, this.LIZIZ, this.LJ, this.LIZLLL);
            this.LIZJ = c2314861FcX2;
            return c2314861FcX2;
        }
        return c2314861FcX;
    }

    public final C2314881FcZ LJ() {
        C2314881FcZ c2314881FcZ = this.LJFF;
        if (c2314881FcZ == null) {
            C2314921Fcd c2314921Fcd = this.LIZLLL;
            C2315271FdC c2315271FdC = this.LJ;
            this.LIZ.getClass();
            C2314881FcZ c2314881FcZ2 = new C2314881FcZ(c2314921Fcd, c2315271FdC, null);
            this.LJFF = c2314881FcZ2;
            return c2314881FcZ2;
        }
        return c2314881FcZ;
    }

    public final void LJFF(long j) {
        this.LIZLLL.LIZLLL(j, new ALambdaS986S0100000_50(this, 20));
    }

    public final boolean LIZIZ(String str) {
        boolean zIsResourceAvailable = LJ().isResourceAvailable(str);
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.rep.AlgorithmRepository", "checkModelReadyLocal", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!C2314861FcX.LIZ(LIZLLL(), new String[]{str}).isEmpty()) {
            return false;
        }
        return zIsResourceAvailable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AlgorithmRepository(EffectConfig effectConfig) {
        this.LIZ = effectConfig;
        C2315271FdC c2315271FdC = new C2315271FdC(effectConfig.LJJIJIIJI, effectConfig.LJJIJIL, effectConfig.LJJLIIIIJ);
        this.LJ = c2315271FdC;
        ModelConfigArbiter.Companion.getClass();
        this.LIZIZ = ModelConfigArbiter.Companion.LIZIZ(effectConfig);
        InterfaceC2315181Fd3 interfaceC2315181Fd3LIZ = C2315471FdW.LIZ(effectConfig.LJJIJLIJ);
        if (interfaceC2315181Fd3LIZ != null && (interfaceC2315181Fd3LIZ instanceof C2314921Fcd)) {
            this.LIZLLL = (C2314921Fcd) interfaceC2315181Fd3LIZ;
        } else {
            C2314921Fcd c2314921Fcd = new C2314921Fcd(effectConfig, effectConfig.LJJIJLIJ, effectConfig.LJIIJ, effectConfig.LJJJJ.hashCode(), c2315271FdC);
            this.LIZLLL = c2314921Fcd;
            String dirPath = effectConfig.LJJIJLIJ;
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            C2315471FdW.LIZ.put(dirPath, c2314921Fcd);
        }
        if (effectConfig.LJJJJZ) {
            Object[] objArr = 0 == true ? 1 : 0;
            FetchModelTask fetchModelTask = new FetchModelTask(effectConfig, null, c2315271FdC, this.LIZLLL, objArr, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2016);
            C2316561FfH c2316561FfH = effectConfig.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(fetchModelTask);
            }
        }
    }

    public final boolean LIZ(Effect effect) {
        boolean value;
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (C1394680mHv.LIZIZ(effect)) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decrypt error effect: ");
            sb.append(effect.getEffect_id());
            sb.append(", name: ");
            sb.append(effect.getName());
            sb.append(", requirements_sec: ");
            sb.append(effect.getRequirements_sec());
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("AlgorithmRepository", strRelease, null);
            return false;
        }
        EffectConfig effectConfig = this.LIZ;
        String[] strArrLIZ = C1394680mHv.LIZ(effect, effectConfig.LJIJJLI, effectConfig.LJJIJIIJI);
        if (strArrLIZ != null && strArrLIZ.length != 0) {
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[模型][检查][EffectId: ");
            sb2.append(effect.getEffect_id());
            sb2.append("][Name: ");
            sb2.append(effect.getName());
            sb2.append("][依赖: ");
            sb2.append(ArraysKt___ArraysKt.toList(strArrLIZ));
            sb2.append(']');
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZ("JKL", strRelease2);
            this.LIZLLL.LJI();
            Iterator it = ArrayIteratorKt.iterator(strArrLIZ);
            while (it.hasNext()) {
                String str = (String) it.next();
                EpABConfig.INSTANCE.getClass();
                if (EpABConfig.LJIIIIZZ) {
                    value = C2315081Fct.LIZLLL;
                } else {
                    value = C2315081Fct.LIZJ.getValue();
                }
                if (value) {
                    String strLIZLLL = C2314831FcU.LIZLLL(str);
                    if (this.LIZ.LJJJJZ) {
                        strLIZLLL = C028C.LIZ(strLIZLLL);
                    }
                    if (PlatformType.ANDROID != PlatformType.PC && strLIZLLL != null) {
                        C2315741Fdx c2315741Fdx = C2315081Fct.LIZ;
                        c2315741Fdx.LIZ();
                        try {
                            C2315481FdX c2315481FdX = C2315081Fct.LIZIZ.get(strLIZLLL);
                            c2315741Fdx.LIZIZ();
                            if (c2315481FdX == null) {
                                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("model: ");
                                sb3.append((Object) strLIZLLL);
                                sb3.append(" not in cache!");
                                String strRelease3 = StringBuilderCache.release(sb3);
                                c2318031Fhe3.getClass();
                                C2318031Fhe.LIZIZ("AlgorithmModelInfoMemoryCache", strRelease3, null);
                            } else {
                                C2314871FcY c2314871FcY = c2315481FdX.LIZ;
                                ModelInfo modelInfo = c2315481FdX.LIZIZ;
                                if (!Intrinsics.areEqual(c2314871FcY.LIZLLL(), modelInfo.getVersion())) {
                                    C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("model: ");
                                    sb4.append((Object) strLIZLLL);
                                    sb4.append(" version not match. local version: ");
                                    sb4.append((Object) c2314871FcY.LIZLLL());
                                    sb4.append(", server version: ");
                                    sb4.append(modelInfo.getVersion());
                                    String strRelease4 = StringBuilderCache.release(sb4);
                                    c2318031Fhe4.getClass();
                                    C2318031Fhe.LIZIZ("AlgorithmModelInfoMemoryCache", strRelease4, null);
                                } else if (c2314871FcY.LJFF) {
                                    continue;
                                } else if (c2314871FcY.LIZJ() != modelInfo.getType()) {
                                    C2318031Fhe c2318031Fhe5 = C2318031Fhe.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("model: ");
                                    sb5.append((Object) strLIZLLL);
                                    sb5.append(" size not match. local size: ");
                                    sb5.append(c2314871FcY.LIZJ());
                                    sb5.append(", server size: ");
                                    sb5.append(modelInfo.getType());
                                    String strRelease5 = StringBuilderCache.release(sb5);
                                    c2318031Fhe5.getClass();
                                    C2318031Fhe.LIZIZ("AlgorithmModelInfoMemoryCache", strRelease5, null);
                                } else if (Intrinsics.areEqual(c2314871FcY.LIZ(), C2314681FcF.LIZ(modelInfo))) {
                                    continue;
                                } else {
                                    C2318031Fhe c2318031Fhe6 = C2318031Fhe.LIZ;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("model: ");
                                    sb6.append((Object) strLIZLLL);
                                    sb6.append(" md5 not match. local md5: ");
                                    sb6.append((Object) c2314871FcY.LIZ());
                                    sb6.append(", server md5: ");
                                    sb6.append((Object) C2314681FcF.LIZ(modelInfo));
                                    String strRelease6 = StringBuilderCache.release(sb6);
                                    c2318031Fhe6.getClass();
                                    C2318031Fhe.LIZIZ("AlgorithmModelInfoMemoryCache", strRelease6, null);
                                }
                            }
                        } catch (Throwable th) {
                            c2315741Fdx.LIZIZ();
                            throw th;
                        }
                    }
                    zLIZIZ = LIZIZ(str);
                } else {
                    zLIZIZ = LIZIZ(str);
                }
                if (!zLIZIZ) {
                    return false;
                }
            }
            return true;
        }
        C2318031Fhe c2318031Fhe7 = C2318031Fhe.LIZ;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("effect: ");
        sb7.append(effect.getEffect_id());
        sb7.append(", name: ");
        sb7.append(effect.getName());
        sb7.append(" returned empty resourceNameArrayOfEffect");
        String strRelease7 = StringBuilderCache.release(sb7);
        c2318031Fhe7.getClass();
        C2318031Fhe.LIZ("AlgorithmRepository", strRelease7);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(int i, final String[] modelNames, final IEffectPlatformBaseListener<String[]> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(modelNames, "modelNames");
        EpABConfig.INSTANCE.getClass();
        final FetchModelTask fetchModelTask = new FetchModelTask(this.LIZ, this.LIZIZ, this.LJ, this.LIZLLL, modelNames, i, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1984);
        this.LIZ.LJJIIZ.LIZ(new InterfaceC2316841Ffj() { // from class: com.ss.ugc.effectplatform.repository.AlgorithmRepository$fetchResourcesWithModelNames$1
            public long LIZ;
            public long LIZIZ;
            public TaskStrategyType LIZJ;

            @Override // X.InterfaceC2316841Ffj
            public final void LIZIZ(long j) {
            }

            @Override // X.InterfaceC2316841Ffj
            public final void cancel() {
            }

            @Override // X.InterfaceC2316841Ffj
            public final String getId() {
                return "";
            }

            @Override // X.InterfaceC2316841Ffj
            public final String getTag() {
                return "fetchResourcesWithModelNames";
            }

            @Override // X.InterfaceC2316841Ffj
            public final void pause() {
            }

            @Override // X.InterfaceC2316841Ffj
            public final long getLevel() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2316841Ffj
            public final long getModifyTime() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC2316841Ffj
            public final TaskStrategyType getTaskType() {
                TaskStrategyType taskStrategyType = this.LIZJ;
                if (taskStrategyType == null) {
                    return TaskStrategyType.DOWNLOAD;
                }
                return taskStrategyType;
            }

            @Override // X.InterfaceC2316841Ffj
            public final void run() {
                try {
                    fetchModelTask.run();
                    final ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50((IEffectPlatformBaseListener) iEffectPlatformBaseListener, (IEffectPlatformBaseListener<String[]>) modelNames, (String[]) 83);
                    Transmitter.LIZ(new Runnable() { // from class: X.0Jbk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            aLambdaS575S0200000_50.invoke();
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.rep.AlgorithmRepository$fetchResourcesWithModelNames$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    final ALambdaS311S0300000_37 aLambdaS311S0300000_37 = new ALambdaS311S0300000_37((IEffectPlatformBaseListener) iEffectPlatformBaseListener, (IEffectPlatformBaseListener<String[]>) modelNames, (String[]) e, (Exception) 44);
                    Transmitter.LIZ(new Runnable() { // from class: X.0Jbk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            aLambdaS311S0300000_37.invoke();
                        }
                    });
                }
            }

            @Override // X.InterfaceC2316841Ffj
            public final void setLevel(long j) {
                this.LIZ = j;
            }

            @Override // X.InterfaceC2316841Ffj
            public final void setModifyTime(long j) {
                this.LIZIZ = j;
            }

            @Override // X.InterfaceC2316841Ffj
            public final void LIZ(TaskStrategyType value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.LIZJ = value;
            }
        });
    }
}
