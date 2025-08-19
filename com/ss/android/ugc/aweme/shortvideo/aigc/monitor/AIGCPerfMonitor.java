package com.ss.android.ugc.aweme.shortvideo.aigc.monitor;

import X.C04TE;
import X.C0GK2;
import X.C0GNG;
import X.C0GNP;
import X.C0GNQ;
import X.C0GNS;
import X.C0GNT;
import X.C0GNX;
import X.C0GNY;
import X.C0GNZ;
import X.C0RK8;
import X.C1G59;
import X.C418670GNa;
import X.C802702y6;
import Y.AComparatorS63S0000000_9;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS12S1100100_9;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCPerfMonitor implements C0GNS {
    public static final AIGCPerfMonitor LIZ = new AIGCPerfMonitor();
    public static final AIGCProcedure LIZIZ = new AIGCProcedure(null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(559));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(560));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(479));

    public static final class Builder implements C0GNX {
        public final String LIZ;
        public final long LIZIZ;
        public final List<C0GNZ> LIZJ;
        public final List<C0GNQ> LIZLLL;
        public final List<C802702y6> LJ;
        public final List<C0GNZ> LJFF;
        public boolean LJI;

        @Override // X.C0GNX
        public final String LIZJ() {
            return this.LIZ;
        }

        @Override // X.C0GNX
        public final void LJ(C0GNG procedure) {
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            LJFF(procedure);
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZLLL(this.LIZ, procedure, true, CollectionsKt__CollectionsKt.emptyList(), false, new String[0]);
        }

        public final void LJFF(C0GNG procedure) {
            Map<String, Integer> map;
            List<C0GNQ> list;
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            this.LJI = true;
            if (!this.LIZJ.isEmpty()) {
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                String str = this.LIZ;
                List<C0GNZ> list2 = this.LIZJ;
                List<C0GNZ> list3 = procedure.LJIIIIZZ().get(str);
                if (list3 != null) {
                    list3.addAll(list2);
                }
            }
            if (!this.LIZLLL.isEmpty()) {
                AIGCPerfMonitor aIGCPerfMonitor2 = AIGCPerfMonitor.LIZ;
                String str2 = this.LIZ;
                List<C0GNQ> list4 = this.LIZLLL;
                if (procedure.LIZIZ().containsKey(str2) && (list = procedure.LIZIZ().get(str2)) != null) {
                    list.addAll(list4);
                }
            }
            if (!this.LJ.isEmpty()) {
                AIGCPerfMonitor aIGCPerfMonitor3 = AIGCPerfMonitor.LIZ;
                String str3 = this.LIZ;
                List<C802702y6> list5 = this.LJ;
                if (procedure.LJIILJJIL().containsKey(str3) && (map = procedure.LJIILJJIL().get(str3)) != null) {
                    Iterator<C802702y6> it = list5.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                        Integer num = map.get(null);
                        if (num != null) {
                            map.put(null, Integer.valueOf(num.intValue()));
                        } else {
                            map.put(null, 0);
                        }
                    }
                }
            }
            if (true ^ this.LJFF.isEmpty()) {
                AIGCPerfMonitor aIGCPerfMonitor4 = AIGCPerfMonitor.LIZ;
                String str4 = this.LIZ;
                List<C0GNZ> list6 = this.LJFF;
                List<C0GNZ> list7 = procedure.LJIIJJI().get(str4);
                if (list7 != null) {
                    list7.addAll(list6);
                }
            }
        }

        @Override // X.C0GNX
        public final void param(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((ArrayList) this.LIZLLL).add(new C0GNQ(key, String.valueOf(i)));
        }

        @Override // X.C0GNX
        public final void step(String stepPointName, Long l) {
            long jLongValue;
            Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = this.LIZIZ;
            }
            ((ArrayList) this.LIZJ).add(new C0GNZ(stepPointName, jLongValue));
        }

        public Builder(String pathName, long j) {
            Intrinsics.checkNotNullParameter(pathName, "pathName");
            this.LIZ = pathName;
            this.LIZIZ = j;
            this.LIZJ = new ArrayList();
            this.LIZLLL = new ArrayList();
            this.LJ = new ArrayList();
            this.LJFF = new ArrayList();
        }

        @Override // X.C0GNX
        public final void param(String key, long j) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((ArrayList) this.LIZLLL).add(new C0GNQ(key, String.valueOf(j)));
        }

        @Override // X.C0GNX
        public final void param(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ((ArrayList) this.LIZLLL).add(new C0GNQ(key, value));
        }

        @Override // X.C0GNX
        public final void LIZ(C0GNG procedure, boolean z, Function1<? super C0GK2, Unit> function1) {
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            C0GNT c0gnt = new C0GNT(this.LIZ);
            if (function1 != null) {
                function1.invoke(c0gnt);
            }
            List<C0GNQ> list = c0gnt.LIZ;
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZLLL(this.LIZ, procedure, false, list, z, new String[0]);
        }

        @Override // X.C0GNX
        public final void LIZLLL(String stepName, C0GNG procedure, Long l, Function1<? super C0GK2, Unit> function1) {
            long jLongValue;
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            List<C0GNZ> list = procedure.LJIIJJI().get(this.LIZ);
            if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String str = ((C0GNZ) it.next()).LIZ;
                    AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                    if (Intrinsics.areEqual(str, AIGCPerfMonitor.LIZIZ(stepName, true))) {
                        return;
                    }
                }
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = this.LIZIZ;
            }
            List<C0GNZ> list2 = this.LJFF;
            AIGCPerfMonitor aIGCPerfMonitor2 = AIGCPerfMonitor.LIZ;
            ((ArrayList) list2).add(new C0GNZ(AIGCPerfMonitor.LIZIZ(stepName, true), jLongValue));
            LJFF(procedure);
            LIZ(procedure, true, new ALambdaS12S1100100_9((Function1) function1, (Function1<? super C0GK2, Unit>) stepName, (String) jLongValue, 0L));
        }

        @Override // X.C0GNX
        public final void LIZIZ(final String stepName, C0GNG procedure, Long l, final Function1<? super C0GK2, Unit> function1) {
            final long jLongValue;
            List listSortedWith;
            Object objPrevious;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = this.LIZIZ;
            }
            List<C0GNZ> list = procedure.LJIIJJI().get(this.LIZ);
            if (list != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS63S0000000_9(11))) != null) {
                ListIterator listIterator = listSortedWith.listIterator(listSortedWith.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        String str = ((C0GNZ) objPrevious).LIZ;
                        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                        if (Intrinsics.areEqual(str, AIGCPerfMonitor.LIZIZ(stepName, true))) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
                C0GNZ c0gnz = (C0GNZ) objPrevious;
                if (c0gnz != null && (lValueOf = Long.valueOf(c0gnz.LIZIZ)) != null) {
                    List<C0GNZ> list2 = procedure.LJIIJJI().get(this.LIZ);
                    if (list2 != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) list2, (Function1) new ALambdaS60S1000000_9(stepName, 32));
                    }
                    final long jLongValue2 = jLongValue - lValueOf.longValue();
                    LIZ(procedure, true, new Function1<C0GK2, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor$Builder$stepEndAndReport$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C0GK2 c0gk2) {
                            C0GK2 reportOnly = c0gk2;
                            Intrinsics.checkNotNullParameter(reportOnly, "$this$reportOnly");
                            Function1<C0GK2, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(reportOnly);
                            }
                            reportOnly.param("step_name", stepName);
                            reportOnly.param("duration", jLongValue2);
                            reportOnly.param("timestamp", jLongValue);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }

    public static void LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCPerfMonitor:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        C1G59.LJI(C0RK8.LIZIZ, strRelease);
        Throwable th = new Throwable(strRelease);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strRelease);
    }

    public static String LIZIZ(String stepName, boolean z) {
        StringBuilder sb;
        String str;
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        if (z) {
            sb = StringBuilderCache.get();
            sb.append(stepName);
            str = "@____step_start";
        } else {
            sb = StringBuilderCache.get();
            sb.append(stepName);
            str = "@____step_end";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(final String str, final C0GNG c0gng, final Function1 function1) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((Handler) LJ.getValue()).postDelayed(new Runnable() { // from class: X.0GNW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                if (c0gng.LJIIIIZZ().containsKey(str)) {
                    AIGCPerfMonitor.Builder builder = new AIGCPerfMonitor.Builder(str, jCurrentTimeMillis);
                    function1.invoke(builder);
                    if (!builder.LJI) {
                        builder.LJFF(c0gng);
                    }
                }
            }
        }, 0L);
    }

    @Override // X.C0GNS
    public final void endReportableProcedure(String pathName, String stepName, Long l, Function1<? super C0GNX, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        endConcurrentReportableProcedure(pathName, stepName, LIZIZ, l, function1);
    }

    @Override // X.C0GNS
    public final void stepEndAndReport(String pathName, String stepName, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        stepConcurrentEndAndReport(pathName, stepName, LIZIZ, l, function1);
    }

    @Override // X.C0GNS
    public final void stepStartAndReport(String pathName, String stepName, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        stepConcurrentStartAndReport(pathName, stepName, LIZIZ, l, function1);
    }

    public static void LIZ(String str, C0GNG c0gng, String str2, String str3) {
        if (!c0gng.LJIIIZ().containsKey(str)) {
            c0gng.LJIIIZ().put(str, new ArrayList());
        }
        List<C0GNQ> list = c0gng.LJIIIZ().get(str);
        if (list != null) {
            list.add(new C0GNQ(str2, str3));
        }
    }

    @Override // X.C0GNS
    public final void endConcurrentReportableProcedure(String pathName, String stepName, C0GNG c0gng, Long l, Function1<? super C0GNX, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        if (c0gng == null) {
            return;
        }
        LIZJ(pathName, c0gng, new ALambdaS42S1300000_9(stepName, (String) l, (Long) function1, (Function1<? super C0GNX, Unit>) c0gng, (C0GNG) 3));
    }

    @Override // X.C0GNS
    public final C0GNG startConcurrentReportableProcedure(String pathName, String stepName, AIGCMobParams mobParams, Long l, Function1<? super C0GNX, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        AIGCProcedure aIGCProcedure = new AIGCProcedure(mobParams);
        LJI(pathName, stepName, aIGCProcedure, l, function1);
        return aIGCProcedure;
    }

    @Override // X.C0GNS
    public final void startReportableProcedure(String pathName, String stepName, Long l, Function1<? super C0GNP, ? extends List<C0GNQ>> function1, Function1<? super C0GNX, Unit> function12) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        AIGCProcedure aIGCProcedure = LIZIZ;
        aIGCProcedure.LIZLLL = function1;
        LJI(pathName, stepName, aIGCProcedure, l, function12);
    }

    @Override // X.C0GNS
    public final void stepConcurrentEndAndReport(String pathName, String stepName, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        if (c0gng == null) {
            return;
        }
        LIZJ(pathName, c0gng, new ALambdaS42S1300000_9(stepName, (String) c0gng, (C0GNG) l, (Long) function1, (Function1<? super C0GK2, Unit>) 4));
    }

    @Override // X.C0GNS
    public final void stepConcurrentStartAndReport(String pathName, String stepName, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        if (c0gng == null) {
            return;
        }
        LIZJ(pathName, c0gng, new ALambdaS42S1300000_9(stepName, (String) c0gng, (C0GNG) l, (Long) function1, (Function1<? super C0GK2, Unit>) 5));
    }

    public static void LJI(final String str, String str2, final AIGCProcedure aIGCProcedure, Long l, Function1 function1) {
        final ALambdaS91S1200000_9 aLambdaS91S1200000_9 = new ALambdaS91S1200000_9(str2, (String) l, (Long) function1, (Function1<? super C0GNX, Unit>) 21);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((Handler) LJ.getValue()).post(new Runnable() { // from class: X.0GNV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                C0GNZ c0gnz;
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                String str4 = str;
                C0GNG c0gng = aIGCProcedure;
                if (c0gng.LJIIIIZZ().containsKey(str4)) {
                    List<C0GNZ> list = c0gng.LJIIIIZZ().get(str4);
                    if (list == null || (c0gnz = (C0GNZ) CollectionsKt___CollectionsKt.last((List) list)) == null || (str3 = c0gnz.LIZ) == null) {
                        str3 = "";
                    }
                    AIGCPerfMonitor.LIZ(str4, c0gng, "has_step_info_before_path_start", str3);
                }
                c0gng.LJIIIIZZ().put(str4, new ArrayList());
                c0gng.LIZIZ().put(str4, new ArrayList());
                c0gng.LJIILJJIL().put(str4, new LinkedHashMap());
                c0gng.LJIIJJI().put(str4, new ArrayList());
                AIGCPerfMonitor.Builder builder = new AIGCPerfMonitor.Builder(str, jCurrentTimeMillis);
                aLambdaS91S1200000_9.invoke(builder);
                if (!builder.LJI) {
                    builder.LJFF(aIGCProcedure);
                }
            }
        });
        LIZJ(str, aIGCProcedure, new ALambdaS91S1200000_9(aIGCProcedure, str2, l, 22));
    }

    public static final void LJ(final String str, final C0GNG c0gng, boolean z, final boolean z2, final List<C0GNQ> list) {
        boolean z3;
        long j;
        long j2;
        long j3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C0GNZ> list2 = c0gng.LJIIIIZZ().get(str);
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list2, new AComparatorS63S0000000_9(12));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj : listSortedWith) {
                String str2 = ((C0GNZ) obj).LIZ;
                Object arrayList2 = linkedHashMap2.get(str2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(str2, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            List<C418670GNa> list3 = (List) ((Map) LIZLLL.getValue()).get(str);
            if (list3 != null && !list3.isEmpty()) {
                for (C418670GNa c418670GNa : list3) {
                    List list4 = (List) linkedHashMap2.get(c418670GNa.LIZIZ);
                    List list5 = (List) linkedHashMap2.get(c418670GNa.LIZJ);
                    if (list4 != null && !list4.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        j2 = -9223372036854775806L;
                    } else {
                        if (list4.size() == 1) {
                            j = ((C0GNZ) list4.get(0)).LIZIZ;
                        } else {
                            int i = C0GNY.LIZ[c418670GNa.LIZLLL.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    j2 = -9223372036854775807L;
                                } else {
                                    j = ((C0GNZ) CollectionsKt___CollectionsKt.last(list4)).LIZIZ;
                                }
                            } else {
                                j = ((C0GNZ) list4.get(0)).LIZIZ;
                            }
                        }
                        if (list5 != null && !list5.isEmpty()) {
                            if (list5.size() == 1) {
                                j3 = ((C0GNZ) list5.get(0)).LIZIZ;
                            } else {
                                int i2 = C0GNY.LIZ[c418670GNa.LJ.ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        j2 = -9223372036854775805L;
                                    } else {
                                        j3 = ((C0GNZ) CollectionsKt___CollectionsKt.last(list5)).LIZIZ;
                                    }
                                } else {
                                    j3 = ((C0GNZ) list5.get(0)).LIZIZ;
                                }
                            }
                            if (j3 < j && !c418670GNa.LJI) {
                                if (c418670GNa.LJFF) {
                                    j2 = 0;
                                } else {
                                    j2 = -9223372036854775803L;
                                }
                            } else {
                                j2 = j3 - j;
                            }
                        } else {
                            j2 = -9223372036854775804L;
                        }
                    }
                    if (c418670GNa.LJI) {
                        if (c418670GNa.LJII && C04TE.LIZ.contains(Long.valueOf(j2))) {
                            arrayList.add(c418670GNa.LIZ);
                        }
                    } else if (c418670GNa.LJII && j2 < 0) {
                        arrayList.add(c418670GNa.LIZ);
                    }
                    linkedHashMap.put(c418670GNa.LIZ, Long.valueOf(j2));
                }
                if (!arrayList.isEmpty()) {
                    LIZ(str, c0gng, "invalid_step_name", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                if ((!z && linkedHashMap == null) || !c0gng.LJIIIIZZ().containsKey(str)) {
                    return;
                }
                final LinkedHashMap linkedHashMap3 = linkedHashMap;
                CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor$report$innerReport$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        List<C0GNQ> listInvoke;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        Map<String, Long> map = linkedHashMap3;
                        if (map != null) {
                            boolean z4 = z2;
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            for (Map.Entry<String, Long> entry : map.entrySet()) {
                                if (z4 || !C04TE.LIZ.contains(entry.getValue())) {
                                    linkedHashMap4.put(entry.getKey(), entry.getValue());
                                }
                            }
                            for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                                creativeMobEvent.appendParam((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
                            }
                        }
                        List<C0GNQ> list6 = c0gng.LJIIIZ().get(str);
                        if (list6 != null) {
                            for (C0GNQ c0gnq : list6) {
                                creativeMobEvent.appendParam(c0gnq.LIZ, c0gnq.LIZIZ);
                            }
                        }
                        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                        String str3 = str;
                        C0GNG c0gng2 = c0gng;
                        Lazy lazy = AIGCPerfMonitor.LIZJ;
                        Object obj2 = ((HashMap) lazy.getValue()).get(str3);
                        Boolean bool = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj2, bool)) {
                            List<C0GNQ> list7 = c0gng2.LIZIZ().get(str3);
                            if (list7 != null) {
                                list7.add(new C0GNQ("cold_start", "0"));
                            }
                        } else {
                            List<C0GNQ> list8 = c0gng2.LIZIZ().get(str3);
                            if (list8 != null) {
                                list8.add(new C0GNQ("cold_start", ProfileManager.VERSION));
                            }
                            ((HashMap) lazy.getValue()).put(str3, bool);
                        }
                        List<C0GNQ> list9 = c0gng.LIZIZ().get(str);
                        if (list9 != null) {
                            for (C0GNQ c0gnq2 : list9) {
                                creativeMobEvent.appendParam(c0gnq2.LIZ, c0gnq2.LIZIZ);
                            }
                        }
                        Function1<C0GNP, List<C0GNQ>> function1LJIIJ = c0gng.LJIIJ();
                        if (function1LJIIJ != null && (listInvoke = function1LJIIJ.invoke(new C0GNP(str))) != null) {
                            for (C0GNQ c0gnq3 : listInvoke) {
                                creativeMobEvent.appendParam(c0gnq3.LIZ, c0gnq3.LIZIZ);
                            }
                        }
                        for (C0GNQ c0gnq4 : list) {
                            creativeMobEvent.appendParam(c0gnq4.LIZ, c0gnq4.LIZIZ);
                        }
                        Map<String, Integer> map2 = c0gng.LJIILJJIL().get(str);
                        if (map2 != null) {
                            for (Map.Entry<String, Integer> entry3 : map2.entrySet()) {
                                creativeMobEvent.appendParam(entry3.getKey(), entry3.getValue().intValue());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" not_add_path_steps_config");
            LJFF(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" no_step_info_when_report");
            LJFF(StringBuilderCache.release(sb2));
        }
        linkedHashMap = null;
        if (!z) {
        }
        final Map<String, Long> linkedHashMap32 = linkedHashMap;
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor$report$innerReport$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                List<C0GNQ> listInvoke;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Map<String, Long> map = linkedHashMap32;
                if (map != null) {
                    boolean z4 = z2;
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    for (Map.Entry<String, Long> entry : map.entrySet()) {
                        if (z4 || !C04TE.LIZ.contains(entry.getValue())) {
                            linkedHashMap4.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                        creativeMobEvent.appendParam((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
                    }
                }
                List<C0GNQ> list6 = c0gng.LJIIIZ().get(str);
                if (list6 != null) {
                    for (C0GNQ c0gnq : list6) {
                        creativeMobEvent.appendParam(c0gnq.LIZ, c0gnq.LIZIZ);
                    }
                }
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                String str3 = str;
                C0GNG c0gng2 = c0gng;
                Lazy lazy = AIGCPerfMonitor.LIZJ;
                Object obj2 = ((HashMap) lazy.getValue()).get(str3);
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(obj2, bool)) {
                    List<C0GNQ> list7 = c0gng2.LIZIZ().get(str3);
                    if (list7 != null) {
                        list7.add(new C0GNQ("cold_start", "0"));
                    }
                } else {
                    List<C0GNQ> list8 = c0gng2.LIZIZ().get(str3);
                    if (list8 != null) {
                        list8.add(new C0GNQ("cold_start", ProfileManager.VERSION));
                    }
                    ((HashMap) lazy.getValue()).put(str3, bool);
                }
                List<C0GNQ> list9 = c0gng.LIZIZ().get(str);
                if (list9 != null) {
                    for (C0GNQ c0gnq2 : list9) {
                        creativeMobEvent.appendParam(c0gnq2.LIZ, c0gnq2.LIZIZ);
                    }
                }
                Function1<C0GNP, List<C0GNQ>> function1LJIIJ = c0gng.LJIIJ();
                if (function1LJIIJ != null && (listInvoke = function1LJIIJ.invoke(new C0GNP(str))) != null) {
                    for (C0GNQ c0gnq3 : listInvoke) {
                        creativeMobEvent.appendParam(c0gnq3.LIZ, c0gnq3.LIZIZ);
                    }
                }
                for (C0GNQ c0gnq4 : list) {
                    creativeMobEvent.appendParam(c0gnq4.LIZ, c0gnq4.LIZIZ);
                }
                Map<String, Integer> map2 = c0gng.LJIILJJIL().get(str);
                if (map2 != null) {
                    for (Map.Entry<String, Integer> entry3 : map2.entrySet()) {
                        creativeMobEvent.appendParam(entry3.getKey(), entry3.getValue().intValue());
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r15, X.C0GNG r16, boolean r17, java.util.List r18, boolean r19, java.lang.String... r20) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor.LIZLLL(java.lang.String, X.0GNG, boolean, java.util.List, boolean, java.lang.String[]):void");
    }
}
