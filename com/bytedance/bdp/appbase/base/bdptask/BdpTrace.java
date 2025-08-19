package com.bytedance.bdp.appbase.base.bdptask;

import X.C2270171Dme;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BdpTrace {
    public static final BdpTrace INSTANCE = new BdpTrace();
    public static final ThreadLocal<Boolean> LIZ = new ThreadLocal<>();
    public static final boolean ENABLE = C2270171Dme.LJ();

    @JvmStatic
    public static final LinkedList<TracePoint> copyTraceList() {
        LinkedList<TracePoint> traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release();
        if (traceList$bdp_infrastructure_release != null) {
            return new LinkedList<>(traceList$bdp_infrastructure_release);
        }
        return null;
    }

    @JvmStatic
    public static final LinkedList<TracePoint> getTraceList$bdp_infrastructure_release() {
        return C2270171Dme.LIZIZ.get();
    }

    @JvmStatic
    public static final void endSection() {
        ThreadLocal<Boolean> threadLocal = LIZ;
        if (!Intrinsics.areEqual(threadLocal.get(), Boolean.TRUE)) {
            return;
        }
        threadLocal.remove();
        C2270171Dme.LIZLLL();
        C2270171Dme.LIZIZ.remove();
    }

    @JvmStatic
    public static final String getSimpleTrace() {
        LinkedList<TracePoint> traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release();
        if (traceList$bdp_infrastructure_release != null) {
            StringBuilder sb = new StringBuilder();
            synchronized (traceList$bdp_infrastructure_release) {
                Iterator<TracePoint> it = traceList$bdp_infrastructure_release.iterator();
                while (it.hasNext()) {
                    TracePoint next = it.next();
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(">> ");
                    sb.append(next.trace);
                }
            }
            return sb.toString();
        }
        return null;
    }

    @JvmStatic
    public static final String getTraceString() {
        LinkedList<TracePoint> traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release();
        if (traceList$bdp_infrastructure_release != null) {
            StringBuilder sb = new StringBuilder();
            synchronized (traceList$bdp_infrastructure_release) {
                Iterator<TracePoint> it = traceList$bdp_infrastructure_release.iterator();
                long time = 0;
                long time2 = 0;
                while (it.hasNext()) {
                    TracePoint next = it.next();
                    sb.append("\n>> ");
                    if (C2270171Dme.LJ()) {
                        sb.append("[");
                        try {
                            String str = new SimpleDateFormat("HH:mm:ss.SSS").format(new Date(next.getTime()));
                            sb.append("time=");
                            sb.append(str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.bdp14.poo1", "gtra1str", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        sb.append(",pName=");
                        sb.append(next.getPName());
                        sb.append(",tid=");
                        sb.append(next.getTid());
                        if (time == 0) {
                            time = next.getTime();
                            time2 = next.getTime();
                        }
                        sb.append(",elapse=");
                        sb.append(next.getTime() - time);
                        sb.append(",total=");
                        sb.append(next.getTime() - time2);
                        time = next.getTime();
                        sb.append(",tName=");
                        sb.append(next.getTName());
                        sb.append("] ");
                        sb.append(next.getEventKeyName());
                        sb.append(Constants.COLON_SEPARATOR);
                        if (!TextUtils.isEmpty(next.sub)) {
                            sb.append("(");
                            sb.append(next.sub);
                            sb.append(")");
                        }
                        sb.append(next.trace);
                    } else {
                        sb.append(next.getEventKeyName());
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(next.trace);
                        if (!TextUtils.isEmpty(next.sub)) {
                            sb.append("(");
                            sb.append(next.sub);
                            sb.append(")");
                        }
                    }
                }
            }
            return sb.toString();
        }
        return null;
    }

    @JvmStatic
    public static final boolean appendTrace(TracePoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        LinkedList<TracePoint> traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release();
        if (traceList$bdp_infrastructure_release != null) {
            C2270171Dme.LIZIZ(traceList$bdp_infrastructure_release, point);
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void sectionPoint(TracePoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (C2270171Dme.LJ()) {
            C2270171Dme.LIZJ(point);
            C2270171Dme.LIZLLL();
        }
    }

    @JvmStatic
    public static final void appendTraceList(List<TracePoint> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LinkedList<TracePoint> traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release();
        if (traceList$bdp_infrastructure_release != null) {
            for (int size = list.size() - 1; -1 < size; size--) {
                C2270171Dme.LIZIZ(traceList$bdp_infrastructure_release, list.get(size));
            }
        }
    }

    @JvmStatic
    public static final void insertTraceListLast(List<TracePoint> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LinkedList<TracePoint> traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release();
        if (traceList$bdp_infrastructure_release != null) {
            synchronized (traceList$bdp_infrastructure_release) {
                for (TracePoint tracePoint : list) {
                    if (traceList$bdp_infrastructure_release.size() <= C2270171Dme.LIZJ) {
                        traceList$bdp_infrastructure_release.addLast(tracePoint);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void addNewPointToList(LinkedList<TracePoint> originList, TracePoint point) {
        Intrinsics.checkNotNullParameter(originList, "originList");
        Intrinsics.checkNotNullParameter(point, "point");
        C2270171Dme.LIZ(originList, point);
    }

    @JvmStatic
    public static final boolean appendTrace(String trace, String str) {
        LinkedList<TracePoint> traceList$bdp_infrastructure_release;
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (!ENABLE || (traceList$bdp_infrastructure_release = getTraceList$bdp_infrastructure_release()) == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        C2270171Dme.LIZIZ(traceList$bdp_infrastructure_release, new TracePoint(trace, str, 2));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void beginSection(java.lang.String r3, java.util.LinkedList<com.bytedance.bdp.appbase.base.bdptask.TracePoint> r4) {
        /*
            java.lang.String r0 = "trace"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "list"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.ThreadLocal<java.util.LinkedList<com.bytedance.bdp.appbase.base.bdptask.TracePoint>> r2 = X.C2270171Dme.LIZIZ
            java.lang.Object r0 = r2.get()
            if (r0 == 0) goto L13
            return
        L13:
            java.lang.ThreadLocal<java.lang.Boolean> r1 = com.bytedance.bdp.appbase.base.bdptask.BdpTrace.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.set(r0)
            r2.set(r4)
            int r0 = r4.size()
            if (r0 <= 0) goto L4f
            java.lang.Object r2 = r4.getFirst()
            com.bytedance.bdp.appbase.base.bdptask.TracePoint r2 = (com.bytedance.bdp.appbase.base.bdptask.TracePoint) r2
            int r1 = r2.event
            r0 = 3
            if (r1 != r0) goto L4f
            java.lang.String r0 = r2.getEventKey()
        L32:
            com.bytedance.bdp.appbase.base.bdptask.TracePoint r2 = new com.bytedance.bdp.appbase.base.bdptask.TracePoint
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = "#Unisus"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 1
            r2.<init>(r3, r1, r0)
            X.C2270171Dme.LIZJ(r2)
            X.C2270171Dme.LIZ(r4, r2)
            return
        L4f:
            java.lang.String r0 = ""
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.bdptask.BdpTrace.beginSection(java.lang.String, java.util.LinkedList):void");
    }
}
