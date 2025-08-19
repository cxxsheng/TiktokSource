package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import X.C457880Hqh;
import X.C997103oM;
import Y.AComparatorS72S0000000_19;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes13.dex */
public final class PluginOrderAlgo {
    public static final PluginOrderAlgo LIZ = new PluginOrderAlgo();
    public static final String LIZIZ = "plugin_order_algo_saves";
    public static final int LIZJ = 15;
    public static final double LIZLLL = 0.4d;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(821));
    public static final ConcurrentHashMap<String, Long> LJFF = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LJI = new ConcurrentHashMap<>();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(789));
    public static final ConcurrentHashSet<String> LJIIIIZZ = new ConcurrentHashSet<>();
    public static final com.ss.android.ugc.effectmanager.common.ConcurrentHashSet<String> LJIIIZ = new com.ss.android.ugc.effectmanager.common.ConcurrentHashSet<>();

    public static Keva LIZ() {
        Keva keva = (Keva) LJ.getValue();
        if (keva == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LIZIZ, 1);
        }
        return keva;
    }

    public static void LJ(final List pNames) {
        Intrinsics.checkNotNullParameter(pNames, "pNames");
        if ((pNames instanceof Collection) && pNames.isEmpty()) {
            return;
        }
        Iterator it = pNames.iterator();
        while (it.hasNext()) {
            if (!LJIIIIZZ.contains(it.next())) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
                Task.callInBackground(new Callable() { // from class: X.0UqY
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
                        List<String> list = pNames;
                        long j = jCurrentTimeMillis;
                        pluginOrderAlgo.getClass();
                        Keva kevaLIZ = PluginOrderAlgo.LIZ();
                        if (kevaLIZ != null) {
                            ConcurrentHashSet<String> concurrentHashSet = PluginOrderAlgo.LJIIIIZZ;
                            if (!concurrentHashSet.containsAll(list)) {
                                synchronized (concurrentHashSet) {
                                    if (!concurrentHashSet.containsAll(list)) {
                                        concurrentHashSet.addAll(list);
                                        for (String str : list) {
                                            PluginOrderAlgo.LIZ.getClass();
                                            PluginOrderAlgo.LJFF(j, kevaLIZ, str);
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
    }

    public static int LIZIZ(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        int i;
        if (str == null || (concurrentHashMap = LJI) == null) {
            return 0;
        }
        Integer numValueOf = concurrentHashMap.get(str);
        if (numValueOf == null) {
            LIZ.getClass();
            Keva kevaLIZ = LIZ();
            if (kevaLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("USED_TIMES_");
                sb.append(str);
                i = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
            } else {
                i = 0;
            }
            numValueOf = Integer.valueOf(i);
            Integer numPutIfAbsent = concurrentHashMap.putIfAbsent(str, numValueOf);
            if (numPutIfAbsent != null) {
                numValueOf = numPutIfAbsent;
            }
        }
        Integer num = numValueOf;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZJ(java.lang.String r7) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r5 = com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo.LJFF
            java.lang.Object r1 = r5.get(r7)
            if (r1 != 0) goto L74
            com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo r0 = com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo.LIZ
            r0.getClass()
            com.bytedance.keva.Keva r4 = LIZ()
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r4 == 0) goto L69
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FIRST_ENTER_TIMING_STAMPS_"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6 = 0
            java.lang.String[] r0 = new java.lang.String[r6]
            java.lang.String[] r4 = r4.getStringArray(r1, r0)
            if (r4 == 0) goto L69
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r4.length
            r3.<init>(r0)
            int r2 = r4.length
        L38:
            if (r6 >= r2) goto L59
            r0 = r4[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L53
            long r0 = r0.longValue()
        L49:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            int r6 = r6 + 1
            goto L38
        L53:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L49
        L59:
            com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo r2 = com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo.LIZ
            double r0 = com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo.LIZLLL
            r2.getClass()
            long r0 = LIZLLL(r0, r3)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L6d
        L69:
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
        L6d:
            java.lang.Object r0 = r5.putIfAbsent(r7, r1)
            if (r0 == 0) goto L74
            r1 = r0
        L74:
            java.lang.String r0 = "getOrPut(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            long r0 = r1.longValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo.LIZJ(java.lang.String):long");
    }

    public static List LJI(Collection plugins) {
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(plugins, new AComparatorS72S0000000_19(57)));
        ArrayList arrayList = new ArrayList(plugins.size());
        ArrayList arrayList2 = new ArrayList(plugins.size());
        Iterator it = plugins.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (LIZIZ(str) == 0) {
                arrayList2.add(str);
            } else {
                arrayList.add(str);
            }
        }
        mutableList.clear();
        mutableList.addAll(arrayList);
        mutableList.addAll(arrayList2);
        arrayList.clear();
        arrayList2.clear();
        Iterator it2 = plugins.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (C457880Hqh.LJFF(str2) != -1) {
                arrayList2.add(str2);
            } else {
                arrayList.add(str2);
            }
        }
        mutableList.clear();
        mutableList.addAll(arrayList);
        mutableList.addAll(arrayList2);
        return mutableList;
    }

    public static long LIZLLL(double d, List list) {
        if (((ArrayList) list).isEmpty()) {
            return Long.MAX_VALUE;
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(list);
        double size = d * (listSorted.size() - 1);
        int iFloor = (int) Math.floor(size);
        double d2 = size - iFloor;
        int i = iFloor + 1;
        if (i == listSorted.size()) {
            return ((Number) listSorted.get(iFloor)).longValue();
        }
        return (long) (((1 - d2) * ((Number) listSorted.get(iFloor)).doubleValue()) + (d2 * ((Number) listSorted.get(i)).doubleValue()));
    }

    public static void LJFF(long j, Keva keva, String str) {
        long jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FIRST_ENTER_TIMING_STAMPS_");
        sb.append(str);
        String[] stringArray = keva.getStringArray(StringBuilderCache.release(sb), new String[0]);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FIRST_ENTER_TIMING_INDEX_");
        sb2.append(str);
        int iAbs = keva.getInt(StringBuilderCache.release(sb2), 0);
        if (stringArray.length <= iAbs) {
            iAbs = Math.abs(iAbs % LIZJ);
            Intrinsics.checkNotNull(stringArray);
            Object[] objArrCopyOf = Arrays.copyOf(stringArray, iAbs + 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            stringArray = (String[]) objArrCopyOf;
        }
        stringArray[iAbs] = String.valueOf(j);
        int i = (iAbs + 1) % LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FIRST_ENTER_TIMING_STAMPS_");
        sb3.append(str);
        keva.storeStringArrayJustDisk(StringBuilderCache.release(sb3), stringArray);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("FIRST_ENTER_TIMING_INDEX_");
        sb4.append(str);
        keva.storeInt(StringBuilderCache.release(sb4), i);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("USED_TIMES_");
        sb5.append(str);
        String strRelease = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("USED_TIMES_");
        sb6.append(str);
        keva.storeInt(strRelease, keva.getInt(StringBuilderCache.release(sb6), 0) + 1);
        ConcurrentHashMap<String, Long> concurrentHashMap = LJFF;
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str2 : stringArray) {
            Intrinsics.checkNotNull(str2);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            arrayList.add(Long.valueOf(jLongValue));
        }
        concurrentHashMap.put(str, Long.valueOf(LIZLLL(LIZLLL, arrayList)));
    }
}
