package com.bytedance.squirtle.security.sfw.scene;

import X.C0GE1;
import X.C1233410i5o;
import X.C1233460i5t;
import X.C1233470i5u;
import X.C1233630i6A;
import X.C1233670i6E;
import X.C1235080i8V;
import X.C1235170i8e;
import X.C1235190i8g;
import X.C1235200i8h;
import X.C1235250i8m;
import X.C1235280i8p;
import X.C1235290i8q;
import X.C470630IQw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.squirtle.security.sfw.SFWModuleName;
import com.bytedance.squirtle.security.sfw.monitor.PerformanceMetrics;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS94S1300000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class SceneIdentifyHelper {
    public final C1235170i8e LIZ;
    public final C1235080i8V LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0GE2] */
    public final List<String> LIZIZ(SFWModuleName sFWModuleName) {
        Unit unit;
        final ArrayList arrayList = new ArrayList();
        try {
            final C1233670i6E c1233670i6ELIZ = this.LIZ.LIZ();
            try {
                if (c1233670i6ELIZ != null) {
                    try {
                        C1235190i8g c1235190i8g = PerformanceMetrics.LIZ;
                        C1235200i8h c1235200i8hLJ = PerformanceMetrics.LJ(new Function0<Integer>() { // from class: com.bytedance.squirtle.security.sfw.scene.SceneIdentifyHelper$identifyForAll$result$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Integer invoke() {
                                String string;
                                int i = 2;
                                char c = 0;
                                Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("BD", c1233670i6ELIZ), TuplesKt.to("NULL", null));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                Map<String, C1235290i8q> map = this.this$0.LIZIZ.LIZLLL;
                                if (map != null) {
                                    for (Map.Entry<String, C1235290i8q> entry : map.entrySet()) {
                                        if (C1235280i8p.LIZ(entry.getValue(), mapMapOf)) {
                                            arrayList.add(entry.getKey());
                                            Map<String, List<String>> mapLIZLLL = entry.getValue().LIZLLL();
                                            if (mapLIZLLL != null) {
                                                for (Object obj : mapLIZLLL.keySet()) {
                                                    Object objEmptySet = linkedHashMap.get(obj);
                                                    if (objEmptySet == null) {
                                                        objEmptySet = SetsKt__SetsKt.emptySet();
                                                        linkedHashMap.put(obj, objEmptySet);
                                                    }
                                                    Set set = (Set) objEmptySet;
                                                    List<String> list = mapLIZLLL.get(obj);
                                                    if (list == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    linkedHashMap.put(obj, SetsKt___SetsKt.plus(set, (Iterable) list));
                                                }
                                            }
                                            Map<String, C470630IQw> mapLIZIZ = entry.getValue().LIZIZ();
                                            if (mapLIZIZ != null) {
                                                for (Object obj2 : mapLIZIZ.keySet()) {
                                                    C470630IQw c470630IQw = mapLIZIZ.get(obj2);
                                                    if (c470630IQw == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    Pair pair = new Pair(obj2, c470630IQw.LIZ());
                                                    Object objEmptySet2 = linkedHashMap2.get(pair);
                                                    if (objEmptySet2 == null) {
                                                        objEmptySet2 = SetsKt__SetsKt.emptySet();
                                                        linkedHashMap2.put(pair, objEmptySet2);
                                                    }
                                                    Set set2 = (Set) objEmptySet2;
                                                    C470630IQw c470630IQw2 = mapLIZIZ.get(obj2);
                                                    if (c470630IQw2 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    linkedHashMap2.put(pair, SetsKt___SetsKt.plus(set2, (Iterable) c470630IQw2.LIZJ()));
                                                }
                                            }
                                        }
                                    }
                                }
                                int size = arrayList.size();
                                List list2 = arrayList;
                                StringBuilder sb = StringBuilderCache.get();
                                SceneIdentifyHelper sceneIdentifyHelper = this.this$0;
                                C1233670i6E c1233670i6E = c1233670i6ELIZ;
                                sceneIdentifyHelper.getClass();
                                String string2 = "";
                                if (c1233670i6E == null) {
                                    string = "";
                                } else {
                                    Object objLIZ = C1233630i6A.LIZ.LIZ(CollectionsKt__CollectionsKt.listOf(c1233670i6E, 50), null);
                                    StringBuilder sb2 = new StringBuilder();
                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                        String str = (String) entry2.getKey();
                                        Set<String> set3 = (Set) entry2.getValue();
                                        C1233460i5t c1233460i5t = C1233460i5t.LIZ;
                                        Object[] objArr = new Object[i];
                                        objArr[c] = objLIZ;
                                        objArr[1] = str;
                                        Object objLIZ2 = c1233460i5t.LIZ(CollectionsKt__CollectionsKt.listOf(objArr), null);
                                        if (objLIZ2 != null) {
                                            for (String str2 : set3) {
                                                C1233410i5o c1233410i5o = C1233410i5o.LIZ;
                                                Object[] objArr2 = new Object[i];
                                                objArr2[0] = objLIZ2;
                                                objArr2[1] = str2;
                                                Object objLIZ3 = c1233410i5o.LIZ(CollectionsKt__CollectionsKt.listOf(objArr2), null);
                                                if (objLIZ3 != null) {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append(str);
                                                    sb3.append('_');
                                                    sb3.append(str2);
                                                    sb3.append(':');
                                                    sb3.append(objLIZ3);
                                                    sb3.append(',');
                                                    sb2.append(StringBuilderCache.release(sb3));
                                                }
                                                i = 2;
                                            }
                                        }
                                        c = 0;
                                    }
                                    string = sb2.toString();
                                    Intrinsics.checkExpressionValueIsNotNull(string, "targets.toString()");
                                }
                                sb.append(string);
                                SceneIdentifyHelper sceneIdentifyHelper2 = this.this$0;
                                C1233670i6E c1233670i6E2 = c1233670i6ELIZ;
                                sceneIdentifyHelper2.getClass();
                                if (c1233670i6E2 != null) {
                                    Object objLIZ4 = C1233630i6A.LIZ.LIZ(CollectionsKt__CollectionsKt.listOf(c1233670i6E2, 50), null);
                                    StringBuilder sb4 = new StringBuilder();
                                    Map<String, ?> mapMapOf2 = MapsKt__MapsKt.mapOf(TuplesKt.to("BD", objLIZ4), TuplesKt.to("NULL", null));
                                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                                        Pair pair2 = (Pair) entry3.getKey();
                                        Set<String> set4 = (Set) entry3.getValue();
                                        Object objLIZJ = SecRulerAdapter.LIZJ.LIZJ((String) pair2.getSecond(), mapMapOf2);
                                        if ((objLIZJ instanceof C1233470i5u) && objLIZJ != null) {
                                            for (String str3 : set4) {
                                                Object objLIZ5 = C1233410i5o.LIZ.LIZ(CollectionsKt__CollectionsKt.listOf(objLIZJ, str3), null);
                                                if (objLIZ5 != null) {
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append((String) pair2.getFirst());
                                                    sb5.append('_');
                                                    sb5.append(str3);
                                                    sb5.append(':');
                                                    sb5.append(objLIZ5);
                                                    sb5.append(',');
                                                    sb4.append(StringBuilderCache.release(sb5));
                                                }
                                            }
                                        }
                                    }
                                    string2 = sb4.toString();
                                    Intrinsics.checkExpressionValueIsNotNull(string2, "targets.toString()");
                                }
                                sb.append(string2);
                                list2.add(StringBuilderCache.release(sb));
                                return Integer.valueOf(size);
                            }
                        });
                        int iIntValue = ((Number) c1235200i8hLJ.LIZIZ).intValue();
                        long j = c1235200i8hLJ.LIZ;
                        String value = sFWModuleName.getValue();
                        AtomicInteger atomicInteger = ThreadUtils.LIZ;
                        PerformanceMetrics.LIZ(new Object("identify_all", iIntValue, j, ThreadUtils.LIZ() ? 1 : 0, value) { // from class: X.0GE2

                            @SerializedName("type")
                            public String LIZ;

                            @SerializedName("rule_nums")
                            public int LIZIZ;

                            @SerializedName("identify_cost")
                            public long LIZJ;

                            @SerializedName("is_main_thread")
                            public int LIZLLL;

                            @SerializedName("from_source")
                            public String LJ;

                            public final Object[] LIZ() {
                                return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (obj instanceof C0GE2) {
                                    return CheckNpe.checkEqual(((C0GE2) obj).LIZ(), LIZ());
                                }
                                return false;
                            }

                            public final int hashCode() {
                                return Objects.hash(LIZ());
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("FullSceneIdentifyPerfEvent:%s,%s,%s,%s,%s", LIZ());
                            }

                            {
                                this.LIZ = str;
                                this.LIZIZ = iIntValue;
                                this.LIZJ = j;
                                this.LIZLLL = i;
                                this.LJ = value;
                            }
                        });
                        this.LIZ.LIZJ();
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper", "identifyForAll", "java/lang/Throwable", ProfileManager.VERSION);
                            C1235250i8m.LIZ("SceneIdentifyHelper", "identifyForAll", th);
                            this.LIZ.LIZJ();
                            unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            try {
                                this.LIZ.LIZJ();
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                throw th2;
                            } finally {
                                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper", "identifyForAll", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                    Result.m1866constructorimpl(unit);
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            } catch (Throwable th3) {
                return arrayList;
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper", "identifyForAll", "java/lang/Throwable", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public SceneIdentifyHelper(C1235170i8e c1235170i8e, C1235080i8V c1235080i8V) {
        this.LIZ = c1235170i8e;
        this.LIZIZ = c1235080i8V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(C1233670i6E c1233670i6E, String str) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        C1235190i8g c1235190i8g = PerformanceMetrics.LIZ;
        C1235200i8h c1235200i8hLJ = PerformanceMetrics.LJ(new ALambdaS94S1300000_27(this, c1233670i6E, str, booleanRef, 0));
        long j = c1235200i8hLJ.LIZ;
        boolean z = booleanRef.element;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        boolean zLIZ = ThreadUtils.LIZ();
        PerformanceMetrics.LIZLLL(new C0GE1("identify_scene", str, 0, linkedHashMap, j, zLIZ ? 1 : 0, z ? 1 : 0), this.LIZ);
        return ((Boolean) c1235200i8hLJ.LIZIZ).booleanValue();
    }
}
