package com.ss.android.ugc.aweme.search.monitor;

import X.C1214560hbP;
import X.C1G9V;
import X.C2380421I0f;
import X.C2380501I0n;
import X.C2380511I0o;
import X.C2380521I0p;
import X.C2380531I0q;
import X.C2380571I0u;
import X.C899340Z9t;
import X.C899350Z9u;
import android.os.Build;
import android.view.FrameMetrics;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class JankFrameData extends C2380511I0o {
    public final String LIZJ;
    public final C2380421I0f LIZLLL;
    public final long LJ;
    public final List<C2380511I0o> LJFF;
    public final List<C2380511I0o> LJI;
    public final Set<C2380571I0u> LJII;
    public final Set<String> LJIIIIZZ;
    public final Set<String> LJIIIZ;
    public final Map<JankBlameSegment, Long> LJIIJ;

    public final C1214560hbP LIZJ() {
        Object next;
        Long lValueOf;
        long jLongValue;
        C1214560hbP c1214560hbP;
        long jLongValue2;
        long jLongValue3;
        Long l;
        long jLongValue4;
        Long l2;
        Long l3;
        long jLongValue5;
        long jLongValue6;
        Long l4;
        long jLongValue7;
        Long l5;
        long jLongValue8;
        Long l6;
        long jLongValue9;
        Long l7;
        Long l8;
        Iterator<T> it = this.LJIIJ.entrySet().iterator();
        Object next2 = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                long jLongValue10 = ((Number) ((Map.Entry) next).getValue()).longValue();
                do {
                    Object next3 = it.next();
                    long jLongValue11 = ((Number) ((Map.Entry) next3).getValue()).longValue();
                    if (jLongValue10 < jLongValue11) {
                        next = next3;
                        jLongValue10 = jLongValue11;
                    }
                } while (it.hasNext());
            }
        }
        final Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return new C1214560hbP(JankReason.UNKNOWN, (Long) null);
        }
        final long j = this.LIZ.LIZ;
        final long j2 = j / 3;
        JankBlameSegment jankBlameSegment = (JankBlameSegment) entry.getKey();
        C2380421I0f c2380421I0f = this.LIZLLL;
        if (c2380421I0f != null) {
            lValueOf = Long.valueOf(c2380421I0f.LIZJ);
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue() - this.LJ;
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0 && jLongValue > j2) {
            c1214560hbP = new C1214560hbP(JankReason.BLOCK_FROM_LAST_FRAME, Long.valueOf(j));
            c1214560hbP.LJIIIIZZ = Long.valueOf(jLongValue);
        } else {
            int i = C2380501I0n.LIZIZ[jankBlameSegment.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    c1214560hbP = new C1214560hbP(JankReason.UNKNOWN, Long.valueOf(j));
                    c1214560hbP.LJIIIIZZ = (Long) entry.getValue();
                } else {
                    Iterator it2 = ((ArrayList) this.LJI).iterator();
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (it2.hasNext()) {
                            long j3 = ((C2380511I0o) next2).LIZ.LIZ;
                            do {
                                Object next4 = it2.next();
                                long j4 = ((C2380511I0o) next4).LIZ.LIZ;
                                if (j3 < j4) {
                                    next2 = next4;
                                    j3 = j4;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    C2380511I0o c2380511I0o = (C2380511I0o) next2;
                    if (c2380511I0o != null) {
                        long j5 = c2380511I0o.LIZ.LIZ;
                        if (j5 > j2) {
                            c1214560hbP = new C1214560hbP(c2380511I0o.LIZIZ(), Long.valueOf(j));
                            c1214560hbP.LJIIIIZZ = Long.valueOf(j5);
                        } else {
                            c1214560hbP = new C1214560hbP(JankReason.UNKNOWN, Long.valueOf(j));
                            c1214560hbP.LJIIIIZZ = (Long) entry.getValue();
                        }
                    } else {
                        c1214560hbP = new C1214560hbP(JankReason.UNKNOWN, Long.valueOf(j));
                        c1214560hbP.LJIIIIZZ = (Long) entry.getValue();
                    }
                }
            } else {
                List<C2380511I0o> list = this.LJFF;
                ArrayList arrayList = new ArrayList();
                Iterator it3 = ((ArrayList) list).iterator();
                while (it3.hasNext()) {
                    Object next5 = it3.next();
                    if (((C2380511I0o) next5).LIZIZ != TraceType.LOOPER_MESSAGE) {
                        arrayList.add(next5);
                    }
                }
                Iterator it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (it4.hasNext()) {
                        C2380421I0f c2380421I0f2 = ((C2380511I0o) next2).LIZ;
                        long jMin = Math.min(c2380421I0f2.LIZJ - this.LJ, c2380421I0f2.LIZ);
                        do {
                            Object next6 = it4.next();
                            C2380421I0f c2380421I0f3 = ((C2380511I0o) next6).LIZ;
                            long jMin2 = Math.min(c2380421I0f3.LIZJ - this.LJ, c2380421I0f3.LIZ);
                            if (jMin < jMin2) {
                                next2 = next6;
                                jMin = jMin2;
                            }
                        } while (it4.hasNext());
                    }
                }
                C2380511I0o c2380511I0o2 = (C2380511I0o) next2;
                Function0<C1214560hbP> function0 = new Function0<C1214560hbP>() { // from class: com.ss.android.ugc.aweme.search.monitor.JankFrameData$getJankInfo$jankInfo$tryAnalyzeLooperTrace$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ C1214560hbP invoke() {
                        Object next7;
                        List<C2380511I0o> list2 = this.this$0.LJFF;
                        ArrayList arrayList2 = new ArrayList();
                        for (C2380511I0o c2380511I0o3 : list2) {
                            if (c2380511I0o3.LIZIZ == TraceType.LOOPER_MESSAGE) {
                                arrayList2.add(c2380511I0o3);
                            }
                        }
                        JankFrameData jankFrameData = this.this$0;
                        Iterator it5 = arrayList2.iterator();
                        if (!it5.hasNext()) {
                            next7 = null;
                        } else {
                            next7 = it5.next();
                            if (it5.hasNext()) {
                                C2380421I0f c2380421I0f4 = ((C2380511I0o) next7).LIZ;
                                long jMin3 = Math.min(c2380421I0f4.LIZJ - jankFrameData.LJ, c2380421I0f4.LIZ);
                                do {
                                    Object next8 = it5.next();
                                    C2380421I0f c2380421I0f5 = ((C2380511I0o) next8).LIZ;
                                    long jMin4 = Math.min(c2380421I0f5.LIZJ - jankFrameData.LJ, c2380421I0f5.LIZ);
                                    if (jMin3 < jMin4) {
                                        next7 = next8;
                                        jMin3 = jMin4;
                                    }
                                } while (it5.hasNext());
                            }
                        }
                        C2380511I0o c2380511I0o4 = (C2380511I0o) next7;
                        if (c2380511I0o4 != null) {
                            C2380421I0f c2380421I0f6 = c2380511I0o4.LIZ;
                            long jMin5 = Math.min(c2380421I0f6.LIZJ - this.this$0.LJ, c2380421I0f6.LIZ);
                            if (jMin5 > j2) {
                                C1214560hbP c1214560hbP2 = new C1214560hbP(JankReason.TIME_COST_MESSAGE, Long.valueOf(j));
                                c1214560hbP2.LJIIIIZZ = Long.valueOf(jMin5);
                                return c1214560hbP2;
                            }
                            C1214560hbP c1214560hbP3 = new C1214560hbP(JankReason.UNKNOWN, Long.valueOf(j));
                            c1214560hbP3.LJIIIIZZ = entry.getValue();
                            return c1214560hbP3;
                        }
                        C1214560hbP c1214560hbP4 = new C1214560hbP(JankReason.UNKNOWN, Long.valueOf(j));
                        c1214560hbP4.LJIIIIZZ = entry.getValue();
                        return c1214560hbP4;
                    }
                };
                if (c2380511I0o2 != null) {
                    C2380421I0f c2380421I0f4 = c2380511I0o2.LIZ;
                    long jMin3 = Math.min(c2380421I0f4.LIZJ - this.LJ, c2380421I0f4.LIZ);
                    if (jMin3 > j2) {
                        c1214560hbP = new C1214560hbP(c2380511I0o2.LIZIZ(), Long.valueOf(j));
                        c1214560hbP.LJIIIIZZ = Long.valueOf(jMin3);
                    } else {
                        c1214560hbP = (C1214560hbP) function0.invoke();
                    }
                } else {
                    c1214560hbP = (C1214560hbP) function0.invoke();
                }
            }
        }
        if (c1214560hbP.LIZ == JankReason.UNKNOWN) {
            Iterator<T> it5 = this.LJIIJ.entrySet().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next7 = it5.next();
                Map.Entry entry2 = (Map.Entry) next7;
                if (entry2.getKey() != jankBlameSegment && ((Number) entry2.getValue()).longValue() >= j2) {
                    if (next7 != null) {
                        JankReason jankReason = JankReason.MULTI_FACTOR;
                        Intrinsics.checkNotNullParameter(jankReason, "<set-?>");
                        c1214560hbP.LIZ = jankReason;
                    }
                }
            }
        }
        c1214560hbP.LIZJ = jankBlameSegment;
        c1214560hbP.LIZLLL = CollectionsKt___CollectionsKt.joinToString$default(this.LJII, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS412S0000000_52.get$arr$(60), 30, null);
        c1214560hbP.LJ = CollectionsKt___CollectionsKt.joinToString$default(this.LJII, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS412S0000000_52.get$arr$(61), 30, null);
        c1214560hbP.LJFF = CollectionsKt___CollectionsKt.joinToString$default(this.LJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        c1214560hbP.LJI = CollectionsKt___CollectionsKt.joinToString$default(this.LJIIIIZZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        c1214560hbP.LJII = this.LJII.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<JankBlameSegment, Long> entry3 : this.LJIIJ.entrySet()) {
            linkedHashMap.put(entry3.getKey().name(), entry3.getValue());
        }
        Iterator it6 = ((ArrayList) this.LJI).iterator();
        while (it6.hasNext()) {
            C2380511I0o c2380511I0o3 = (C2380511I0o) it6.next();
            Object obj = linkedHashMap.get(c2380511I0o3.LIZIZ.name());
            if ((obj instanceof Long) && (l8 = (Long) obj) != null) {
                jLongValue5 = l8.longValue();
            } else {
                jLongValue5 = 0;
            }
            linkedHashMap.put(c2380511I0o3.LIZIZ.name(), Long.valueOf(c2380511I0o3.LIZ.LIZ + jLongValue5));
            if (c2380511I0o3 instanceof C2380521I0p) {
                C2380521I0p c2380521I0p = (C2380521I0p) c2380511I0o3;
                Iterator it7 = ((ArrayList) c2380521I0p.LIZLLL).iterator();
                while (it7.hasNext()) {
                    C2380421I0f c2380421I0f5 = (C2380421I0f) it7.next();
                    Object obj2 = linkedHashMap.get("CARD_BIND");
                    if ((obj2 instanceof Long) && (l7 = (Long) obj2) != null) {
                        jLongValue9 = l7.longValue();
                    } else {
                        jLongValue9 = 0;
                    }
                    linkedHashMap.put("CARD_BIND", Long.valueOf(c2380421I0f5.LIZ + jLongValue9));
                }
                Iterator it8 = ((ArrayList) c2380521I0p.LIZJ).iterator();
                while (it8.hasNext()) {
                    C2380421I0f c2380421I0f6 = (C2380421I0f) it8.next();
                    Object obj3 = linkedHashMap.get("CARD_CREATE");
                    if ((obj3 instanceof Long) && (l6 = (Long) obj3) != null) {
                        jLongValue8 = l6.longValue();
                    } else {
                        jLongValue8 = 0;
                    }
                    linkedHashMap.put("CARD_CREATE", Long.valueOf(c2380421I0f6.LIZ + jLongValue8));
                }
                Iterator it9 = ((ArrayList) c2380521I0p.LJ).iterator();
                while (it9.hasNext()) {
                    C2380421I0f c2380421I0f7 = (C2380421I0f) it9.next();
                    Object obj4 = linkedHashMap.get("CARD_ATTACH");
                    if ((obj4 instanceof Long) && (l5 = (Long) obj4) != null) {
                        jLongValue7 = l5.longValue();
                    } else {
                        jLongValue7 = 0;
                    }
                    linkedHashMap.put("CARD_ATTACH", Long.valueOf(c2380421I0f7.LIZ + jLongValue7));
                }
                Iterator it10 = ((ArrayList) c2380521I0p.LJFF).iterator();
                while (it10.hasNext()) {
                    C2380421I0f c2380421I0f8 = (C2380421I0f) it10.next();
                    Object obj5 = linkedHashMap.get("CARD_MEASURE_LAYOUT");
                    if ((obj5 instanceof Long) && (l4 = (Long) obj5) != null) {
                        jLongValue6 = l4.longValue();
                    } else {
                        jLongValue6 = 0;
                    }
                    linkedHashMap.put("CARD_MEASURE_LAYOUT", Long.valueOf(c2380421I0f8.LIZ + jLongValue6));
                }
                C2380421I0f c2380421I0f9 = c2380521I0p.LJII;
                if (c2380421I0f9 != null) {
                    linkedHashMap.put("LOAD_MORE", Long.valueOf(c2380421I0f9.LIZ));
                }
                C2380421I0f c2380421I0f10 = c2380521I0p.LJI;
                if (c2380421I0f10 != null) {
                    linkedHashMap.put("CARDS_RECYCLED", Long.valueOf(c2380421I0f10.LIZ));
                }
            }
        }
        Iterator it11 = ((ArrayList) this.LJFF).iterator();
        while (it11.hasNext()) {
            C2380511I0o c2380511I0o4 = (C2380511I0o) it11.next();
            Object obj6 = linkedHashMap.get(c2380511I0o4.LIZIZ.name());
            if ((obj6 instanceof Long) && (l3 = (Long) obj6) != null) {
                jLongValue2 = l3.longValue();
            } else {
                jLongValue2 = 0;
            }
            C2380421I0f c2380421I0f11 = c2380511I0o4.LIZ;
            long jMin4 = Math.min(c2380421I0f11.LIZJ - this.LJ, c2380421I0f11.LIZ);
            TraceType traceType = c2380511I0o4.LIZIZ;
            if (traceType == TraceType.LOOPER_MESSAGE) {
                linkedHashMap.put(traceType.name(), Long.valueOf(Math.max(jLongValue2, jMin4)));
            } else {
                linkedHashMap.put(traceType.name(), Long.valueOf(jMin4 + jLongValue2));
            }
            if (c2380511I0o4 instanceof C2380531I0q) {
                C2380531I0q c2380531I0q = (C2380531I0q) c2380511I0o4;
                Iterator it12 = ((ArrayList) c2380531I0q.LJ).iterator();
                while (it12.hasNext()) {
                    C2380421I0f c2380421I0f12 = (C2380421I0f) it12.next();
                    Object obj7 = linkedHashMap.get("CARD_BIND");
                    if ((obj7 instanceof Long) && (l2 = (Long) obj7) != null) {
                        jLongValue4 = l2.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    linkedHashMap.put("CARD_BIND", Long.valueOf(c2380421I0f12.LIZ + jLongValue4));
                }
                Iterator it13 = ((ArrayList) c2380531I0q.LIZLLL).iterator();
                while (it13.hasNext()) {
                    C2380421I0f c2380421I0f13 = (C2380421I0f) it13.next();
                    Object obj8 = linkedHashMap.get("CARD_CREATE");
                    if ((obj8 instanceof Long) && (l = (Long) obj8) != null) {
                        jLongValue3 = l.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    linkedHashMap.put("CARD_CREATE", Long.valueOf(c2380421I0f13.LIZ + jLongValue3));
                }
                C2380421I0f c2380421I0f14 = c2380531I0q.LJFF;
                if (c2380421I0f14 != null) {
                    linkedHashMap.put("LOAD_MORE", Long.valueOf(c2380421I0f14.LIZ));
                }
                if (c2380531I0q.LIZJ) {
                    linkedHashMap.put("rv_prefetch_invoked", ProfileManager.VERSION);
                } else {
                    linkedHashMap.put("card_prefetch_invoked", ProfileManager.VERSION);
                }
            }
            if (c2380511I0o4 instanceof C899350Z9u) {
                C899350Z9u c899350Z9u = (C899350Z9u) c2380511I0o4;
                linkedHashMap.put("lynx_card_is_async", String.valueOf(c899350Z9u.LIZLLL));
                linkedHashMap.put("lynx_setdata_names", c899350Z9u.LJ.toString());
            }
        }
        c1214560hbP.LJIIIZ = linkedHashMap;
        return c1214560hbP;
    }

    public final void LIZLLL(C2380511I0o trace) {
        Object next;
        C2380521I0p c2380521I0p;
        Object next2;
        Object next3;
        C1G9V c1g9v;
        String str;
        C1G9V c1g9v2;
        C1G9V c1g9v3;
        String str2;
        C899340Z9t c899340Z9t;
        String str3;
        C1G9V c1g9v4;
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZ.getClass();
        long j = this.LJ;
        long j2 = this.LIZ.LIZJ;
        trace.LIZ.getClass();
        long j3 = trace.LIZ.LIZJ;
        if (j3 <= j || j3 > j2) {
            return;
        }
        switch (C2380501I0n.LIZ[trace.LIZIZ.ordinal()]) {
            case 1:
                ((ArrayList) this.LJI).add(trace);
                break;
            case 2:
                ((ArrayList) this.LJFF).add(trace);
                break;
            case 3:
                Iterator it = ((ArrayList) this.LJI).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C2380511I0o c2380511I0o = (C2380511I0o) next;
                        if (c2380511I0o.LIZIZ != TraceType.RV_SCROLL || !c2380511I0o.LIZ(trace)) {
                        }
                    } else {
                        next = null;
                    }
                }
                if ((next instanceof C2380521I0p) && (c2380521I0p = (C2380521I0p) next) != null) {
                    c2380521I0p.LJI = trace.LIZ;
                    break;
                } else {
                    ((ArrayList) this.LJI).add(trace);
                    break;
                }
                break;
            case 4:
            case 5:
                C2380421I0f c2380421I0f = trace.LIZ;
                if ((c2380421I0f instanceof C1G9V) && (c1g9v4 = (C1G9V) c2380421I0f) != null) {
                    Set<C2380571I0u> set = this.LJII;
                    String str4 = c1g9v4.LIZLLL;
                    String str5 = c1g9v4.LJ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    set.add(new C2380571I0u(str4, str5));
                    String str6 = c1g9v4.LJFF;
                    if (str6 != null) {
                        this.LJIIIIZZ.add(str6);
                        break;
                    }
                }
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                Iterator it2 = ((ArrayList) this.LJI).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        C2380511I0o c2380511I0o2 = (C2380511I0o) next2;
                        if (c2380511I0o2.LIZIZ != TraceType.RV_SCROLL || !c2380511I0o2.LIZ(trace)) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                C2380511I0o c2380511I0o3 = (C2380511I0o) next2;
                if (c2380511I0o3 == null || c2380511I0o3.LIZ == null) {
                    Iterator it3 = ((ArrayList) this.LJI).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next3 = it3.next();
                            C2380511I0o c2380511I0o4 = (C2380511I0o) next3;
                            if (c2380511I0o4.LIZIZ != TraceType.CARD_PREFETCH || !c2380511I0o4.LIZ(trace)) {
                            }
                        } else {
                            next3 = null;
                        }
                    }
                    C2380511I0o c2380511I0o5 = (C2380511I0o) next3;
                    if (c2380511I0o5 == null || c2380511I0o5.LIZ == null) {
                        ((ArrayList) this.LJFF).add(trace);
                    }
                }
                TraceType traceType = trace.LIZIZ;
                if (traceType == TraceType.CARD_CACHE_POP) {
                    if ((trace instanceof C899340Z9t) && (c899340Z9t = (C899340Z9t) trace) != null && (str3 = c899340Z9t.LIZJ) != null) {
                        this.LJII.add(new C2380571I0u(str3, null));
                    }
                } else if (traceType != TraceType.CARD_CREATE) {
                    C2380421I0f c2380421I0f2 = trace.LIZ;
                    if ((c2380421I0f2 instanceof C1G9V) && (c1g9v2 = (C1G9V) c2380421I0f2) != null) {
                        this.LJII.add(new C2380571I0u(c1g9v2.LIZLLL, c1g9v2.LJ));
                    }
                } else {
                    C2380421I0f c2380421I0f3 = trace.LIZ;
                    if ((c2380421I0f3 instanceof C1G9V) && (c1g9v = (C1G9V) c2380421I0f3) != null && (str = c1g9v.LJ) != null) {
                        this.LJIIIZ.add(str);
                    }
                }
                C2380421I0f c2380421I0f4 = trace.LIZ;
                if ((c2380421I0f4 instanceof C1G9V) && (c1g9v3 = (C1G9V) c2380421I0f4) != null && (str2 = c1g9v3.LJFF) != null) {
                    this.LJIIIIZZ.add(str2);
                    break;
                }
                break;
            case 10:
                ((ArrayList) this.LJI).add(trace);
                break;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                ((ArrayList) this.LJFF).add(trace);
                break;
            case 18:
                ((ArrayList) this.LJFF).add(trace);
                break;
            default:
                ((ArrayList) this.LJFF).add(trace);
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JankFrameData(FrameMetrics frameMetrics, String scene, C2380421I0f c2380421I0f) {
        Map<JankBlameSegment, Long> mapEmptyMap;
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        Intrinsics.checkNotNullParameter(scene, "scene");
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        super(new C2380421I0f(timeUnit.toMillis(frameMetrics.getMetric(8)), timeUnit.toMillis(frameMetrics.getMetric(11))), TraceType.NORMAL);
        this.LIZJ = scene;
        this.LIZLLL = c2380421I0f;
        this.LJ = timeUnit.toMillis(frameMetrics.getMetric(10));
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        this.LJII = new LinkedHashSet();
        this.LJIIIIZZ = new LinkedHashSet();
        this.LJIIIZ = new LinkedHashSet();
        if (Build.VERSION.SDK_INT >= 24) {
            mapEmptyMap = MapsKt__MapsKt.mapOf(new Pair(JankBlameSegment.FRAME_DELAY_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(0)))), new Pair(JankBlameSegment.INPUT_HANDLING_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(1)))), new Pair(JankBlameSegment.ANIMATION_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(2)))), new Pair(JankBlameSegment.LAYOUT_MEASURE_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(3)))), new Pair(JankBlameSegment.DRAW_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(4)))), new Pair(JankBlameSegment.SYNC_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(5)))), new Pair(JankBlameSegment.COMMAND_ISSUE_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(6)))), new Pair(JankBlameSegment.SWAP_BUFFERS_DURATION, Long.valueOf(timeUnit.toMillis(frameMetrics.getMetric(7)))));
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LJIIJ = mapEmptyMap;
    }
}
