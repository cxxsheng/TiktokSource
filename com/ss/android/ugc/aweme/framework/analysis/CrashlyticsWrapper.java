package com.ss.android.ugc.aweme.framework.analysis;

import X.C445701hc;
import X.C464000I1j;
import X.InterfaceC588202Az;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.analysis.ICrashlyticsParams;
import com.ss.android.ugc.aweme.legoImp.task.crash.CrashlyticsParamsImpl;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class CrashlyticsWrapper {
    public static volatile boolean isInit;
    public static final C445701hc<CopyOnWriteArrayList<InterfaceC588202Az>> sOnLogListeners = new C445701hc<CopyOnWriteArrayList<InterfaceC588202Az>>() { // from class: X.01hb
        @Override // X.C445701hc
        public final CopyOnWriteArrayList<InterfaceC588202Az> LIZIZ() {
            ICrashlyticsParams iCrashlyticsParamsLIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICrashlyticsParams.class, false);
            if (serviceFromMap != null) {
                iCrashlyticsParamsLIZIZ = (ICrashlyticsParams) serviceFromMap;
            } else {
                iCrashlyticsParamsLIZIZ = CrashlyticsParamsImpl.LIZIZ();
            }
            CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ = iCrashlyticsParamsLIZIZ.LIZ();
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    CrashlyticsWrapper.sContext.LIZ();
                    next.init();
                }
            }
            return copyOnWriteArrayListLIZ;
        }
    };
    public static final C445701hc<Context> sContext = new C445701hc<Context>() { // from class: X.01ha
        @Override // X.C445701hc
        public final Context LIZIZ() {
            ICrashlyticsParams iCrashlyticsParamsLIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICrashlyticsParams.class, false);
            if (serviceFromMap != null) {
                iCrashlyticsParamsLIZIZ = (ICrashlyticsParams) serviceFromMap;
            } else {
                iCrashlyticsParamsLIZIZ = CrashlyticsParamsImpl.LIZIZ();
            }
            return iCrashlyticsParamsLIZIZ.getContext();
        }
    };

    public static void catchException(Exception exc) {
        catchException("", exc);
    }

    public static void log(String str) {
        log(3, null, str);
    }

    public static void logExcludePoorDevice(String str) {
        logExcludePoorDevice(3, null, str);
    }

    public static synchronized void addOnLogListener(InterfaceC588202Az interfaceC588202Az) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ = sOnLogListeners.LIZ();
        if (copyOnWriteArrayListLIZ != null) {
            copyOnWriteArrayListLIZ.add(interfaceC588202Az);
            if (sContext.LIZ() != null) {
                if (interfaceC588202Az.isEnable()) {
                    interfaceC588202Az.init();
                }
            } else {
                throw new IllegalStateException("CrashlyticsWrapper init first or support ICrashlyticsParams");
            }
        } else {
            throw new IllegalStateException("CrashlyticsWrapper init first or support ICrashlyticsParams");
        }
    }

    public static void logException(Throwable th) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LIZIZ(next.getLogTag(), th);
                }
            }
        }
    }

    public static void log(String str, String str2) {
        log(3, str, str2);
    }

    public static void logExcludePoorDevice(String str, String str2) {
        logExcludePoorDevice(3, str, str2);
    }

    public static void catchException(String str, Exception exc) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LIZJ(next.getLogTag(), str, exc);
                }
            }
        }
    }

    public static void logCustom(String str, Map<String, String> map) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.getLogTag();
                    next.LIZ();
                }
            }
        }
    }

    public static void setBool(String str, boolean z) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LJ();
                }
            }
        }
    }

    public static void setDouble(String str, double d) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LJ();
                }
            }
        }
    }

    public static void setFloat(String str, float f) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LJ();
                }
            }
        }
    }

    public static void setInt(String str, int i) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LJ();
                }
            }
        }
    }

    public static void setLong(String str, long j) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LJ();
                }
            }
        }
    }

    public static void setString(String str, String str2) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    next.LJ();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:5:0x0005, B:10:0x0020, B:12:0x0026, B:13:0x002b, B:20:0x003b, B:22:0x0041, B:23:0x0045, B:25:0x004b, B:27:0x0053, B:29:0x0059, B:30:0x0060, B:9:0x001a, B:17:0x0032, B:19:0x0038, B:33:0x0065, B:34:0x006c), top: B:38:0x0003 }] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void init(android.content.Context r4, java.util.List<X.InterfaceC588202Az> r5) {
        /*
            java.lang.Class<com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper> r3 = com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.class
            monitor-enter(r3)
            if (r4 == 0) goto L65
            X.01hc<android.content.Context> r1 = com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.sContext     // Catch: java.lang.Throwable -> L6d
            android.content.Context r0 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L6d
            r1.LIZIZ = r0     // Catch: java.lang.Throwable -> L6d
            X.01hc<java.util.concurrent.CopyOnWriteArrayList<X.02Az>> r2 = com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.sOnLogListeners     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r1 = r2.LIZ()     // Catch: java.lang.Throwable -> L6d
            java.util.concurrent.CopyOnWriteArrayList r1 = (java.util.concurrent.CopyOnWriteArrayList) r1     // Catch: java.lang.Throwable -> L6d
            if (r1 != 0) goto L30
            if (r5 == 0) goto L1a
            goto L20
        L1a:
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L6d
            r0.<init>()     // Catch: java.lang.Throwable -> L6d
            goto L2b
        L20:
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L1a
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L6d
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L6d
        L2b:
            r2.LIZIZ = r0     // Catch: java.lang.Throwable -> L6d
            if (r5 == 0) goto L60
            goto L3b
        L30:
            if (r5 == 0) goto L60
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L3b
            r1.addAll(r5)     // Catch: java.lang.Throwable -> L6d
        L3b:
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L60
            java.util.Iterator r2 = r5.iterator()     // Catch: java.lang.Throwable -> L6d
        L45:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L60
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L6d
            X.02Az r1 = (X.InterfaceC588202Az) r1     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto L45
            boolean r0 = r1.isEnable()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L45
            r4.getApplicationContext()     // Catch: java.lang.Throwable -> L6d
            r1.init()     // Catch: java.lang.Throwable -> L6d
            goto L45
        L60:
            r0 = 1
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.isInit = r0     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r3)
            return
        L65:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = "Context can't be null!"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6d
            throw r1     // Catch: java.lang.Throwable -> L6d
        L6d:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.init(android.content.Context, java.util.List):void");
    }

    public static void logExcludePoorDevice(int i, String str, String str2) {
        if (C464000I1j.LIZIZ()) {
            return;
        }
        log(i, str, str2);
    }

    public static void log(int i, String str, String str2) {
        CopyOnWriteArrayList<InterfaceC588202Az> copyOnWriteArrayListLIZ;
        String logTag;
        if (isInit && (copyOnWriteArrayListLIZ = sOnLogListeners.LIZ()) != null) {
            Iterator<InterfaceC588202Az> it = copyOnWriteArrayListLIZ.iterator();
            while (it.hasNext()) {
                InterfaceC588202Az next = it.next();
                if (next != null && next.isEnable()) {
                    if (str == null) {
                        logTag = next.getLogTag();
                    } else {
                        logTag = str;
                    }
                    next.LIZLLL(i, logTag, str2);
                }
            }
        }
    }
}
