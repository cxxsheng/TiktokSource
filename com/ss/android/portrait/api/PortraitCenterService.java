package com.ss.android.portrait.api;

import X.AbstractC19909312oK;
import X.C1760160vnP;
import X.C1760580vo5;
import X.C19908812oF;
import X.C19928812rT;
import X.C19929112rW;
import X.C19929612rb;
import X.C19929712rc;
import X.C19929912re;
import X.C19930412rj;
import X.C19930712rm;
import X.C19930912ro;
import X.C19932612s5;
import X.C19932912s8;
import X.InterfaceC19929512ra;
import X.InterfaceC997203oN;
import Y.ACallableS427S0100000_40;
import Y.AContinuationS319S0200000_40;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.config.PortraitCenterConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PortraitCenterService {
    public static boolean LJIIIZ;
    public static final C19929112rW LJIIJ = new C19929112rW();
    public boolean LIZ;
    public boolean LIZIZ;
    public final ArrayList<AbstractC19909312oK> LIZJ = new ArrayList<>();
    public final ReentrantReadWriteLock LIZLLL = new ReentrantReadWriteLock();
    public final ArrayList<InterfaceC997203oN> LJ = new ArrayList<>();
    public final ReentrantReadWriteLock LJFF = new ReentrantReadWriteLock();
    public final ConcurrentHashMap<String, List<String>> LJI = new ConcurrentHashMap<>();
    public final C19928812rT LJII = new Object() { // from class: X.12rT
    };
    public boolean LJIIIIZZ;

    @JvmStatic
    public static final PortraitCenterService LJIIJJI() {
        LJIIJ.getClass();
        return C19929112rW.LIZ();
    }

    @Deprecated(message = "use getStrategyPortraits")
    public final ConcurrentHashMap<String, String> LJ() {
        if (C19908812oF.LIZ) {
            System.currentTimeMillis();
        }
        ConcurrentHashMap concurrentHashMapLJIIL = null;
        if (!this.LIZJ.isEmpty()) {
            this.LIZLLL.readLock().lock();
            try {
                Iterator<AbstractC19909312oK> it = this.LIZJ.iterator();
                while (it.hasNext()) {
                    concurrentHashMapLJIIL = LJIIL(it.next().LJ(), concurrentHashMapLJIIL);
                }
            } finally {
                this.LIZLLL.readLock().unlock();
            }
        }
        return LJIIL(C19930712rm.LIZ().LJ(), LJIIL(C19932612s5.LIZ().LJ(), concurrentHashMapLJIIL));
    }

    @Deprecated(message = "use getStrategyPortraits")
    public final String LIZJ(String str) {
        C1760580vo5 c1760580vo5LJFF = LJFF(PortraitType.USER, "default", str, null);
        if (c1760580vo5LJFF == null) {
            return null;
        }
        return c1760580vo5LJFF.LIZIZ();
    }

    @Deprecated(message = "use getStrategyPortraits")
    public final ConcurrentHashMap<String, String> LIZIZ(String str) {
        List<String> list;
        ConcurrentHashMap<String, String> concurrentHashMap = null;
        if (str != null && (list = this.LJI.get(str)) != null) {
            for (String str2 : list) {
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                }
                String strLIZJ = LIZJ(str2);
                if (strLIZJ != null) {
                    concurrentHashMap.put(str2, strLIZJ);
                }
            }
        }
        return concurrentHashMap;
    }

    public final ConcurrentHashMap<String, String> LJIIIZ(String str) {
        String strLIZIZ;
        ConcurrentHashMap<String, C1760580vo5> concurrentHashMapLJIIJ = LJIIJ(str, PortraitType.USER, null);
        if (concurrentHashMapLJIIJ == null) {
            return null;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        for (Map.Entry<String, C1760580vo5> entry : concurrentHashMapLJIIJ.entrySet()) {
            C1760580vo5 value = entry.getValue();
            if (value != null && (strLIZIZ = value.LIZIZ()) != null) {
                concurrentHashMap.put(entry.getKey(), strLIZIZ);
            }
        }
        return concurrentHashMap;
    }

    public final void LJIILIIL(AbstractC19909312oK abstractC19909312oK) {
        if (abstractC19909312oK != null) {
            this.LIZLLL.writeLock().lock();
            try {
                if (!this.LIZJ.contains(abstractC19909312oK)) {
                    this.LIZJ.add(abstractC19909312oK);
                }
                this.LIZLLL.writeLock().unlock();
                Task.callInBackground(new ACallableS427S0100000_40(abstractC19909312oK, 0));
            } catch (Throwable th) {
                this.LIZLLL.writeLock().unlock();
                throw th;
            }
        }
    }

    public final void LJIILJJIL(PortraitCenterConfig portraitCenterConfig) {
        if (this.LJIIIIZZ) {
            return;
        }
        try {
            this.LJIIIIZZ = true;
            InterfaceC19929512ra interfaceC19929512raLIZ = C19932912s8.LIZ();
            if (interfaceC19929512raLIZ != null) {
                ArrayList<AbstractC19909312oK> arrayListLIZ = interfaceC19929512raLIZ.LIZ();
                if (arrayListLIZ != null) {
                    Iterator<AbstractC19909312oK> it = arrayListLIZ.iterator();
                    while (it.hasNext()) {
                        LJIILIIL(it.next());
                    }
                }
                C19930412rj c19930412rj = new C19930412rj();
                c19930412rj.LIZ = portraitCenterConfig.getRuleConfigEnable();
                c19930412rj.LIZIZ = portraitCenterConfig.getReportEnable();
                c19930412rj.LIZJ = portraitCenterConfig.getReportUserRate();
                C19930912ro.LIZ(c19930412rj);
                C19929712rc.LJFF.getClass();
                C19929712rc c19929712rc = C19929712rc.LJ;
                if (c19929712rc == null) {
                    c19929712rc = C19929912re.LIZ;
                }
                c19929712rc.LIZIZ();
                C19929612rb.LIZ();
                C19930712rm.LIZ().LJFF();
                C19932612s5.LIZ().LJFF();
                Task<Void> taskDelay = Task.delay(portraitCenterConfig.getRequestDelayMS());
                AContinuationS319S0200000_40 aContinuationS319S0200000_40 = new AContinuationS319S0200000_40(this, interfaceC19929512raLIZ, 0);
                ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                taskDelay.continueWith(aContinuationS319S0200000_40, executorService);
                long reportDelayMS = portraitCenterConfig.getReportDelayMS();
                if (portraitCenterConfig.getReportEnable()) {
                    Task.delay(reportDelayMS).continueWith(new Continuation<Void, Object>() { // from class: X.0HF4
                        @Override // bolts.Continuation
                        public final Object then(Task<Void> task) {
                            try {
                                C19930912ro.LIZIZ();
                                return Unit.INSTANCE;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.por.api.PortraitCenterService$runInitInner$2", "the2", "java/lang/Exception", ProfileManager.VERSION);
                                return 0;
                            }
                        }
                    }, executorService);
                }
                interfaceC19929512raLIZ.LJFF();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.por.api.PortraitCenterService", "runInitInner", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final String LJI(String str, String str2) {
        C1760580vo5 c1760580vo5LJFF = LJFF(PortraitType.USER, str, str2, null);
        if (c1760580vo5LJFF == null) {
            return null;
        }
        return c1760580vo5LJFF.LIZIZ();
    }

    @Deprecated(message = "use getStrategyPortraitAsInt")
    public final int getPortraitAsInt(String str, int i) {
        return LJIIIIZZ(this, "default", str, i, PortraitType.USER, 16);
    }

    @Deprecated(message = "only use in Deprecated method")
    public static ConcurrentHashMap LJIIL(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        if (concurrentHashMap != null && (!concurrentHashMap.isEmpty())) {
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap();
            }
            concurrentHashMap2.putAll(concurrentHashMap);
        }
        return concurrentHashMap2;
    }

    public final boolean LIZ(String str, PortraitType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.LIZ && str != null) {
            if (C19930712rm.LIZ().LIZ(str, type)) {
                return true;
            }
            if (!this.LIZJ.isEmpty()) {
                this.LIZLLL.readLock().lock();
                try {
                    Iterator<AbstractC19909312oK> it = this.LIZJ.iterator();
                    while (it.hasNext()) {
                        if (it.next().LIZ(str, type)) {
                            return true;
                        }
                    }
                } finally {
                    this.LIZLLL.readLock().unlock();
                }
            }
        }
        return false;
    }

    public final ConcurrentHashMap<String, C1760580vo5> LJIIJ(String str, PortraitType type, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap<String, C1760580vo5> concurrentHashMap = null;
        if (!this.LIZ) {
            return null;
        }
        if (C19908812oF.LIZ) {
            System.currentTimeMillis();
        }
        if (str != null) {
            HashSet hashSetLJIIIIZZ = C19930912ro.LJIIIIZZ(str, type);
            if (hashSetLJIIIIZZ != null) {
                Iterator it = hashSetLJIIIIZZ.iterator();
                while (it.hasNext()) {
                    String key = (String) it.next();
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap<>();
                    }
                    C1760580vo5 c1760580vo5LIZLLL = LIZLLL(type, key, str, jSONObject);
                    if (c1760580vo5LIZLLL != null) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        concurrentHashMap.put(key, c1760580vo5LIZLLL);
                    }
                }
            }
            C19930912ro.LJFF(str);
        }
        return concurrentHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1760580vo5 LJFF(com.ss.android.portrait.api.PortraitType r5, java.lang.String r6, java.lang.String r7, org.json.JSONObject r8) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r4.LIZ
            r3 = 0
            if (r0 != 0) goto Lb
            return r3
        Lb:
            if (r6 == 0) goto L4d
            if (r7 == 0) goto L4d
            X.C19930912ro.LIZJ()
            X.12rj r0 = X.C19930912ro.LIZIZ
            boolean r1 = r0.LIZ
            r0 = 1
            if (r1 == 0) goto L44
            java.util.HashMap<java.lang.String, java.util.HashSet<java.lang.String>> r1 = X.C19930912ro.LIZJ
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L44
            boolean r1 = X.C19930912ro.LJI(r6)
            if (r1 != 0) goto L44
            int[] r2 = X.C19930512rk.LIZIZ
            int r1 = r5.ordinal()
            r1 = r2[r1]
            if (r1 == r0) goto L5d
            r0 = 2
            if (r1 == r0) goto L4e
            java.util.HashMap<java.lang.String, java.util.HashSet<java.lang.String>> r0 = X.C19930912ro.LIZJ
            java.lang.Object r0 = r0.get(r6)
            java.util.HashSet r0 = (java.util.HashSet) r0
            if (r0 == 0) goto L6c
            boolean r0 = r0.contains(r7)
        L44:
            if (r0 == 0) goto L4d
            X.0vo5 r3 = r4.LIZLLL(r5, r7, r6, r8)
            X.C19930912ro.LJFF(r6)
        L4d:
            return r3
        L4e:
            java.util.HashMap<java.lang.String, java.util.HashSet<java.lang.String>> r0 = X.C19930912ro.LJ
            java.lang.Object r0 = r0.get(r6)
            java.util.HashSet r0 = (java.util.HashSet) r0
            if (r0 == 0) goto L6c
            boolean r0 = r0.contains(r7)
            goto L44
        L5d:
            java.util.HashMap<java.lang.String, java.util.HashSet<java.lang.String>> r0 = X.C19930912ro.LIZLLL
            java.lang.Object r0 = r0.get(r6)
            java.util.HashSet r0 = (java.util.HashSet) r0
            if (r0 == 0) goto L6c
            boolean r0 = r0.contains(r7)
            goto L44
        L6c:
            r0 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.portrait.api.PortraitCenterService.LJFF(com.ss.android.portrait.api.PortraitType, java.lang.String, java.lang.String, org.json.JSONObject):X.0vo5");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        r4 = r1.LIZJ(r6, r7, r8, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1760580vo5 LIZLLL(com.ss.android.portrait.api.PortraitType r6, java.lang.String r7, java.lang.String r8, org.json.JSONObject r9) {
        /*
            r5 = this;
            boolean r0 = r5.LIZ
            r4 = 0
            if (r0 != 0) goto L6
            return r4
        L6:
            if (r7 == 0) goto L4d
            X.12rl r0 = X.C19930712rm.LIZ()
            boolean r0 = r0.LIZ(r7, r6)
            r3 = 1
            if (r0 == 0) goto L52
            X.12rl r0 = X.C19930712rm.LIZ()
            X.0vo5 r4 = r0.LIZJ(r6, r7, r8, r9)
        L1b:
            X.12rj r0 = X.C19930912ro.LIZIZ
            boolean r0 = r0.LIZLLL
            if (r0 == 0) goto L4d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicInteger> r1 = X.C19930912ro.LJIIIZ
            java.lang.Object r0 = r1.get(r7)
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            if (r0 != 0) goto L4e
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>(r3)
            r1.put(r7, r0)
        L33:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r2 = X.C19930912ro.LJIIJ
            java.lang.Object r1 = r2.get(r7)
            if (r1 == 0) goto L43
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
        L43:
            if (r4 == 0) goto L46
            r3 = 0
        L46:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r2.put(r7, r0)
        L4d:
            return r4
        L4e:
            r0.incrementAndGet()
            goto L33
        L52:
            com.ss.android.portrait.api.MutablePortraitProducer r0 = X.C19932612s5.LIZ()
            boolean r0 = r0.LIZ(r7, r6)
            if (r0 == 0) goto L65
            com.ss.android.portrait.api.MutablePortraitProducer r0 = X.C19932612s5.LIZ()
            X.0vo5 r4 = r0.LIZJ(r6, r7, r8, r9)
            goto L1b
        L65:
            java.util.ArrayList<X.12oK> r0 = r5.LIZJ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L1b
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.LIZLLL
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            java.util.ArrayList<X.12oK> r0 = r5.LIZJ     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L7e:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L94
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L9f
            X.12oK r1 = (X.AbstractC19909312oK) r1     // Catch: java.lang.Throwable -> L9f
            boolean r0 = r1.LIZ(r7, r6)     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L7e
            X.0vo5 r4 = r1.LIZJ(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L9f
        L94:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.LIZLLL
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            goto L1b
        L9f:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.LIZLLL
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.portrait.api.PortraitCenterService.LIZLLL(com.ss.android.portrait.api.PortraitType, java.lang.String, java.lang.String, org.json.JSONObject):X.0vo5");
    }

    public final float LJII(String str, String str2, float f, PortraitType type, JSONObject jSONObject) {
        Object obj;
        Intrinsics.checkNotNullParameter(type, "type");
        C1760580vo5 c1760580vo5LJFF = LJFF(type, str, str2, jSONObject);
        if (c1760580vo5LJFF != null && (obj = c1760580vo5LJFF.LIZ) != null) {
            if (obj instanceof Number) {
                return ((Number) obj).floatValue();
            }
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    return 1.0f;
                }
                return 0.0f;
            }
            if (!(obj instanceof String)) {
                return f;
            }
            return C1760160vnP.LIZIZ(f, (String) obj);
        }
        return f;
    }

    public static int LJIIIIZZ(PortraitCenterService portraitCenterService, String str, String str2, int i, PortraitType type, int i2) {
        if ((i2 & 8) != 0) {
            type = PortraitType.ALL;
        }
        portraitCenterService.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C1760580vo5 c1760580vo5LJFF = portraitCenterService.LJFF(type, str, str2, null);
        if (c1760580vo5LJFF != null) {
            return c1760580vo5LJFF.LIZ(i);
        }
        return i;
    }
}
