package com.ss.android.ugc.aweme.shortvideo.performance;

import X.C0QOZ;
import X.C0RK8;
import X.C1G59;
import X.C2317371Fga;
import X.C676870Qa2;
import X.C676890Qa4;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS7S1000100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PerfStepMonitor implements IPerfStepMonitor {
    public static final PerfStepMonitor LIZ = new PerfStepMonitor();
    public static final Map<String, List<C676870Qa2>> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(527));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(525));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(526));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(524));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(528));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(529));

    public static final class Builder implements IPerfStepMonitor.IBuilder {
        public final String LIZ;
        public final long LIZIZ;
        public final List<C676870Qa2> LIZJ;
        public final List<C0QOZ> LIZLLL;
        public final List<C676890Qa4> LJ;
        public Long LJFF;
        public boolean LJI;

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final long getCurrentTimeMs() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void pathEnd() throws Throwable {
            LIZ();
            PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
            PerfStepMonitor.LIZJ(this.LIZ, new String[0]);
            if (Intrinsics.areEqual(this.LIZ, "creative_tools_pref_path_record_first_frame")) {
                IPM.LIZ.LIZ(0L, "tool_perf_shoot", AFLambdaS371S0000000_16.get$arr$(212));
            }
        }

        public final void LIZ() {
            Map map;
            List list;
            this.LJI = true;
            if (!((ArrayList) this.LIZJ).isEmpty()) {
                PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
                String str = this.LIZ;
                List<C676870Qa2> list2 = this.LIZJ;
                List list3 = (List) ((LinkedHashMap) PerfStepMonitor.LIZIZ).get(str);
                if (list3 != null) {
                    list3.addAll(list2);
                }
            }
            if (!((ArrayList) this.LIZLLL).isEmpty()) {
                PerfStepMonitor perfStepMonitor2 = PerfStepMonitor.LIZ;
                String str2 = this.LIZ;
                List<C0QOZ> list4 = this.LIZLLL;
                if (PerfStepMonitor.LIZIZ().containsKey(str2) && (list = (List) PerfStepMonitor.LIZIZ().get(str2)) != null) {
                    list.addAll(list4);
                }
            }
            if (true ^ ((ArrayList) this.LJ).isEmpty()) {
                PerfStepMonitor perfStepMonitor3 = PerfStepMonitor.LIZ;
                String str3 = this.LIZ;
                List<C676890Qa4> list5 = this.LJ;
                Lazy lazy = PerfStepMonitor.LIZLLL;
                if (((Map) lazy.getValue()).containsKey(str3) && (map = (Map) ((Map) lazy.getValue()).get(str3)) != null) {
                    Iterator it = ((ArrayList) list5).iterator();
                    while (it.hasNext()) {
                        C676890Qa4 c676890Qa4 = (C676890Qa4) it.next();
                        Integer num = (Integer) map.get(c676890Qa4.LIZ);
                        if (num != null) {
                            map.put(c676890Qa4.LIZ, Integer.valueOf(num.intValue() + c676890Qa4.LIZIZ));
                        } else {
                            map.put(c676890Qa4.LIZ, Integer.valueOf(c676890Qa4.LIZIZ));
                        }
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void time(long j) {
            this.LJFF = Long.valueOf(j);
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void finishFlag(String flagName) {
            long jLongValue;
            Intrinsics.checkNotNullParameter(flagName, "flagName");
            List<C676870Qa2> list = this.LIZJ;
            Long l = this.LJFF;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = this.LIZIZ;
            }
            ((ArrayList) list).add(new C676870Qa2(flagName, jLongValue));
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void params(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            List<C0QOZ> list = this.LIZLLL;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new C0QOZ(entry.getKey(), entry.getValue()));
            }
            ((ArrayList) list).addAll(arrayList);
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void pathEndWait(String... waitEndStepNames) throws Throwable {
            Intrinsics.checkNotNullParameter(waitEndStepNames, "waitEndStepNames");
            LIZ();
            PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
            PerfStepMonitor.LIZJ(this.LIZ, (String[]) Arrays.copyOf(waitEndStepNames, waitEndStepNames.length));
            if (Intrinsics.areEqual(this.LIZ, "creative_tools_pref_path_record_first_frame")) {
                IPM.LIZ.LIZ(0L, "tool_perf_shoot", AFLambdaS371S0000000_16.get$arr$(213));
            }
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void count(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((ArrayList) this.LJ).add(new C676890Qa4(key, i));
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void param(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ((ArrayList) this.LIZLLL).add(new C0QOZ(key, value));
        }

        public Builder(String pathName, long j) {
            Intrinsics.checkNotNullParameter(pathName, "pathName");
            this.LIZ = pathName;
            this.LIZIZ = j;
            this.LIZJ = new ArrayList();
            this.LIZLLL = new ArrayList();
            this.LJ = new ArrayList();
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void param(String key, boolean z) {
            String str;
            Intrinsics.checkNotNullParameter(key, "key");
            List<C0QOZ> list = this.LIZLLL;
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            ((ArrayList) list).add(new C0QOZ(key, str));
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void paramJsonString(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            List<C0QOZ> list = this.LIZLLL;
            String json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, value);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            ((ArrayList) list).add(new C0QOZ(key, json));
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void step(String stepPointName, Long l) {
            long jLongValue;
            Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
            if (l == null && (l = this.LJFF) == null) {
                jLongValue = this.LIZIZ;
            } else {
                jLongValue = l.longValue();
            }
            ((ArrayList) this.LIZJ).add(new C676870Qa2(stepPointName, jLongValue));
            if (Intrinsics.areEqual(this.LIZ, "creative_tools_pref_path_record_first_frame")) {
                IPM.LIZ.LIZ(0L, "tool_perf_shoot", new ALambdaS7S1000100_16(stepPointName, jLongValue, 0));
            }
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void param(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((ArrayList) this.LIZLLL).add(new C0QOZ(key, String.valueOf(i)));
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void param(String key, long j) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((ArrayList) this.LIZLLL).add(new C0QOZ(key, String.valueOf(j)));
        }

        @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor.IBuilder
        public final void param(String key, double d) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((ArrayList) this.LIZLLL).add(new C0QOZ(key, String.valueOf(d)));
        }
    }

    public static Map LIZIZ() {
        return (Map) LIZJ.getValue();
    }

    public static void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerfStepMonitor:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        C1G59.LJI(C0RK8.LIZIZ, strRelease);
        Throwable th = new Throwable(strRelease);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strRelease);
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor
    public final void path(String pathName, Function1<? super IPerfStepMonitor.IBuilder, Unit> builder) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        path(pathName, 0L, builder);
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor
    public final void pathStart(final String pathName, final Function1<? super IPerfStepMonitor.IBuilder, Unit> builder) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((Handler) LJII.getValue()).post(new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor.pathStart.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
                String str = pathName;
                Map<String, List<C676870Qa2>> map = PerfStepMonitor.LIZIZ;
                List list = (List) ((LinkedHashMap) map).get(str);
                if (list != null && !list.isEmpty()) {
                    PerfStepMonitor.LIZ(str, "has_step_info_before_path_start", ((C676870Qa2) CollectionsKt___CollectionsKt.last(list)).LIZ);
                }
                map.put(str, new ArrayList());
                PerfStepMonitor.LIZIZ().put(str, new ArrayList());
                ((Map) PerfStepMonitor.LIZLLL.getValue()).put(str, new LinkedHashMap());
                if (Intrinsics.areEqual(pathName, "creative_tools_pref_path_record_first_frame")) {
                    IPM.LIZ.LIZ(0L, "tool_perf_shoot", AFLambdaS371S0000000_16.get$arr$(214));
                }
                Builder builder2 = new Builder(pathName, jCurrentTimeMillis);
                builder.invoke(builder2);
                if (!builder2.LJI) {
                    builder2.LIZ();
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r20, java.lang.String... r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor.LIZJ(java.lang.String, java.lang.String[]):void");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor
    public final void end(String pathName, String stepPointName, Long l) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
        path(pathName, new ALambdaS141S1100000_16(stepPointName, l, 27));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor
    public final void path(final String pathName, long j, final Function1<? super IPerfStepMonitor.IBuilder, Unit> builder) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((Handler) LJII.getValue()).postDelayed(new Runnable() { // from class: X.0Qa3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
                if (PerfStepMonitor.LIZIZ.containsKey(pathName)) {
                    PerfStepMonitor.Builder builder2 = new PerfStepMonitor.Builder(pathName, jCurrentTimeMillis);
                    builder.invoke(builder2);
                    if (!builder2.LJI) {
                        builder2.LIZ();
                    }
                }
            }
        }, j);
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor
    public final void start(String pathName, String stepPointName, Long l) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
        pathStart(pathName, new ALambdaS141S1100000_16(stepPointName, l, 29));
    }

    @Override // com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor
    public final void step(String pathName, String stepPointName, Long l) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepPointName, "stepPointName");
        path(pathName, new ALambdaS141S1100000_16(stepPointName, l, 30));
    }

    public static void LIZ(String str, String str2, String str3) {
        Lazy lazy = LJ;
        if (!((Map) lazy.getValue()).containsKey(str)) {
            ((Map) lazy.getValue()).put(str, new ArrayList());
        }
        List list = (List) ((Map) lazy.getValue()).get(str);
        if (list != null) {
            list.add(new C0QOZ(str2, str3));
        }
    }
}
