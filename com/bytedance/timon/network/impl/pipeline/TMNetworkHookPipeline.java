package com.bytedance.timon.network.impl.pipeline;

import X.AbstractC1242960iLD;
import X.AbstractC1242970iLE;
import X.AbstractC1242980iLF;
import X.C1242280iK7;
import X.C1242710iKo;
import X.C1242950iLC;
import X.C1243010iLI;
import X.C1243490iM4;
import X.C21068087b;
import X.C974260bLp;
import X.InterfaceC1242740iKr;
import Y.AComparatorS80S0000000_27;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.model.CostTimeline;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class TMNetworkHookPipeline implements InterfaceC1242740iKr {
    @Override // X.InterfaceC1242740iKr
    public final boolean LJFF() {
        return !C1242950iLC.LIZJ().isEmpty();
    }

    @Override // X.InterfaceC1242740iKr
    public final void LJ(CostTimeline costTimeline) {
        if (NetworkComplianceBusinessServiceImpl.LIZ().LJIJJLI()) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS858S0100000_27(costTimeline, 117));
        }
    }

    public static boolean LJIIIIZZ(AbsNetworkHookApi absNetworkHookApi) {
        String str = "";
        if (absNetworkHookApi instanceof AbstractC1242970iLE) {
            String path = absNetworkHookApi.getPath();
            if (path == null) {
                path = "";
            }
            String host = absNetworkHookApi.getHost();
            if (host != null) {
                str = host;
            }
            return C21068087b.LIZ(path, str, absNetworkHookApi.getHeaders());
        }
        if (absNetworkHookApi instanceof AbstractC1242980iLF) {
            String path2 = absNetworkHookApi.getPath();
            if (path2 == null) {
                path2 = "";
            }
            String host2 = absNetworkHookApi.getHost();
            if (host2 != null) {
                str = host2;
            }
            return C21068087b.LIZ(path2, str, null);
        }
        return false;
    }

    @Override // X.InterfaceC1242740iKr
    public final boolean LJI(AbsNetworkHookApi absNetworkHookApi) {
        if (((!C1242950iLC.LIZ().isEmpty()) || (!C1242950iLC.LIZIZ().isEmpty())) && !LJIIIIZZ(absNetworkHookApi)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1242280iK7 LJII(com.bytedance.timon.network.hook.api.AbsNetworkHookApi r20) {
        /*
            X.0iK7 r6 = new X.0iK7
            r3 = r20
            java.lang.String r7 = r3.name()
            java.lang.String r8 = r3.getSchema()
            java.lang.String r16 = ""
            if (r8 != 0) goto L12
            r8 = r16
        L12:
            java.lang.String r9 = r3.getHost()
            if (r9 != 0) goto L1a
            r9 = r16
        L1a:
            java.lang.String r2 = r3.getPath()
            r15 = 0
            if (r2 == 0) goto Lb0
            r0 = 1
            char[] r1 = new char[r0]
            r0 = 47
            r1[r15] = r0
            java.lang.String r10 = kotlin.text.StringsKt.trimEnd(r2, r1)
            if (r10 == 0) goto Lb0
        L2e:
            boolean r1 = r3 instanceof X.InterfaceC1095720eVj
            if (r1 == 0) goto Lad
            r0 = r3
            X.0eVj r0 = (X.InterfaceC1095720eVj) r0
            java.lang.String r11 = r0.LIZ()
        L39:
            r4 = 0
            if (r1 == 0) goto Lab
            kotlin.jvm.internal.ALambdaS856S0100000_25 r12 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 79
            r12.<init>(r3, r0)
        L43:
            kotlin.jvm.internal.ALambdaS856S0100000_25 r13 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 77
            r13.<init>(r3, r0)
            kotlin.jvm.internal.ALambdaS858S0100000_27 r14 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r0 = 112(0x70, float:1.57E-43)
            r14.<init>(r3, r0)
            boolean r2 = r3 instanceof X.InterfaceC1242990iLG
            if (r2 == 0) goto L5c
            r0 = r3
            X.0iLG r0 = (X.InterfaceC1242990iLG) r0
            int r15 = r0.getStatusCode()
        L5c:
            if (r2 == 0) goto L65
            r0 = r3
            X.0iLG r0 = (X.InterfaceC1242990iLG) r0
            java.lang.String r16 = r0.getStatusMessage()
        L65:
            java.util.Map r17 = r3.getExtraParams()
            boolean r0 = r3 instanceof X.AbstractC1242980iLF
            if (r0 == 0) goto L90
            kotlin.jvm.internal.ALambdaS856S0100000_25 r1 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r5 = 78
            r1.<init>(r3, r5)
        L74:
            if (r0 == 0) goto L9d
            kotlin.jvm.internal.ALambdaS858S0100000_27 r0 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r5 = 114(0x72, float:1.6E-43)
            r0.<init>(r3, r5)
        L7d:
            if (r2 == 0) goto L86
            kotlin.jvm.internal.ALambdaS858S0100000_27 r4 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r2 = 116(0x74, float:1.63E-43)
            r4.<init>(r3, r2)
        L86:
            r19 = r1
            r20 = r4
            r18 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r6
        L90:
            boolean r1 = r3 instanceof X.AbstractC1242960iLD
            if (r1 == 0) goto L9c
            kotlin.jvm.internal.ALambdaS858S0100000_27 r1 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r5 = 113(0x71, float:1.58E-43)
            r1.<init>(r3, r5)
            goto L74
        L9c:
            r1 = r4
        L9d:
            boolean r0 = r3 instanceof X.AbstractC1242960iLD
            if (r0 == 0) goto La9
            kotlin.jvm.internal.ALambdaS858S0100000_27 r0 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r5 = 115(0x73, float:1.61E-43)
            r0.<init>(r3, r5)
            goto L7d
        La9:
            r0 = r4
            goto L7d
        Lab:
            r12 = r4
            goto L43
        Lad:
            r11 = r16
            goto L39
        Lb0:
            r10 = r16
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.impl.pipeline.TMNetworkHookPipeline.LJII(com.bytedance.timon.network.hook.api.AbsNetworkHookApi):X.0iK7");
    }

    @Override // X.InterfaceC1242740iKr
    public final void LIZJ(AbsNetworkHookApi absNetworkHookApi) {
        Object objCreateFailure;
        if (absNetworkHookApi.stage() != AbsNetworkHookApi.Stage.TRAFFIC_GUARD || !(absNetworkHookApi instanceof AbstractC1242960iLD)) {
            return;
        }
        CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "timon_");
        CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList = C1242950iLC.LIZ;
        C1242280iK7 c1242280iK7LJII = LJII(absNetworkHookApi);
        costTimeline.logCostTime("before_handleNetworkTrafficGuard", null, SystemClock.elapsedRealtimeNanos());
        List listLIZJ = C1242950iLC.LIZJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            if (!C974260bLp.LIZIZ(c1242280iK7LJII, ((INetworkComplianceApi) obj).name())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            INetworkComplianceApi iNetworkComplianceApi = (INetworkComplianceApi) it.next();
            costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
            try {
                iNetworkComplianceApi.LIZIZ(c1242280iK7LJII);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after_");
                sb.append(iNetworkComplianceApi.name());
                costTimeline.logCostTime(StringBuilderCache.release(sb), null, SystemClock.elapsedRealtimeNanos());
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.im.pip1.NetworkComplianceApiManager", "handleNetworkTrafficGuard", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("after_");
                sb2.append(iNetworkComplianceApi.name());
                sb2.append("_failure");
                costTimeline.logCostTime(StringBuilderCache.release(sb2), null, SystemClock.elapsedRealtimeNanos());
            }
        }
        LJ(costTimeline);
    }

    @Override // X.InterfaceC1242740iKr
    public final void LIZ(AbsNetworkHookApi absNetworkHookApi) {
        if (!C1242710iKo.LIZ) {
            ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Timon-");
            sb.append("Timon-net-monitor-");
            iLoggerLIZLLL.w(StringBuilderCache.release(sb), "fuse: network monitor not enabled", null);
            return;
        }
        if (LJIIIIZZ(absNetworkHookApi)) {
            return;
        }
        if (absNetworkHookApi.stage() == AbsNetworkHookApi.Stage.REQUEST_FUSE && (absNetworkHookApi instanceof AbstractC1242970iLE)) {
            CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "timon_");
            CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList = C1242950iLC.LIZ;
            C1242280iK7 c1242280iK7LJII = LJII(absNetworkHookApi);
            ALambdaS911S0100000_27 aLambdaS911S0100000_27 = new ALambdaS911S0100000_27(absNetworkHookApi, 13);
            costTimeline.logCostTime("before_handleNetworkRequestFuse", null, SystemClock.elapsedRealtimeNanos());
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(C1242950iLC.LIZ, new AComparatorS80S0000000_27(8));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                if (((INetworkComplianceApi) obj).LIZ() == INetworkComplianceApi.Type.REQUEST_FUSE) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS80S0000000_27(9));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listSortedWith2) {
                if (!C974260bLp.LIZIZ(c1242280iK7LJII, ((INetworkComplianceApi) obj2).name())) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                INetworkComplianceApi iNetworkComplianceApi = (INetworkComplianceApi) it.next();
                costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                C1243010iLI c1243010iLILIZIZ = iNetworkComplianceApi.LIZIZ(c1242280iK7LJII);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("after_");
                sb2.append(iNetworkComplianceApi.name());
                costTimeline.logCostTime(StringBuilderCache.release(sb2), null, SystemClock.elapsedRealtimeNanos());
                if (c1243010iLILIZIZ != null) {
                    aLambdaS911S0100000_27.invoke(c1243010iLILIZIZ);
                }
                costTimeline.logCostTime("after_complianceRequestInvoker", null, SystemClock.elapsedRealtimeNanos());
            }
            LJ(costTimeline);
        }
        if (absNetworkHookApi.stage() == AbsNetworkHookApi.Stage.RESPONSE_FUSE && (absNetworkHookApi instanceof AbstractC1242980iLF) && !StringsKt__StringsJVMKt.startsWith$default(absNetworkHookApi.name(), "webview", false, 2, null)) {
            CostTimeline costTimeline2 = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "timon_");
            CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList2 = C1242950iLC.LIZ;
            C1242280iK7 c1242280iK7LJII2 = LJII(absNetworkHookApi);
            ALambdaS911S0100000_27 aLambdaS911S0100000_272 = new ALambdaS911S0100000_27(absNetworkHookApi, 14);
            costTimeline2.logCostTime("before_handleNetworkResponseFuse", null, SystemClock.elapsedRealtimeNanos());
            CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList3 = C1242950iLC.LIZ;
            ArrayList arrayList3 = new ArrayList();
            Iterator<INetworkComplianceApi> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                INetworkComplianceApi next = it2.next();
                if (next.LIZ() == INetworkComplianceApi.Type.RESPONSE_FUSE) {
                    arrayList3.add(next);
                }
            }
            for (INetworkComplianceApi iNetworkComplianceApi2 : CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS80S0000000_27(14))) {
                costTimeline2.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                C1243010iLI c1243010iLILIZIZ2 = iNetworkComplianceApi2.LIZIZ(c1242280iK7LJII2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("after_");
                sb3.append(iNetworkComplianceApi2.name());
                costTimeline2.logCostTime(StringBuilderCache.release(sb3), null, SystemClock.elapsedRealtimeNanos());
                if (c1243010iLILIZIZ2 != null) {
                    aLambdaS911S0100000_272.invoke(c1243010iLILIZIZ2);
                }
                costTimeline2.logCostTime("after_complianceResponseInvoker", null, SystemClock.elapsedRealtimeNanos());
            }
            LJ(costTimeline2);
        }
    }

    @Override // X.InterfaceC1242740iKr
    public final void LIZIZ(AbsNetworkHookApi absNetworkHookApi) {
        if (!C1242710iKo.LIZ) {
            ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Timon-");
            sb.append("Timon-net-monitor-");
            iLoggerLIZLLL.w(StringBuilderCache.release(sb), "guard: network monitor not enabled", null);
            return;
        }
        if (absNetworkHookApi.stage() == AbsNetworkHookApi.Stage.REQUEST_GUARD && (absNetworkHookApi instanceof AbstractC1242970iLE)) {
            CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "timon_");
            CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList = C1242950iLC.LIZ;
            C1242280iK7 c1242280iK7LJII = LJII(absNetworkHookApi);
            costTimeline.logCostTime("before_handleNetworkRequestGuard", null, SystemClock.elapsedRealtimeNanos());
            List listLIZ = C1242950iLC.LIZ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (!C974260bLp.LIZIZ(c1242280iK7LJII, ((INetworkComplianceApi) obj).name())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                INetworkComplianceApi iNetworkComplianceApi = (INetworkComplianceApi) it.next();
                costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                iNetworkComplianceApi.LIZIZ(c1242280iK7LJII);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("after_");
                sb2.append(iNetworkComplianceApi.name());
                costTimeline.logCostTime(StringBuilderCache.release(sb2), null, SystemClock.elapsedRealtimeNanos());
            }
            LJ(costTimeline);
        }
        if (absNetworkHookApi.stage() == AbsNetworkHookApi.Stage.RESPONSE_GUARD && (absNetworkHookApi instanceof AbstractC1242980iLF) && !StringsKt__StringsJVMKt.startsWith$default(absNetworkHookApi.name(), "webview", false, 2, null)) {
            CostTimeline costTimeline2 = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "timon_");
            CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList2 = C1242950iLC.LIZ;
            C1242280iK7 c1242280iK7LJII2 = LJII(absNetworkHookApi);
            costTimeline2.logCostTime("before_handleNetworkResponseGuard", null, SystemClock.elapsedRealtimeNanos());
            for (INetworkComplianceApi iNetworkComplianceApi2 : C1242950iLC.LIZIZ()) {
                costTimeline2.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                iNetworkComplianceApi2.LIZIZ(c1242280iK7LJII2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("after_");
                sb3.append(iNetworkComplianceApi2.name());
                costTimeline2.logCostTime(StringBuilderCache.release(sb3), null, SystemClock.elapsedRealtimeNanos());
            }
            LJ(costTimeline2);
        }
    }

    @Override // X.InterfaceC1242740iKr
    public final void LIZLLL(String str, Throwable th) {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS196S1100000_20(str, th, 6));
    }
}
