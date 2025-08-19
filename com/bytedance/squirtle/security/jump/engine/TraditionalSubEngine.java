package com.bytedance.squirtle.security.jump.engine;

import X.C1235250i8m;
import X.C1236200iAJ;
import X.C1236350iAY;
import X.C1236380iAb;
import X.C1236410iAe;
import X.C1236490iAm;
import X.C1236510iAo;
import X.C1236610iAy;
import X.C1236790iBG;
import X.C471630IUs;
import X.InterfaceC1236470iAk;
import X.InterfaceC1236670iB4;
import Y.AComparatorS65S0000000_11;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.api.JudgeType;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS301S0300000_27;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class TraditionalSubEngine implements InterfaceC1236470iAk {
    public static final /* synthetic */ int LIZIZ = 0;
    public Map<JudgeType, ? extends InterfaceC1236670iB4> LIZ = MapsKt__MapsKt.emptyMap();

    @Override // X.InterfaceC1236470iAk
    public final int getType() {
        return 1;
    }

    public static final class ScanTask implements Callable<C1236200iAJ> {
        public final List<C1236410iAe> a = new ArrayList();
        public C1236790iBG b;
        public final List<InterfaceC1236670iB4> c;
        public final Map<String, String> d;

        @Override // java.util.concurrent.Callable
        public final C1236200iAJ call() {
            return new C1236200iAJ(LIZ(0, 0), this.b, this.a, null, 24);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ScanTask(List<? extends InterfaceC1236670iB4> list, Map<String, String> map) {
            this.c = list;
            this.d = map;
        }

        public final int LIZ(int i, int i2) {
            if (i2 < this.c.size() && !Thread.interrupted()) {
                InterfaceC1236670iB4 interfaceC1236670iB4 = this.c.get(i2);
                if (interfaceC1236670iB4.LIZ(i)) {
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("judge_scan_");
                        sb.append(C1236510iAo.LIZ(interfaceC1236670iB4.LIZIZ()));
                        C1236410iAe c1236410iAe = (C1236410iAe) C1236350iAY.LIZIZ(StringBuilderCache.release(sb), null, new ALambdaS552S0200000_27(this, interfaceC1236670iB4, 10));
                        if (c1236410iAe != null) {
                            ((ArrayList) this.a).add(c1236410iAe);
                            if (interfaceC1236670iB4.LIZIZ() != JudgeType.TYPE_WHITE_CHECK && interfaceC1236670iB4.LIZIZ() != JudgeType.TYPE_PRECISION_CHECK) {
                                i = RangesKt___RangesKt.coerceAtLeast(c1236410iAe.LIZIZ, i);
                                this.b = c1236410iAe.LIZJ;
                            } else {
                                int i3 = c1236410iAe.LIZIZ;
                                if (i3 == 100) {
                                    return i3;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.eng.TraditionalSubEngine$ScanTask", "scanRisk", "java/lang/Throwable", ProfileManager.VERSION);
                        C1235250i8m.LIZ("TraditionalSubEngine", "scanRisk: ", th);
                    }
                }
                return LIZ(i, i2 + 1);
            }
            return i;
        }
    }

    @Override // X.InterfaceC1236470iAk
    public final void LIZ(C1236490iAm c1236490iAm) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JudgeType judgeType = JudgeType.TYPE_PROBE_CHECK;
        final List<C471630IUs> listLJIIJ = c1236490iAm.LJIIJ();
        linkedHashMap.put(judgeType, new InterfaceC1236670iB4(listLJIIJ) { // from class: X.0iB9
            public final List<C471630IUs> LIZ;

            @Override // X.InterfaceC1236670iB4
            public final boolean LIZ(int i) {
                if (i != 0) {
                    return 100 <= i && 899 >= i;
                }
                return true;
            }

            @Override // X.InterfaceC1236670iB4
            public final JudgeType LIZIZ() {
                return JudgeType.TYPE_PROBE_CHECK;
            }

            {
                this.LIZ = CollectionsKt___CollectionsKt.sortedWith(listLJIIJ, new AComparatorS65S0000000_11(2));
            }

            /* JADX WARN: Removed duplicated region for block: B:89:0x0039 A[SYNTHETIC] */
            @Override // X.InterfaceC1236670iB4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1236410iAe LIZJ(java.util.Map<java.lang.String, java.lang.String> r15) {
                /*
                    Method dump skipped, instructions count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1236720iB9.LIZJ(java.util.Map):X.0iAe");
            }
        });
        linkedHashMap.put(JudgeType.TYPE_PRECISION_CHECK, new InterfaceC1236670iB4() { // from class: X.0iB7
            @Override // X.InterfaceC1236670iB4
            public final boolean LIZ(int i) {
                if (i != 0) {
                    return 100 <= i && 899 >= i;
                }
                return true;
            }

            @Override // X.InterfaceC1236670iB4
            public final JudgeType LIZIZ() {
                return JudgeType.TYPE_PRECISION_CHECK;
            }

            @Override // X.InterfaceC1236670iB4
            public final C1236410iAe LIZJ(Map<String, String> map) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = map.get("cert_token");
                if (str != null) {
                    AtomicBoolean atomicBoolean = C1236480iAl.LIZ;
                    C1236740iBB c1236740iBBLIZ = C1236480iAl.LIZ(str);
                    String str2 = map.get("cert_control");
                    if (str2 == null || c1236740iBBLIZ == null || Intrinsics.areEqual(str2, "dynamic") || Intrinsics.areEqual(str2, "internal")) {
                        return null;
                    }
                    if (LIZLLL(map.get("scheme"), c1236740iBBLIZ.LJIIIIZZ())) {
                        return LJ(jCurrentTimeMillis, map.get("scheme"));
                    }
                    if (LIZLLL(map.get("scheme_to_host"), c1236740iBBLIZ.LJ())) {
                        return LJ(jCurrentTimeMillis, map.get("host"));
                    }
                    if (LIZLLL(map.get("scheme_to_path"), c1236740iBBLIZ.LJI())) {
                        return LJ(jCurrentTimeMillis, map.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
                    }
                    if (LIZLLL(map.get("url"), c1236740iBBLIZ.LJIIIZ())) {
                        return LJ(jCurrentTimeMillis, map.get("url"));
                    }
                    if (LIZLLL(map.get("action"), c1236740iBBLIZ.LIZ())) {
                        return LJ(jCurrentTimeMillis, map.get("action"));
                    }
                    if (LIZLLL(map.get("target_pkg"), c1236740iBBLIZ.LJII())) {
                        return LJ(jCurrentTimeMillis, map.get("target_pkg"));
                    }
                    return new C1236410iAe(JudgeType.TYPE_PRECISION_CHECK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))), 4);
                }
                return null;
            }

            public static boolean LIZLLL(String str, List list) {
                if (str == null || str.length() == 0 || list == null || list.isEmpty()) {
                    return false;
                }
                return list.contains(str);
            }

            public static C1236410iAe LJ(long j, String str) {
                JudgeType judgeType2 = JudgeType.TYPE_PRECISION_CHECK;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - j));
                if (str == null) {
                    str = "";
                }
                pairArr[1] = TuplesKt.to("hit_strategy", str);
                return new C1236410iAe(judgeType2, 100, null, MapsKt__MapsKt.mutableMapOf(pairArr));
            }
        });
        JudgeType judgeType2 = JudgeType.TYPE_WHITE_CHECK;
        final Map<String, List<String>> mapLJIJ = c1236490iAm.LJIJ();
        linkedHashMap.put(judgeType2, new InterfaceC1236670iB4(mapLJIJ) { // from class: X.0iBA
            public final List<String> LIZ;
            public final Map<String, List<String>> LIZIZ;

            @Override // X.InterfaceC1236670iB4
            public final boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1236670iB4
            public final JudgeType LIZIZ() {
                return JudgeType.TYPE_WHITE_CHECK;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                String str;
                this.LIZIZ = mapLJIJ;
                ArrayList arrayList = new ArrayList();
                this.LIZ = arrayList;
                try {
                    if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        AtomicBoolean atomicBoolean = C1236480iAl.LIZ;
                        Context context = C1236480iAl.LIZJ;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        String packageName = context.getPackageName();
                        Intrinsics.checkExpressionValueIsNotNull(packageName, "context.packageName");
                        arrayList.add(packageName);
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.MAIN");
                        intent.addCategory("android.intent.category.LAUNCHER");
                        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 128);
                        if (resolveInfoResolveActivity != null && (str = resolveInfoResolveActivity.resolvePackageName) != null) {
                            arrayList.add(str);
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.jud.WhiteListJudge", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
            @Override // X.InterfaceC1236670iB4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1236410iAe LIZJ(java.util.Map<java.lang.String, java.lang.String> r10) {
                /*
                    r9 = this;
                    long r3 = java.lang.System.currentTimeMillis()
                    java.lang.String r0 = "target_pkg"
                    java.lang.Object r2 = r10.get(r0)
                    java.lang.String r2 = (java.lang.String) r2
                    r8 = 0
                    r1 = 1
                    if (r2 == 0) goto L25
                    int r0 = r2.length()
                    if (r0 == 0) goto L25
                    java.util.List<java.lang.String> r0 = r9.LIZ
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    boolean r0 = r0.contains(r2)
                    if (r0 == 0) goto L25
                    X.0iAe r0 = LIZLLL(r3, r2)
                    return r0
                L25:
                    java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r9.LIZIZ
                    if (r0 == 0) goto Ldb
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto Ldb
                    java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r9.LIZIZ
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r7 = r0.iterator()
                L39:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Lbb
                    java.lang.Object r2 = r7.next()
                    java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                    java.lang.Object r6 = r2.getKey()
                    java.lang.String r6 = (java.lang.String) r6
                    int r5 = r6.hashCode()
                    r0 = 3208616(0x30f5a8, float:4.496229E-39)
                    if (r5 == r0) goto L9f
                    r0 = 3433509(0x346425, float:4.811371E-39)
                    if (r5 != r0) goto Lb0
                    java.lang.String r0 = "path"
                    boolean r0 = r6.equals(r0)
                    if (r0 == 0) goto Lb0
                    java.lang.String r0 = "scheme_to_path"
                    java.lang.Object r5 = r10.get(r0)
                    java.lang.String r5 = (java.lang.String) r5
                L69:
                    java.lang.Object r2 = r2.getValue()
                    java.util.List r2 = (java.util.List) r2
                    if (r5 == 0) goto L39
                    int r0 = r5.length()
                    if (r0 == 0) goto L39
                    boolean r0 = r2.isEmpty()
                    if (r0 != 0) goto L39
                    boolean r0 = r2.contains(r5)
                    if (r0 == 0) goto L39
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "internalScan matched with value="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", rules="
                    r1.append(r0)
                    r1.append(r2)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.0iAe r0 = LIZLLL(r3, r5)
                    return r0
                L9f:
                    java.lang.String r0 = "host"
                    boolean r0 = r6.equals(r0)
                    if (r0 == 0) goto Lb0
                    java.lang.String r0 = "scheme_to_host"
                    java.lang.Object r5 = r10.get(r0)
                    java.lang.String r5 = (java.lang.String) r5
                    goto L69
                Lb0:
                    java.lang.Object r0 = r2.getKey()
                    java.lang.Object r5 = r10.get(r0)
                    java.lang.String r5 = (java.lang.String) r5
                    goto L69
                Lbb:
                    X.0iAe r6 = new X.0iAe
                    com.bytedance.squirtle.security.jump.api.JudgeType r5 = com.bytedance.squirtle.security.jump.api.JudgeType.TYPE_WHITE_CHECK
                    kotlin.Pair[] r2 = new kotlin.Pair[r1]
                    long r0 = java.lang.System.currentTimeMillis()
                    long r0 = r0 - r3
                    java.lang.Long r1 = java.lang.Long.valueOf(r0)
                    java.lang.String r0 = "cost_time"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r2[r8] = r0
                    java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r2)
                    r0 = 4
                    r6.<init>(r5, r1, r0)
                    return r6
                Ldb:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1236730iBA.LIZJ(java.util.Map):X.0iAe");
            }

            public static C1236410iAe LIZLLL(long j, String str) {
                return new C1236410iAe(JudgeType.TYPE_WHITE_CHECK, 100, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("hit_strategy", str)));
            }
        });
        JudgeType judgeType3 = JudgeType.TYPE_UNCAUGHT_CHECK;
        final C1236610iAy c1236610iAyLJIILLIIL = c1236490iAm.LJIILLIIL();
        linkedHashMap.put(judgeType3, new InterfaceC1236670iB4(c1236610iAyLJIILLIIL) { // from class: X.0iB0
            public final C1236610iAy LIZ;

            @Override // X.InterfaceC1236670iB4
            public final boolean LIZ(int i) {
                return i == 0;
            }

            @Override // X.InterfaceC1236670iB4
            public final JudgeType LIZIZ() {
                return JudgeType.TYPE_UNCAUGHT_CHECK;
            }

            {
                this.LIZ = c1236610iAyLJIILLIIL;
            }

            @Override // X.InterfaceC1236670iB4
            public final C1236410iAe LIZJ(Map<String, String> map) {
                boolean z;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = map.get("cert_token");
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return new C1236410iAe(JudgeType.TYPE_UNCAUGHT_CHECK, this.LIZ.LIZ(), null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", String.valueOf(-2001))));
                }
                String str2 = map.get("cert_control");
                if (TextUtils.isEmpty(str2)) {
                    return new C1236410iAe(JudgeType.TYPE_UNCAUGHT_CHECK, this.LIZ.LIZLLL(), null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", String.valueOf(-2002))));
                }
                if (str2 != null) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != 97445748) {
                        if (iHashCode != 570410685) {
                            if (iHashCode == 2124767295 && str2.equals("dynamic")) {
                                return new C1236410iAe(JudgeType.TYPE_UNCAUGHT_CHECK, 100, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", String.valueOf(1001))));
                            }
                        } else if (str2.equals("internal")) {
                            return new C1236410iAe(JudgeType.TYPE_UNCAUGHT_CHECK, this.LIZ.LIZ(), null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", String.valueOf(-2001))));
                        }
                    } else if (str2.equals("fixed")) {
                        return new C1236410iAe(JudgeType.TYPE_UNCAUGHT_CHECK, this.LIZ.LIZJ(), null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", String.valueOf(-2003))));
                    }
                }
                return new C1236410iAe(JudgeType.TYPE_UNCAUGHT_CHECK, this.LIZ.LIZLLL(), null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", "unknown")));
            }
        });
        this.LIZ = linkedHashMap;
    }

    @Override // X.InterfaceC1236470iAk
    public final C1236200iAJ LIZIZ(C1236380iAb c1236380iAb) {
        Map map = (Map) C1236350iAY.LIZIZ("traditional_engine_generate_params", c1236380iAb, new ALambdaS858S0100000_27(c1236380iAb, 61));
        ArrayList arrayList = new ArrayList();
        for (JudgeType judgeType : JudgeType.values()) {
            InterfaceC1236670iB4 interfaceC1236670iB4 = this.LIZ.get(judgeType);
            if (interfaceC1236670iB4 != null) {
                arrayList.add(interfaceC1236670iB4);
            }
        }
        C1236200iAJ c1236200iAJ = (C1236200iAJ) C1236350iAY.LIZIZ("traditional_engine_valid_check", null, new ALambdaS301S0300000_27(this, arrayList, map, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("validCheckCall Params=");
        sb.append(map);
        sb.append(" RiskInfo=");
        sb.append(c1236200iAJ);
        StringBuilderCache.release(sb);
        return c1236200iAJ;
    }
}
