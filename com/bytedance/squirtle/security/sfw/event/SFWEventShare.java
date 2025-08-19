package com.bytedance.squirtle.security.sfw.event;

import X.C1233470i5u;
import X.C1235020i8P;
import X.C1235080i8V;
import X.C1235150i8c;
import X.C1235170i8e;
import X.C1235190i8g;
import X.C1235200i8h;
import X.C1235350i8w;
import X.C1281690jLg;
import X.C2015107oA;
import X.C2059807vN;
import X.InterfaceC1235160i8d;
import X.InterfaceC1281710jLi;
import X.RunnableC1235180i8f;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import com.bytedance.squirtle.security.sfw.monitor.PerformanceMetrics;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;

/* loaded from: classes21.dex */
public final class SFWEventShare {
    public final boolean LIZ;
    public final C1235170i8e LIZIZ;
    public final C1235080i8V LIZJ;

    public SFWEventShare(C1235170i8e c1235170i8e, C1235080i8V c1235080i8V) {
        this.LIZIZ = c1235170i8e;
        this.LIZJ = c1235080i8V;
        C1281690jLg.LIZIZ(new InterfaceC1281710jLi() { // from class: X.0iAM
            @Override // X.InterfaceC1281710jLi
            public final void LIZ(Activity activity) {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onDestroy(Activity activity) {
            }

            @Override // X.InterfaceC1281710jLi
            public final void onBackground() {
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                SFWManager.LIZ("page", "app_state", "app_state_background", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", "background")));
            }

            @Override // X.InterfaceC1281710jLi
            public final void onForeground() {
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                SFWManager.LIZ("page", "app_state", "app_state_foreground", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", "foreground")));
            }

            @Override // X.InterfaceC1281710jLi
            public final void onPause(Activity activity) {
                String name;
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                Pair[] pairArr = new Pair[2];
                if (activity != null) {
                    name = activity.getClass().getName();
                } else {
                    name = null;
                }
                pairArr[0] = TuplesKt.to("page_name", name);
                pairArr[1] = TuplesKt.to("state", "inactive");
                SFWManager.LIZ("page", "page_state", "page_inactive", MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.InterfaceC1281710jLi
            public final void onResume(Activity activity) {
                String name;
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                Pair[] pairArr = new Pair[2];
                if (activity != null) {
                    name = activity.getClass().getName();
                } else {
                    name = null;
                }
                pairArr[0] = TuplesKt.to("page_name", name);
                pairArr[1] = TuplesKt.to("state", "active");
                SFWManager.LIZ("page", "page_state", "page_active", MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.InterfaceC1281710jLi
            public final void onStart(Activity activity) {
                String name;
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                Pair[] pairArr = new Pair[2];
                if (activity != null) {
                    name = activity.getClass().getName();
                } else {
                    name = null;
                }
                pairArr[0] = TuplesKt.to("page_name", name);
                pairArr[1] = TuplesKt.to("state", "show");
                SFWManager.LIZ("page", "page_state", "page_show", MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.InterfaceC1281710jLi
            public final void onStop(Activity activity) {
                String name;
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                Pair[] pairArr = new Pair[2];
                if (activity != null) {
                    name = activity.getClass().getName();
                } else {
                    name = null;
                }
                pairArr[0] = TuplesKt.to("page_name", name);
                pairArr[1] = TuplesKt.to("state", "dismiss");
                SFWManager.LIZ("page", "page_state", "page_dismiss", MapsKt__MapsKt.mapOf(pairArr));
            }
        }, true);
        this.LIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0i8b] */
    public final void LIZ(String str, String str2, C1235020i8P c1235020i8P, long j) {
        Set<String> set;
        List<String> listLIZ;
        Object obj;
        LinkedHashMap linkedHashMap = null;
        long j2 = 0;
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ?? r14 = new Object("label_desc", str, str2, null, j2, j2, ThreadUtils.LIZ() ? 1 : 0) { // from class: X.0i8b

            @SerializedName("type")
            public String LIZ;

            @SerializedName("sec_event_type")
            public String LIZIZ;

            @SerializedName("sec_event_name")
            public String LIZJ;

            @SerializedName("label_name")
            public String LIZLLL;

            @SerializedName("label_wrapper_cost")
            public long LJ;

            @SerializedName("total_cost")
            public long LJFF;

            @SerializedName("is_main_thread")
            public int LJI;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 instanceof C1235140i8b) {
                    return CheckNpe.checkEqual(((C1235140i8b) obj2).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("LabelDescPerfEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
            }

            public final void LIZIZ(String str3) {
                this.LIZLLL = str3;
            }

            public final void LIZJ(long j3) {
                this.LJFF = j3;
            }

            public final void LIZLLL(long j3) {
                this.LJ = j3;
            }

            {
                this.LIZ = str;
                this.LIZIZ = str;
                this.LIZJ = str2;
                this.LIZLLL = str;
                this.LJ = j2;
                this.LJFF = j2;
                this.LJI = i;
            }
        };
        C1235190i8g c1235190i8g = PerformanceMetrics.LIZ;
        C1235200i8h c1235200i8hLJ = PerformanceMetrics.LJ(new ALambdaS552S0200000_27(this, c1235020i8P, 13));
        C2059807vN c2059807vN = (C2059807vN) c1235200i8hLJ.LIZIZ;
        r14.LIZLLL(c1235200i8hLJ.LIZ);
        String str3 = null;
        if (c2059807vN != null) {
            if (c2059807vN.LIZIZ != null) {
                linkedHashMap = new LinkedHashMap();
                for (Object obj2 : c2059807vN.LIZIZ) {
                    Map<String, ?> mapLJFF = c1235020i8P.LJFF();
                    if (mapLJFF != null) {
                        obj = mapLJFF.get(obj2);
                    } else {
                        obj = null;
                    }
                    linkedHashMap.put(obj2, obj);
                }
            }
            for (C1235020i8P c1235020i8P2 : c1235020i8P.LJIIIZ(c2059807vN.LIZ)) {
                c1235020i8P2.LJIIIIZZ(linkedHashMap);
                C1235170i8e c1235170i8e = this.LIZIZ;
                C2015107oA c2015107oA = c1235170i8e.LJI;
                if (c2015107oA != null && (listLIZ = c2015107oA.LIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZ, c1235020i8P2.LJ())) {
                    synchronized (c1235170i8e) {
                        String strLJ = c1235020i8P2.LJ();
                        if (strLJ != null) {
                            C1233470i5u c1233470i5u = new C1233470i5u(strLJ, c1235020i8P2.LIZIZ(), c1235020i8P2, null, null, null);
                            C1235150i8c c1235150i8c = (C1235150i8c) ((ConcurrentHashMap) c1235170i8e.LIZIZ).get(c1235020i8P2.LIZLLL());
                            if (c1235150i8c == null) {
                                c1235150i8c = new C1235150i8c(0);
                            }
                            C1233470i5u c1233470i5u2 = c1235150i8c.LIZIZ;
                            C1233470i5u c1233470i5u3 = c1235150i8c.LIZ;
                            if (c1233470i5u2 == null || c1233470i5u3 == null) {
                                c1233470i5u3 = c1233470i5u;
                            } else {
                                c1233470i5u2.LJFF = c1233470i5u;
                            }
                            c1235150i8c.LIZIZ = c1233470i5u;
                            c1235150i8c.LIZ = c1233470i5u3;
                            c1235150i8c.LIZJ.incrementAndGet();
                            ((ConcurrentHashMap) c1235170i8e.LIZIZ).put(c1235020i8P2.LIZLLL(), c1235150i8c);
                            C1233470i5u c1233470i5u4 = c1235170i8e.LIZ.LIZIZ;
                            if (c1233470i5u4 != null) {
                                c1233470i5u4.LJ = c1233470i5u;
                                c1233470i5u.LIZLLL = c1233470i5u4;
                            }
                            c1235170i8e.LIZ.LIZIZ = c1233470i5u;
                            if (c1235170i8e.LIZ.LIZ == null) {
                                c1235170i8e.LIZ.LIZ = c1233470i5u;
                            }
                            c1235170i8e.LIZ.LIZJ.incrementAndGet();
                            Iterator it = ((ArrayList) c1235170i8e.LJII).iterator();
                            while (it.hasNext()) {
                                try {
                                    ((InterfaceC1235160i8d) it.next()).LIZ();
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.lab.LabelCacheAndProvider", "insertLabelInternal", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    }
                }
                C1235170i8e c1235170i8e2 = this.LIZIZ;
                c1235170i8e2.getClass();
                ThreadUtils.LIZLLL(new RunnableC1235180i8f(c1235170i8e2));
                C1235350i8w c1235350i8w = SFWLogTrace.LIZ;
                SFWLogTrace.LIZ(c1235020i8P2);
            }
        } else {
            C1235350i8w c1235350i8w2 = SFWLogTrace.LIZ;
            SFWLogTrace.LIZ(c1235020i8P);
        }
        if (c2059807vN != null && (set = c2059807vN.LIZ) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.first(set);
        }
        r14.LIZIZ(str3);
        C1235190i8g c1235190i8g2 = PerformanceMetrics.LIZ;
        r14.LIZJ((System.nanoTime() - j) / 1000);
        PerformanceMetrics.LIZIZ(r14);
    }
}
