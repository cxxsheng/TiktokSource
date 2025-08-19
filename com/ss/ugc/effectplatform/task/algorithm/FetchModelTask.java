package com.ss.ugc.effectplatform.task.algorithm;

import X.C028C;
import X.C1020003s3;
import X.C1385280m2l;
import X.C1793080weV;
import X.C212597181o;
import X.C2314451Fbs;
import X.C2314461Fbt;
import X.C2314491Fbw;
import X.C2314631FcA;
import X.C2314681FcF;
import X.C2314791FcQ;
import X.C2314831FcU;
import X.C2314871FcY;
import X.C2314891Fca;
import X.C2314921Fcd;
import X.C2315081Fct;
import X.C2315251FdA;
import X.C2315271FdC;
import X.C2315281FdD;
import X.C2315291FdE;
import X.C2315421FdR;
import X.C2315481FdX;
import X.C2315491FdY;
import X.C2315531Fdc;
import X.C2315731Fdw;
import X.C2315741Fdx;
import X.C2315791Fe2;
import X.C2315961FeJ;
import X.C2316001FeN;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.C437000Gy7;
import X.C444680HPb;
import X.InterfaceC2315931FeG;
import X.InterfaceC965670b7y;
import X.InterfaceExecutorC20350214dF;
import bytekn.foundation.concurrent.executor.ThreadPool;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import bytekn.foundation.io.file.FileManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.DownloadABTest;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.util.PlatformType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class FetchModelTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final ModelConfigArbiter LJIIJ;
    public final C2315271FdC LJIIJJI;
    public final C2314921Fcd LJIIL;
    public final String[] LJIILIIL;
    public final int LJIILJJIL;
    public final String LJIILL;
    public final DownloadABTest LJIILLIIL;
    public final C2315531Fdc LJIIZILJ;
    public final InterfaceExecutorC20350214dF LJIJ;
    public final Effect LJIJI;
    public final C2317631Fh0<Long> LJIJJ;
    public final C2317631Fh0<Long> LJIJJLI;
    public final C2317631Fh0<Integer> LJIL;
    public final C2317631Fh0<Integer> LJJ;
    public C2314451Fbs LJJI;
    public final C1793080weV LJJIFFI;
    public final C1793080weV LJJII;
    public final C212597181o<C2315731Fdw> LJJIII;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void cancel() {
        InterfaceC2315931FeG interfaceC2315931FeG;
        Effect effect = this.LJIJI;
        Boolean boolValueOf = null;
        boolean z = false;
        if (effect != null) {
            DownloadABTest downloadABTest = this.LJIILLIIL;
            if (downloadABTest != null) {
                if (ArraysKt___ArraysKt.contains(downloadABTest.LIZLLL, effect.getPanel()) && downloadABTest.LIZ && downloadABTest.LIZJ) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                try {
                    Iterator<C2315731Fdw> it = this.LJJIII.iterator();
                    while (it.hasNext()) {
                        C2314791FcQ c2314791FcQ = it.next().LIZIZ;
                        C2315791Fe2 c2315791Fe2 = c2314791FcQ.LJFF;
                        String requestUrl = c2314791FcQ.LJ;
                        c2315791Fe2.getClass();
                        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
                        INetworkClient iNetworkClient = c2315791Fe2.LIZ;
                        if ((iNetworkClient instanceof InterfaceC2315931FeG) && (interfaceC2315931FeG = (InterfaceC2315931FeG) iNetworkClient) != null) {
                            interfaceC2315931FeG.cancel(requestUrl);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelTask", "can1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                super.cancel();
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void pause() {
        boolean z;
        Boolean boolValueOf;
        InterfaceC2315931FeG interfaceC2315931FeG;
        C2315531Fdc c2315531Fdc;
        Effect effect = this.LJIJI;
        int i = 0;
        if (effect != null) {
            DownloadABTest downloadABTest = this.LJIILLIIL;
            if (downloadABTest == null) {
                boolValueOf = null;
            } else {
                if (ArraysKt___ArraysKt.contains(downloadABTest.LIZLLL, effect.getPanel()) && downloadABTest.LIZ && downloadABTest.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                super.pause();
                int iLIZIZ = this.LJJIFFI.LIZIZ();
                while (i < iLIZIZ) {
                    i++;
                    this.LJJII.LIZ();
                }
                if (this.LJJII.LIZIZ() == 0 && (c2315531Fdc = this.LJIIZILJ) != null) {
                    c2315531Fdc.LIZ(new ALambdaS881S0100000_50(this, 501));
                }
                try {
                    Iterator<C2315731Fdw> it = this.LJJIII.iterator();
                    while (it.hasNext()) {
                        C2315731Fdw next = it.next();
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[模型][暂停][正在下载的任务][");
                        sb.append(next.LIZ.getName());
                        sb.append("][");
                        sb.append((Object) C2314681FcF.LIZ(next.LIZ));
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("JKL", strRelease, null);
                        C2314791FcQ c2314791FcQ = next.LIZIZ;
                        C2315791Fe2 c2315791Fe2 = c2314791FcQ.LJFF;
                        String requestUrl = c2314791FcQ.LJ;
                        c2315791Fe2.getClass();
                        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
                        INetworkClient iNetworkClient = c2315791Fe2.LIZ;
                        if ((iNetworkClient instanceof InterfaceC2315931FeG) && (interfaceC2315931FeG = (InterfaceC2315931FeG) iNetworkClient) != null) {
                            interfaceC2315931FeG.pause(requestUrl);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelTask", "pau", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [V, java.lang.Integer] */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() throws Exception {
        String strLJIIIIZZ;
        boolean z = false;
        String effect_id = null;
        if (this.LJIIIZ.LJJJJZ) {
            AtomicBoolean atomicBoolean = C2315961FeJ.LIZIZ;
            if (!atomicBoolean.getValue()) {
                C2315961FeJ.LIZ.LIZ();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LJIIIZ.LJJIJLIJ);
                    FileManager.LIZ.getClass();
                    sb.append(FileManager.LJFF);
                    sb.append("model_mapping.txt");
                    String strRelease = StringBuilderCache.release(sb);
                    boolean zLIZLLL = FileManager.LIZLLL(strRelease);
                    if (zLIZLLL) {
                        atomicBoolean.setValue(zLIZLLL);
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            List<String> listLJFF = FileManager.LJFF(this.LJIIIZ.LJJIJLIJ);
                            if (listLJFF != null) {
                                for (String str : listLJFF) {
                                    String strLJI = C2315281FdD.LJI(str);
                                    if (strLJI != null && !StringsKt__StringsJVMKt.startsWith$default(strLJI, "algo_", z, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strLJI, "_model", z, 2, null) && ((strLJIIIIZZ = C2315281FdD.LJIIIIZZ(str)) == null || strLJIIIIZZ.length() != 0)) {
                                        String strLIZLLL = C2314831FcU.LIZLLL(strLJI);
                                        String strLIZ = C028C.LIZ(strLIZLLL);
                                        String strSubstring = strLJI.substring(strLIZLLL.length(), strLJI.length());
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                        Regex regex = C2315251FdA.LJIJJLI;
                                        String strLIZJ = C2315291FdE.LIZJ(Intrinsics.stringPlus(strLIZ, strSubstring));
                                        FileManager.LIZ.getClass();
                                        C2315491FdY c2315491FdYLJIIJ = FileManager.LJIIJ(str);
                                        this.LJIIL.LIZIZ(strLIZJ, c2315491FdYLJIIJ);
                                        c2315491FdYLJIIJ.close();
                                        this.LJIIL.remove(strLJI);
                                        FileManager.LJIILJJIL(str);
                                    }
                                    z = false;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelTask", "tryMappingExistFile", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[Model][Mapping][Rename][");
                            sb2.append(C444680HPb.LIZIZ(e));
                            sb2.append(']');
                            String strRelease2 = StringBuilderCache.release(sb2);
                            c2318031Fhe.getClass();
                            C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                        }
                        try {
                            FileManager.LJIJJ(FileManager.LIZ, strRelease, "MappingFile");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ta.alg.FetchModelTask", "tryMappingExistFile", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        C2315961FeJ.LIZIZ.setValue(true);
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[Model][Mapping][cost:");
                        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb3.append(']');
                        String strRelease3 = StringBuilderCache.release(sb3);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZLLL("JKL", strRelease3);
                    }
                } finally {
                }
            }
        }
        String[] strArr = this.LJIILIIL;
        DownloadABTest downloadABTest = this.LJIILLIIL;
        if (downloadABTest != null && downloadABTest.LIZ(this.LJIJI)) {
            if (strArr == null) {
                C2315531Fdc c2315531Fdc = this.LJIIZILJ;
                if (c2315531Fdc != null) {
                    c2315531Fdc.LIZ(new ALambdaS881S0100000_50(this, LivePhotoEditExperiments.DEFAULT));
                    return;
                }
                return;
            }
        } else if (strArr == null) {
            return;
        }
        C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[模型][依赖][Effect_ID:");
        Effect effect = this.LJIJI;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        }
        sb4.append((Object) effect_id);
        sb4.append("][");
        sb4.append((Object) this.LJIILL);
        sb4.append("][");
        sb4.append(C2315421FdR.LIZIZ(strArr));
        sb4.append("][数量:");
        sb4.append(strArr.length);
        sb4.append(']');
        String strRelease4 = StringBuilderCache.release(sb4);
        c2318031Fhe3.getClass();
        C2318031Fhe.LIZLLL("JKL", strRelease4);
        this.LJIL.LIZ = Integer.valueOf(strArr.length);
        DownloadABTest downloadABTest2 = this.LJIILLIIL;
        if (downloadABTest2 != null && downloadABTest2.LIZ(this.LJIJI)) {
            LJIILJJIL(strArr);
            return;
        }
        C2315961FeJ.LIZ.LIZ();
        try {
            LJIILJJIL(strArr);
        } finally {
        }
    }

    public final boolean LJIILL(String nameStr) {
        C2315271FdC c2315271FdC = this.LJIIJJI;
        c2315271FdC.getClass();
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        boolean zLIZIZ = c2315271FdC.LIZIZ(Intrinsics.stringPlus(C1385280m2l.LIZ("model"), c2315271FdC.LIZ(nameStr)));
        if (zLIZIZ) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("model: ");
            sb.append(nameStr);
            sb.append(" is built in resource");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("effect_platform", strRelease);
        }
        return zLIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [V, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v27, types: [V, java.lang.Integer] */
    public final void LJIILJJIL(String[] strArr) throws Exception {
        try {
            ArrayList arrayListLJIIIZ = LJIIIZ(this.LJIILJJIL, true, strArr);
            String effect_id = null;
            if (!arrayListLJIIIZ.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayListLJIIIZ.iterator();
                while (it.hasNext()) {
                    sb.append(Intrinsics.stringPlus(((ModelInfo) it.next()).getName(), ", "));
                }
                this.LJJ.LIZ = Integer.valueOf(arrayListLJIIIZ.size());
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[模型][需要下载][Effect_ID:");
                Effect effect = this.LJIJI;
                if (effect != null) {
                    effect_id = effect.getEffect_id();
                }
                sb2.append((Object) effect_id);
                sb2.append("][");
                sb2.append((Object) this.LJIILL);
                sb2.append("][");
                sb2.append((Object) sb);
                sb2.append("][数量:");
                sb2.append(arrayListLJIIIZ.size());
                sb2.append(']');
                String strRelease = StringBuilderCache.release(sb2);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease);
            } else {
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[模型][需要下载][Effect_ID:");
                Effect effect2 = this.LJIJI;
                if (effect2 != null) {
                    effect_id = effect2.getEffect_id();
                }
                sb3.append((Object) effect_id);
                sb3.append("][");
                sb3.append((Object) this.LJIILL);
                sb3.append("][均下载完毕][数量:");
                sb3.append(arrayListLJIIIZ.size());
                sb3.append(']');
                String strRelease2 = StringBuilderCache.release(sb3);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease2);
            }
            DownloadABTest downloadABTest = this.LJIILLIIL;
            if (downloadABTest != null && downloadABTest.LIZ(this.LJIJI)) {
                LJIILIIL(this.LJIJI, arrayListLJIIIZ);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIL(this.LJIJI, arrayListLJIIIZ);
            this.LJIJJ.LIZ = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelTask", "fetchModel", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[Model][Error]");
            sb4.append(ArraysKt___ArraysKt.toList(strArr));
            sb4.append(" exception happens!");
            String strRelease3 = StringBuilderCache.release(sb4);
            c2318031Fhe3.getClass();
            C2318031Fhe.LIZIZ("JKL", strRelease3, e);
            C2315531Fdc c2315531Fdc = this.LJIIZILJ;
            if (c2315531Fdc != null) {
                c2315531Fdc.LIZ(new ALambdaS881S0100000_50(this, 499));
            }
            Iterator it2 = ArrayIteratorKt.iterator(strArr);
            while (it2.hasNext()) {
                if (!LJIILL((String) it2.next())) {
                    throw e;
                }
            }
        }
    }

    public final void LJIILIIL(final Effect effect, ArrayList<ModelInfo> arrayList) throws NetException {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C437000Gy7.LIZ(this.LJIIIZ.LJJIJIIJI) && (!arrayList.isEmpty())) {
            C2315531Fdc c2315531Fdc = this.LJIIZILJ;
            if (c2315531Fdc != null) {
                c2315531Fdc.LIZ(new ALambdaS575S0200000_50(this, (FetchModelTask) arrayList, (ArrayList<ModelInfo>) 128));
            }
            throw new NetException(10011, "network unavailable");
        }
        if (arrayList.size() == 0) {
            C2315531Fdc c2315531Fdc2 = this.LJIIZILJ;
            if (c2315531Fdc2 != null) {
                c2315531Fdc2.LIZ(new ALambdaS881S0100000_50(this, 497));
                return;
            }
            return;
        }
        this.LJJII.LIZLLL(arrayList.size());
        InterfaceExecutorC20350214dF interfaceExecutorC20350214dFCreateFixedExecutor = this.LJIJ;
        if (interfaceExecutorC20350214dFCreateFixedExecutor == null) {
            interfaceExecutorC20350214dFCreateFixedExecutor = ThreadPool.LIZ.createFixedExecutor(5, 15000L);
        }
        C2314451Fbs c2314451Fbs = this.LJJI;
        if (c2314451Fbs != null) {
            c2314451Fbs.LIZ = null;
        }
        Iterator<ModelInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            final ModelInfo next = it.next();
            interfaceExecutorC20350214dFCreateFixedExecutor.execute(new Runnable() { // from class: com.ss.ugc.effectplatform.task.algorithm.FetchModelTask$downloadAndUpdateModelList2$3
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:105:0x03ed  */
                /* JADX WARN: Removed duplicated region for block: B:112:0x0421  */
                /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:71:0x0327 A[Catch: all -> 0x03dd, TryCatch #5 {all -> 0x03dd, blocks: (B:44:0x0199, B:46:0x01b0, B:51:0x01f5, B:52:0x023d, B:69:0x02b5, B:71:0x0327), top: B:119:0x0040 }] */
                /* JADX WARN: Removed duplicated region for block: B:73:0x032b  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x0368  */
                /* JADX WARN: Type inference failed for: r0v139, types: [V, java.lang.Long] */
                /* JADX WARN: Type inference failed for: r0v14, types: [V, java.lang.Long] */
                /* JADX WARN: Type inference failed for: r0v52, types: [V, java.lang.Long] */
                /* JADX WARN: Type inference failed for: r0v67, types: [V, java.lang.Long] */
                /* JADX WARN: Type inference failed for: r11v3, types: [V, java.lang.Long] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 1091
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.algorithm.FetchModelTask$downloadAndUpdateModelList2$3.run():void");
                }
            });
        }
    }

    public static Effect LJIJI(Effect effect, ModelInfo modelInfo) {
        if (effect != null) {
            return effect;
        }
        Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect2.setName(modelInfo.getName());
        return effect2;
    }

    public final void LJIJ(ModelInfo modelInfo, Exception exc) throws Exception {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model::");
        sb.append(modelInfo.getName());
        sb.append(",info.getVersion() = ");
        sb.append(modelInfo.getVersion());
        sb.append(", size = ");
        sb.append(modelInfo.getType());
        sb.append(" download failure");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZIZ("effect_platform", strRelease, exc);
        C2314871FcY c2314871FcYLJIIL = this.LJIIL.LJIIL(modelInfo.getName());
        if (c2314871FcYLJIIL != null) {
            String version1 = c2314871FcYLJIIL.LIZLLL();
            Intrinsics.checkNotNull(version1);
            String version2 = modelInfo.getVersion();
            Intrinsics.checkNotNullParameter(version1, "version1");
            Intrinsics.checkNotNullParameter(version2, "version2");
            if (!C1020003s3.LIZIZ(version1) && !C1020003s3.LIZIZ(version2)) {
                if (!C1020003s3.LIZ(version1, version2)) {
                    try {
                        String strSubstring = version1.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) version1, ".", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String strSubstring2 = version2.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) version1, ".", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        if (C1020003s3.LIZ(strSubstring, strSubstring2)) {
                            return;
                        } else {
                            throw exc;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.ModelNameProcessor", "isBigVersionEquals", "java/lang/Exception", ProfileManager.VERSION);
                        throw exc;
                    }
                }
                return;
            }
            throw exc;
        }
        throw exc;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1Fhe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.ss.android.ugc.effectmanager.effect.model.Effect] */
    /* JADX WARN: Type inference failed for: r5v13, types: [V, java.lang.Long] */
    public final void LJIIL(Effect effect, ArrayList<ModelInfo> arrayList) throws Throwable {
        ModelInfo modelInfo;
        Throwable th;
        Effect effect2;
        String strLIZ;
        String strRelease;
        int i = 1;
        if (!C437000Gy7.LIZ(this.LJIIIZ.LJJIJIIJI) && (!arrayList.isEmpty())) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download ");
            sb.append(CollectionsKt___CollectionsKt.toList(arrayList));
            sb.append(" failed!, network unavailable!");
            String strRelease2 = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("effect_platform", strRelease2, null);
            throw new NetException(10011, "network unavailable");
        }
        Iterator<ModelInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            ModelInfo next = it.next();
            ?? r4 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("download model: ");
            sb2.append(next.getName());
            sb2.append(", version: ");
            sb2.append(next.getVersion());
            String strRelease3 = StringBuilderCache.release(sb2);
            r4.getClass();
            C2318031Fhe.LIZ("effect_platform", strRelease3);
            C2314461Fbt.LIZ();
            boolean z = false;
            try {
                r4 = effect;
                this.LJIIIZ.getClass();
                long jLIZ = C2314461Fbt.LIZ();
                try {
                    try {
                        String strLIZ2 = C2314681FcF.LIZ(next);
                        if (strLIZ2 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            String str = this.LJIILL;
                            if (str == null) {
                                str = "";
                            }
                            sb3.append(str);
                            sb3.append(" - ");
                            sb3.append(next.getName());
                            C2314491Fbw.LIZIZ(strLIZ2, StringBuilderCache.release(sb3));
                        }
                        int i2 = this.LJIILJJIL;
                        new String[i][0] = next.getName();
                        if (!LJIIIZ(i2, false, r1).isEmpty()) {
                            long jLJIIJJI = LJIIJJI(this.LJIIIZ.LJJIJIIJIL, next);
                            if (jLJIIJJI > 0) {
                                C2317631Fh0<Long> c2317631Fh0 = this.LJIJJLI;
                                long j = 1024;
                                try {
                                    c2317631Fh0.LIZ = Long.valueOf(c2317631Fh0.LIZ.longValue() + (jLJIIJJI / j));
                                    modelInfo = next;
                                } catch (Exception e) {
                                    e = e;
                                    modelInfo = next;
                                    z = true;
                                    effect2 = r4;
                                    try {
                                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelTask", "downloadAndUpdateModelList", "java/lang/Exception", ProfileManager.VERSION);
                                        LJIILLIIL(LJIJI(effect2, modelInfo), modelInfo, e);
                                        LJIJ(modelInfo, e);
                                        if (!z && (strLIZ = C2314681FcF.LIZ(modelInfo)) != null) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            String str2 = this.LJIILL;
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            sb4.append(str2);
                                            sb4.append(" - ");
                                            sb4.append(modelInfo.getName());
                                            strRelease = StringBuilderCache.release(sb4);
                                            C2314491Fbw.LIZ(strLIZ, strRelease);
                                            i = 1;
                                        } else {
                                            i = 1;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (!z) {
                                            throw th;
                                        }
                                        String strLIZ3 = C2314681FcF.LIZ(modelInfo);
                                        if (strLIZ3 != null) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            String str3 = this.LJIILL;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            sb5.append(str3);
                                            sb5.append(" - ");
                                            sb5.append(modelInfo.getName());
                                            C2314491Fbw.LIZ(strLIZ3, StringBuilderCache.release(sb5));
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    LJIIZILJ(LJIJI(r4, next), next, jLIZ, jLJIIJJI / j);
                                } catch (Exception e2) {
                                    e = e2;
                                    z = true;
                                    effect2 = r4;
                                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelTask", "downloadAndUpdateModelList", "java/lang/Exception", ProfileManager.VERSION);
                                    LJIILLIIL(LJIJI(effect2, modelInfo), modelInfo, e);
                                    LJIJ(modelInfo, e);
                                    if (!z) {
                                    }
                                    i = 1;
                                }
                            } else {
                                modelInfo = next;
                                RuntimeException runtimeException = new RuntimeException(Intrinsics.stringPlus("download model fail, downloadFileSize = ", Long.valueOf(jLJIIJJI)));
                                LJIILLIIL(LJIJI(r4, next), next, runtimeException);
                                LJIJ(next, runtimeException);
                            }
                        } else {
                            modelInfo = next;
                            LJIIZILJ(LJIJI(r4, next), modelInfo, jLIZ, 0L);
                        }
                        strLIZ = C2314681FcF.LIZ(modelInfo);
                    } catch (Throwable th3) {
                        th = th3;
                        modelInfo = next;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
                modelInfo = next;
                effect2 = r4;
            }
            if (strLIZ != null) {
                StringBuilder sb6 = new StringBuilder();
                String str4 = this.LJIILL;
                if (str4 == null) {
                    str4 = "";
                }
                sb6.append(str4);
                sb6.append(" - ");
                sb6.append(modelInfo.getName());
                strRelease = sb6.toString();
                C2314491Fbw.LIZ(strLIZ, strRelease);
                i = 1;
            } else {
                i = 1;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0233  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIIJJI(com.ss.ugc.effectplatform.model.algorithm.FetchModelType r22, com.ss.ugc.effectplatform.model.algorithm.ModelInfo r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.algorithm.FetchModelTask.LJIIJJI(com.ss.ugc.effectplatform.model.algorithm.FetchModelType, com.ss.ugc.effectplatform.model.algorithm.ModelInfo):long");
    }

    public final ArrayList LJIIIZ(int i, boolean z, String[] strArr) {
        C2314891Fca c2314891FcaLIZ;
        ModelConfigArbiter modelConfigArbiter = this.LJIIJ;
        if (modelConfigArbiter != null && (c2314891FcaLIZ = modelConfigArbiter.LIZ(i, z)) != null) {
            return LJIIJ(i, strArr, c2314891FcaLIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model list with ");
        sb.append(i);
        sb.append(" not found!");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final void LJIILLIIL(Effect effect, ModelInfo modelInfo, Exception exc) {
        String qualifiedName;
        List<String> url_list;
        ExceptionResult exceptionResult = new ExceptionResult(exc);
        ExtendedUrlModel file_url = modelInfo.getFile_url();
        String str = null;
        if (file_url != null && (url_list = file_url.getUrl_list()) != null && (!url_list.isEmpty())) {
            str = url_list.get(0);
        }
        EffectConfig effectConfig = this.LJIIIZ;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            String name = modelInfo.getName();
            String version = modelInfo.getVersion();
            String string = this.LJIIIZ.LJJIJIIJIL.toString();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ));
            if (str == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("download_url", str);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            String message = exc.getMessage();
            if (message != null && !StringsKt__StringsKt.isBlank(message)) {
                qualifiedName = exc.getMessage();
            } else {
                qualifiedName = Reflection.getOrCreateKotlinClass(exc.getClass()).getQualifiedName();
            }
            C2314631FcA.LJIIIZ(interfaceC965670b7y, false, effectConfig, effect, name, version, string, mapMapOf, qualifiedName);
        }
        this.LJIIIZ.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v56, types: [com.ss.ugc.effectplatform.task.ModelConfigArbiter] */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.ss.ugc.effectplatform.model.algorithm.ModelInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.ss.ugc.effectplatform.task.algorithm.FetchModelTask] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.ss.ugc.effectplatform.task.algorithm.FetchModelTask] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.ss.ugc.effectplatform.model.algorithm.ModelInfo> LJIIJ(int r20, java.lang.String[] r21, X.C2314891Fca r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.algorithm.FetchModelTask.LJIIJ(int, java.lang.String[], X.1Fca):java.util.ArrayList");
    }

    public final void LJIIZILJ(Effect effect, ModelInfo modelInfo, long j, long j2) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model::");
        sb.append(modelInfo.getName());
        sb.append(",version = ");
        sb.append(modelInfo.getVersion());
        sb.append(",size = ");
        sb.append(modelInfo.getType());
        sb.append(" download success!");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("effect_platform", strRelease);
        long jLIZ = C2314461Fbt.LIZ() - j;
        EffectConfig effectConfig = this.LJIIIZ;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJIIIZ(interfaceC965670b7y, true, effectConfig, effect, modelInfo.getName(), modelInfo.getVersion(), this.LJIIIZ.LJJIJIIJIL.toString(), MapsKt__MapsKt.mapOf(TuplesKt.to("size", Long.valueOf(j2)), TuplesKt.to("duration", Long.valueOf(jLIZ))), "");
        }
        modelInfo.setTotalSize(j2 / 1024);
        this.LJIIIZ.getClass();
        if (PlatformType.ANDROID != PlatformType.PC) {
            String name = modelInfo.getName();
            String str = "";
            C2314871FcY c2314871FcYLIZ = C2316001FeN.LIZ("");
            Intrinsics.checkNotNullParameter(name, "name");
            c2314871FcYLIZ.LIZIZ = name;
            String strLIZ = C2314681FcF.LIZ(modelInfo);
            if (strLIZ != null) {
                str = strLIZ;
            }
            c2314871FcYLIZ.LIZLLL = str;
            c2314871FcYLIZ.LJ = modelInfo.getType();
            String version = modelInfo.getVersion();
            Intrinsics.checkNotNullParameter(version, "version");
            c2314871FcYLIZ.LIZJ = version;
            c2314871FcYLIZ.LJFF = false;
            C2315481FdX c2315481FdX = new C2315481FdX(c2314871FcYLIZ, modelInfo);
            C2315741Fdx c2315741Fdx = C2315081Fct.LIZ;
            c2315741Fdx.LIZ();
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("model: ");
                sb2.append(name);
                sb2.append(" write in cache!");
                C2318031Fhe.LIZ("AlgorithmModelInfoMemoryCache", StringBuilderCache.release(sb2));
                C2315081Fct.LIZIZ.put(name, c2315481FdX);
            } finally {
                c2315741Fdx.LIZIZ();
            }
        }
    }

    public /* synthetic */ FetchModelTask(EffectConfig effectConfig, ModelConfigArbiter modelConfigArbiter, C2315271FdC c2315271FdC, C2314921Fcd c2314921Fcd, String[] strArr, int i, String str, DownloadABTest downloadABTest, Effect effect, int i2) {
        this(effectConfig, modelConfigArbiter, c2315271FdC, c2314921Fcd, (i2 & 16) != 0 ? null : strArr, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? null : downloadABTest, null, null, (i2 & 1024) != 0 ? null : effect);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchModelTask(EffectConfig config, ModelConfigArbiter modelConfigArbiter, C2315271FdC buildInAssetsManager, C2314921Fcd algorithmModelCache, String[] strArr, int i, String str, DownloadABTest downloadABTest, C2315531Fdc c2315531Fdc, InterfaceExecutorC20350214dF interfaceExecutorC20350214dF, Effect effect) {
        super(str, config.LJJJ);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(buildInAssetsManager, "buildInAssetsManager");
        Intrinsics.checkNotNullParameter(algorithmModelCache, "algorithmModelCache");
        this.LJIIIZ = config;
        this.LJIIJ = modelConfigArbiter;
        this.LJIIJJI = buildInAssetsManager;
        this.LJIIL = algorithmModelCache;
        this.LJIILIIL = strArr;
        this.LJIILJJIL = i;
        this.LJIILL = str;
        this.LJIILLIIL = downloadABTest;
        this.LJIIZILJ = c2315531Fdc;
        this.LJIJ = interfaceExecutorC20350214dF;
        this.LJIJI = effect;
        this.LJIJJ = new C2317631Fh0<>(0L);
        this.LJIJJLI = new C2317631Fh0<>(0L);
        this.LJIL = new C2317631Fh0<>(0);
        this.LJJ = new C2317631Fh0<>(0);
        this.LJJIFFI = new C1793080weV(0);
        this.LJJII = new C1793080weV(0);
        this.LJJIII = new C212597181o<>(true);
    }
}
