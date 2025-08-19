package com.bytedance.locallife.host;

import X.C16P4;
import X.InterfaceC1902810zVU;
import X.InterfaceC1905610za0;
import X.InterfaceC1908010zds;
import X.InterfaceC1908760zf5;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.jato.Jato;
import com.bytedance.locallife.dito.host.perf.PerfStandard;
import com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager;
import com.bytedance.locallife.host.tempo2.preload.TempoPreloadHelper;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.poi.common.optimization.PageEnum;
import com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LifeHostPerfService implements ILifeHostPerfService {
    @Override // com.bytedance.locallife.host.ILifeHostPerfService
    public C16P4 getLifeCacheOptService() {
        return new C16P4() { // from class: X.13Ib
            @Override // X.C16P4
            public final boolean LIZ() {
                if (C13IZ.LIZ != null) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostPerfService
    public InterfaceC1908010zds getLifeJatoOptService() {
        return new InterfaceC1908010zds() { // from class: X.0zs4
            @Override // X.InterfaceC1908010zds
            public final void LIZ() {
                C1916840zs7.LIZ();
            }

            @Override // X.InterfaceC1908010zds
            public final void LJFF() {
                C1916840zs7.LIZIZ();
            }

            @Override // X.InterfaceC1908010zds
            public final void LJI() {
                C1917040zsR.LIZ();
            }

            @Override // X.InterfaceC1908010zds
            public final void LIZIZ() {
                C1916850zs8.LIZ("GCBLOCK_POIDETAIL_TAG");
            }

            @Override // X.InterfaceC1908010zds
            public final void LJ() {
                C1917110zsY.LIZ();
                Jato.requestBlockGc(2000L);
            }

            @Override // X.InterfaceC1908010zds
            public final void LIZJ(long j) {
                C1917040zsR.LIZIZ(j);
            }

            @Override // X.InterfaceC1908010zds
            public final void LIZLLL(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C1916850zs8.LIZIZ(scene);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostPerfService
    public InterfaceC1908760zf5 getLifeLynxOptService() {
        return new InterfaceC1908760zf5() { // from class: X.0zgT
            @Override // X.InterfaceC1908760zf5
            public final boolean LIZIZ() {
                PoiSetting poiSettingLIZ = C16KL.LIZ();
                if (poiSettingLIZ == null || (poiSettingLIZ.LJIIZILJ() & 64) == 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1908760zf5
            public final boolean LIZ(PoiBundle poiBundle) {
                int i = C1903680zWt.LIZ;
                return PoiPreloadManager.LJIIJJI().LIZ(poiBundle);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostPerfService
    public InterfaceC1905610za0 getLifePerformanceService() {
        return new InterfaceC1905610za0() { // from class: X.16WW
            @Override // X.InterfaceC1905610za0
            public final Intent LIZIZ() {
                return PermissionKeeperBusinessService.LIZ().LIZIZ();
            }

            @Override // X.InterfaceC1905610za0
            public final List<String> LJII() {
                C14VF.LIZ.getClass();
                String[] strArrLIZ = C14VF.LIZ();
                if (strArrLIZ != null) {
                    return ArraysKt___ArraysJvmKt.asList(strArrLIZ);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
            @Override // X.InterfaceC1905610za0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZLLL() {
                /*
                    r9 = this;
                    java.lang.String r7 = "poi_lynx_preload"
                    kotlin.Lazy r1 = com.ss.android.ugc.aweme.experiment.PoiPythiaPerfMarkExperiment.LIZLLL
                    java.lang.Object r0 = r1.getValue()
                    X.0zxI r0 = (X.C1920050zxI) r0
                    java.lang.Integer r0 = r0.LIZ()
                    r8 = 0
                    if (r0 == 0) goto Lab
                    int r0 = r0.intValue()
                    r5 = 1
                    if (r0 != r5) goto Lab
                    java.lang.Object r0 = r1.getValue()
                    X.0zxI r0 = (X.C1920050zxI) r0
                    java.util.Map r0 = r0.LIZIZ()
                    if (r0 == 0) goto Lab
                    java.lang.Object r4 = r0.get(r7)
                    X.0zxJ r4 = (X.C1920060zxJ) r4
                    if (r4 == 0) goto Lab
                    boolean r0 = com.ss.android.ugc.aweme.experiment.PoiPythiaPerfMarkExperiment.LIZIZ
                    if (r0 != 0) goto L39
                    com.ss.android.ugc.aweme.experiment.PoiPythiaPerfMarkExperiment.LIZIZ = r5
                    android.app.Application r0 = com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil.LIZ()
                    X.C199997136y.LIZJ(r0)
                L39:
                    X.0jHR r0 = X.AnonymousClass1373.LIZ()
                    r1 = 0
                    if (r0 == 0) goto La8
                    X.0bhT r0 = (X.C987680bhT) r0
                    X.0cMX r0 = r0.LIZ
                    if (r0 == 0) goto La8
                    float r6 = r0.LIZJ()
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    if (r0 <= 0) goto La9
                    r0 = 1120403456(0x42c80000, float:100.0)
                    int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                    if (r0 >= 0) goto La9
                    int r0 = r4.LIZ()
                    float r0 = (float) r0
                    int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                    if (r0 > 0) goto La9
                    r3 = 1
                L5e:
                    java.util.HashSet<java.lang.String> r1 = com.ss.android.ugc.aweme.experiment.PoiPythiaPerfMarkExperiment.LIZ
                    boolean r0 = r1.contains(r7)
                    if (r0 != 0) goto La7
                    r1.add(r7)
                    r0 = 4
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    java.lang.String r0 = "scene_name"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
                    r2[r8] = r0
                    java.lang.String r1 = "instant_value"
                    java.lang.String r0 = java.lang.String.valueOf(r6)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    r2[r5] = r0
                    int r0 = r4.LIZ()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "threshold_value"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 2
                    r2[r0] = r1
                    java.lang.String r1 = "result"
                    java.lang.String r0 = java.lang.String.valueOf(r3)
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 3
                    r2[r0] = r1
                    java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
                    java.lang.String r0 = "local_life_pythia_perf_mark"
                    X.C1002310c54.LIZJ(r0, r1)
                La7:
                    return r3
                La8:
                    r6 = 0
                La9:
                    r3 = 0
                    goto L5e
                Lab:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16WW.LIZLLL():boolean");
            }

            @Override // X.InterfaceC1905610za0
            public final void LJ(List templates) {
                Intrinsics.checkNotNullParameter(templates, "templates");
                C1917100zsX.LIZIZ("jsb", templates);
            }

            @Override // X.InterfaceC1905610za0
            public final int LJFF(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C464000I1j.LIZ(context);
            }

            @Override // X.InterfaceC1905610za0
            public final void LJI(List templates) {
                Intrinsics.checkNotNullParameter(templates, "templates");
                C1917100zsX.LIZJ("jsb", templates);
            }

            @Override // X.InterfaceC1905610za0
            public final int LIZJ(PerfStandard standard) {
                Intrinsics.checkNotNullParameter(standard, "standard");
                int i = C1905600zZz.LIZ[standard.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return 2;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return 0;
            }

            @Override // X.InterfaceC1905610za0
            public final void LJIIIIZZ(String str, List list, final C20829916Wg callBack) {
                ArrayList arrayList;
                Object objValueOf;
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                C16PH c16ph = new C16PH() { // from class: X.16WX
                    @Override // X.C16PH
                    public final void LIZ(WholeProcessOptimizationWrapper.Code code, String msg) {
                        Intrinsics.checkNotNullParameter(code, "code");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        int value = code.getValue();
                        if (value == WholeProcessOptimizationWrapper.Code.SUCCESS.getValue()) {
                            callBack.onSuccess(msg);
                        } else {
                            if (value != WholeProcessOptimizationWrapper.Code.FAILURE.getValue()) {
                                return;
                            }
                            callBack.onFailure(code.getValue(), msg);
                        }
                    }
                };
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C781510UeQ c781510UeQ = (C781510UeQ) it.next();
                        WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper = WholeProcessOptimizationWrapper.LIZ;
                        PageEnum pageEnumLIZLLL = WholeProcessOptimizationWrapper.LIZLLL(c781510UeQ.LIZ, c16ph);
                        if (pageEnumLIZLLL != null) {
                            List<String> list2 = c781510UeQ.LIZJ;
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            for (Object obj : list2) {
                                if (Intrinsics.areEqual(obj, "predownload")) {
                                    WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper2 = WholeProcessOptimizationWrapper.LIZ;
                                    objValueOf = Boolean.valueOf(hashSet.addAll(WholeProcessOptimizationWrapper.LIZIZ(str, pageEnumLIZLLL, c781510UeQ.LIZIZ, c16ph)));
                                } else if (Intrinsics.areEqual(obj, "preload")) {
                                    WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper3 = WholeProcessOptimizationWrapper.LIZ;
                                    objValueOf = Boolean.valueOf(hashSet2.addAll(WholeProcessOptimizationWrapper.LIZIZ(str, pageEnumLIZLLL, c781510UeQ.LIZIZ, c16ph)));
                                } else {
                                    objValueOf = Unit.INSTANCE;
                                }
                                arrayList.add(objValueOf);
                            }
                        } else {
                            arrayList = null;
                        }
                        arrayList2.add(arrayList);
                    }
                }
                if (!hashSet2.isEmpty()) {
                    TransmitHandler transmitHandler = C1917100zsX.LIZ;
                    C1917100zsX.LIZJ("jsb", CollectionsKt___CollectionsKt.toList(hashSet2));
                    c16ph.LIZ(WholeProcessOptimizationWrapper.Code.SUCCESS, "preload执行成功");
                }
                if (!hashSet.isEmpty()) {
                    TransmitHandler transmitHandler2 = C1917100zsX.LIZ;
                    C1917100zsX.LIZIZ("jsb", CollectionsKt___CollectionsKt.toList(hashSet));
                    c16ph.LIZ(WholeProcessOptimizationWrapper.Code.SUCCESS, "preDownload执行成功");
                }
            }

            @Override // X.InterfaceC1905610za0
            public final void LIZ(long j, boolean z, boolean z2, boolean z3) {
                C1917100zsX.LIZ(j, z3, z, z2);
            }
        };
    }

    @Override // com.bytedance.locallife.host.ILifeHostPerfService
    public InterfaceC1902810zVU getLifeTempoOptService() {
        return new InterfaceC1902810zVU() { // from class: X.0yfS
            public static final Map<String, TempoEngine> LIZIZ = new LinkedHashMap();

            @Override // X.InterfaceC1902810zVU
            public final Object LIZ(FragmentActivity fragmentActivity) {
                if (fragmentActivity == null) {
                    return null;
                }
                return LIZIZ.remove(String.valueOf(fragmentActivity.hashCode()));
            }

            @Override // X.InterfaceC1902810zVU
            public final boolean LIZLLL(Context context) {
                if (context == null) {
                    return false;
                }
                return LIZIZ.containsKey(String.valueOf(context.hashCode()));
            }

            @Override // X.InterfaceC1902810zVU
            public final void LJ(FragmentActivity context) {
                Intrinsics.checkNotNullParameter(context, "context");
                Map<String, TempoEngine> map = LIZIZ;
                TempoEngine tempoEngine = (TempoEngine) ((LinkedHashMap) map).get(String.valueOf(context.hashCode()));
                if (tempoEngine != null) {
                    tempoEngine.LJ();
                }
                map.remove(String.valueOf(context.hashCode()));
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[PHI: r1
              0x0011: PHI (r1v6 java.lang.String) = (r1v0 java.lang.String), (r1v7 java.lang.String) binds: [B:7:0x000b, B:9:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
              0x000d: PHI (r1v7 java.lang.String) = (r1v0 java.lang.String), (r1v8 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r1v5, types: [X.0yed] */
            @Override // X.InterfaceC1902810zVU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(com.ss.android.ugc.aweme.poi.model.PoiBundle r9) {
                /*
                    r8 = this;
                    kotlin.Lazy r0 = com.bytedance.locallife.host.tempo2.POITempo2Config.LIZ
                    java.lang.String r7 = ""
                    if (r9 == 0) goto La
                    java.lang.String r1 = r9.bizCode
                    if (r1 != 0) goto Ld
                La:
                    r1 = r7
                    if (r9 == 0) goto L11
                Ld:
                    java.lang.String r0 = r9.backendType
                    if (r0 != 0) goto L12
                L11:
                    r0 = r7
                L12:
                    java.util.List r0 = com.bytedance.locallife.host.tempo2.POITempo2Config.LIZJ(r1, r0)
                    if (r0 == 0) goto L56
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    java.util.Iterator r6 = r0.iterator()
                L1e:
                    boolean r0 = r6.hasNext()
                    if (r0 == 0) goto L56
                    java.lang.Object r1 = r6.next()
                    X.0yfT r1 = (X.C1870560yfT) r1
                    r5 = 0
                    if (r1 == 0) goto L1e
                    java.lang.String r4 = r1.LIZJ()
                    java.lang.String r0 = r1.LIZIZ()
                    java.lang.String r3 = r1.LIZ()
                    if (r3 != 0) goto L3c
                    r3 = r7
                L3c:
                    if (r4 == 0) goto L1e
                    if (r0 == 0) goto L1e
                    X.0yem r1 = X.C1870130yem.LIZ
                    java.lang.String r0 = "tempoLazyInit"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    X.0ydh r2 = new X.0ydh
                    r2.<init>(r4)
                    X.0yed r1 = new X.0yed
                    r1.<init>(r3)
                    r0 = 2
                    com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController.LJ(r2, r5, r1, r0)
                    goto L1e
                L56:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1870550yfS.LIZJ(com.ss.android.ugc.aweme.poi.model.PoiBundle):void");
            }

            @Override // X.InterfaceC1902810zVU
            public final boolean LIZIZ(Context context, String url, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(url, "url");
                if (context == null) {
                    return false;
                }
                Map<String, TempoEngine> map2 = LIZIZ;
                if (!map2.containsKey(String.valueOf(context.hashCode()))) {
                    String strValueOf = String.valueOf(context.hashCode());
                    C1871120ygN c1871120ygN = new C1871120ygN(context, false, 2);
                    C1871120ygN engine = TempoPreloadHelper.LIZ();
                    Intrinsics.checkNotNullParameter(engine, "engine");
                    if (!Intrinsics.areEqual(c1871120ygN, engine)) {
                        c1871120ygN.LIZ = engine.LIZIZ;
                    }
                    map2.put(strValueOf, c1871120ygN);
                }
                TempoEngine tempoEngine = (TempoEngine) ((LinkedHashMap) map2).get(String.valueOf(context.hashCode()));
                if (tempoEngine == null) {
                    return false;
                }
                TempoEngine.LJII(tempoEngine, context, url, map, null, 48);
                return true;
            }
        };
    }
}
