package com.ss.android.ugc.aweme.ml.feature;

import X.AbstractC19939512tC;
import X.C03W1;
import X.C1277500jEv;
import X.C19929712rc;
import X.C19929912re;
import X.C19935112sU;
import X.C19940312tK;
import X.C19940412tL;
import X.C19941712tY;
import X.C19954212vZ;
import X.C20010613Bd;
import X.C595102Dq;
import X.InterfaceC19936012sd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MLDataCenterServiceImpl extends MLDataCenterService implements InterfaceC19936012sd {
    public static volatile MLDataCenterServiceImpl b;
    public boolean a;

    public static MLDataCenterServiceImpl LIZ() {
        if (b == null) {
            synchronized (MLDataCenterServiceImpl.class) {
                if (b == null) {
                    b = new MLDataCenterServiceImpl();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final void checkAndInit() {
        long jCurrentTimeMillis;
        if (this.a) {
            return;
        }
        this.a = true;
        C19941712tY c19941712tY = MLDataCenterService.Companion;
        c19941712tY.getClass();
        boolean z = MLDataCenterService.debug;
        if (z) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        C19935112sU c19935112sU = MLCommonService.Companion;
        c19935112sU.getClass();
        IMLCommonService iMLCommonService = C03W1.LIZ;
        iMLCommonService.addCommonEventListener("play_prepare", this);
        c19935112sU.getClass();
        iMLCommonService.addCommonEventListener("play_pause", this);
        c19935112sU.getClass();
        iMLCommonService.addCommonEventListener("play_call_playtime", this);
        c19941712tY.getClass();
        if (z) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAndInit cost:");
            sb.append(jCurrentTimeMillis2);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final void addSceneModelConfig(SmartServiceConfig smartServiceConfig) {
        if (smartServiceConfig == null) {
            return;
        }
        C595102Dq.LIZ().LIZJ(smartServiceConfig);
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final AbstractC19939512tC createAwemeFeatureInfo(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return new C19954212vZ(awemeId);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> fetchStrategyPortraitsForColdBoot(java.lang.String r5) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r0 = X.C106X.LIZ
            java.lang.String r3 = ""
            if (r5 == 0) goto L44
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r0 != 0) goto L44
            X.C106X.LIZ(r5)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.101u> r0 = X.C106X.LIZIZ
            java.lang.Object r0 = r0.get(r5)
            X.101u r0 = (X.C192219101u) r0
            if (r0 == 0) goto L44
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r2 = r0.LIZ
        L1b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetchStrategyPortraits strategyName: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", result: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", cacheItem:"
            r1.append(r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.101u> r0 = X.C106X.LIZIZ
            if (r5 != 0) goto L39
            r5 = r3
        L39:
            java.lang.Object r0 = r0.get(r5)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        L44:
            r2 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.MLDataCenterServiceImpl.fetchStrategyPortraitsForColdBoot(java.lang.String):java.util.concurrent.ConcurrentHashMap");
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final boolean fillFeatures(SmartServiceConfig smartServiceConfig, SmartInputData smartInputData) {
        boolean z = false;
        if (smartServiceConfig == null || smartInputData == null) {
            return false;
        }
        C595102Dq.LIZ().LIZLLL(smartServiceConfig, smartInputData);
        Map<String, Object> map = smartInputData.LIZLLL;
        if (map == null || map.isEmpty()) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final String getAdExtPortraits(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        C19929712rc.LJFF.getClass();
        C19929712rc c19929712rc = C19929712rc.LJ;
        if (c19929712rc == null) {
            c19929712rc = C19929912re.LIZ;
        }
        c19929712rc.getClass();
        return c19929712rc.LIZJ(event, str, null, c19929712rc.LIZLLL);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0626  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r20, X.C19948512ue r21) {
        /*
            Method dump skipped, instructions count: 1608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.MLDataCenterServiceImpl.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final void addVideoSpeed(final double d, final double d2, final long j) {
        C1277500jEv.b.getClass();
        if (C1277500jEv.c) {
            C20010613Bd.LIZIZ(new Runnable() { // from class: X.0jEx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1277510jEw c1277510jEw = new C1277510jEw(d, d2, j);
                    ReentrantReadWriteLock reentrantReadWriteLock = C1277510jEw.LJ;
                    reentrantReadWriteLock.writeLock().lock();
                    try {
                        LinkedList<C1277510jEw> linkedList = C1277510jEw.LJFF;
                        linkedList.addFirst(c1277510jEw);
                        if (linkedList.size() > 48) {
                            linkedList.removeLast();
                        }
                        reentrantReadWriteLock.writeLock().unlock();
                    } catch (Throwable th) {
                        C1277510jEw.LJ.writeLock().unlock();
                        throw th;
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAppLogEvent(final java.lang.String r2, final org.json.JSONObject r3, final java.lang.String r4) {
        /*
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = X.C19930212rh.LIZ
            if (r0 == 0) goto L2f
            java.util.HashMap<java.lang.String, X.12rg> r0 = X.C19930212rh.LIZIZ
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L2f
        L16:
            X.12rf r0 = new X.12rf
            r0.<init>()
            X.C19946012uF.LIZ(r0)
        L1e:
            java.util.Set<java.lang.String> r0 = X.C19946512uK.b
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L2e
            X.12uL r0 = new X.12uL
            r0.<init>(r2, r3, r4)
            X.C19946012uF.LIZ(r0)
        L2e:
            return
        L2f:
            X.12rd r0 = X.C19929712rc.LJFF
            r0.getClass()
            boolean r0 = X.C19929812rd.LIZ(r2)
            if (r0 == 0) goto L1e
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.MLDataCenterServiceImpl.onAppLogEvent(java.lang.String, org.json.JSONObject, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.feature.api.MLDataCenterService, com.ss.android.ugc.aweme.feature.api.IMLDataCenterService
    public final void updateCombineTrackInfo(String scene, FeatureCombineTypeConfig combineTypeConfig, SmartInputData smartInputData, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(combineTypeConfig, "combineTypeConfig");
        C19940312tK.b.getClass();
        C19940412tL c19940412tL = C19940312tK.c.get(scene);
        if (c19940412tL != null) {
            try {
                c19940412tL.LIZJ(combineTypeConfig, smartInputData, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.bas1.typ10", "ucom14trai", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
