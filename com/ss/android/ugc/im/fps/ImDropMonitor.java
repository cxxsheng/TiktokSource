package com.ss.android.ugc.im.fps;

import X.AbstractC1738130vDs;
import X.C1710930uW0;
import X.C1710940uW1;
import X.C1721670unK;
import X.C1738170vDw;
import X.C1738180vDx;
import X.C1738190vDy;
import X.C1738210vE0;
import X.C1738240vE3;
import X.C580930Mjg;
import X.ChoreographerFrameCallbackC1738160vDv;
import Y.AComparatorS72S0000000_19;
import Y.AComparatorS78S0000000_25;
import Y.AComparatorS85S0000000_34;
import android.os.Looper;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class ImDropMonitor {
    public static AbstractC1738130vDs LIZLLL;
    public static volatile AbstractC1738130vDs LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static boolean LJIIJ;
    public static final List<Long> LIZ = new ArrayList();
    public static final List<C1710930uW0> LIZIZ = new ArrayList();
    public static final LinkedList<C1738210vE0> LIZJ = new LinkedList<>();
    public static List<Long> LJ = new ArrayList();
    public static List<C1710930uW0> LJFF = new ArrayList();
    public static List<C1738210vE0> LJI = new ArrayList();
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(745));
    public static final Looper LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(744));

    public static void LJII() {
        final ArrayList arrayList = new ArrayList();
        LinkedList<C1738210vE0> linkedList = LIZJ;
        synchronized (linkedList) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) linkedList, (Function1) new ALambdaS918S0100000_34(arrayList, (List<C1721670unK>) 897));
        }
        ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0vDz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (C1738210vE0 c1738210vE0 : arrayList) {
                    c1738210vE0.LIZ = "";
                    c1738210vE0.LIZIZ = 0L;
                    c1738210vE0.LIZJ = 0L;
                    ConcurrentLinkedDeque<C1738210vE0> concurrentLinkedDeque = C1738210vE0.LIZLLL;
                    synchronized (concurrentLinkedDeque) {
                        concurrentLinkedDeque.offer(c1738210vE0);
                    }
                }
            }
        });
    }

    public static C1738180vDx LIZ() {
        List<C1738210vE0> mutableList;
        String str;
        Map<String, String> map;
        DropType dropType;
        Map<String, String> mapInvoke;
        if (!LJ.isEmpty() && LIZLLL != null) {
            LinkedList<C1738210vE0> linkedList = LIZJ;
            synchronized (linkedList) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedList);
            }
            LJI = mutableList;
            List listSorted = CollectionsKt___CollectionsKt.sorted(LJ);
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(LJFF, new AComparatorS72S0000000_19(65));
            List<C1738210vE0> listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(LJI, new AComparatorS78S0000000_25(75));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith2, 10));
            for (C1738210vE0 c1738210vE0 : listSortedWith2) {
                long j = c1738210vE0.LIZJ;
                if (j == 0 || j <= c1738210vE0.LIZIZ) {
                    c1738210vE0.LIZJ = c1738210vE0.LIZIZ + (((Number) ImChatFpsReportUseDropFrameSettings.LIZLLL.getValue()).intValue() * 1000000);
                }
                arrayList.add(c1738210vE0);
            }
            long j2 = 1000000;
            long j3 = LJIIIZ / j2;
            ArrayList arrayList2 = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long j4 = 0;
            long j5 = 0;
            long j6 = 0;
            long j7 = 0;
            int i = 0;
            for (Object obj : listSorted) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                long jLongValue = ((Number) obj).longValue();
                if (i != 0) {
                    long jLongValue2 = ((Number) listSorted.get(i - 1)).longValue();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listSortedWith) {
                        C1710930uW0 c1710930uW0 = (C1710930uW0) obj2;
                        if (c1710930uW0.LIZIZ >= jLongValue2 && c1710930uW0.LIZJ <= jLongValue) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        C1738210vE0 c1738210vE02 = (C1738210vE0) next;
                        long j8 = c1738210vE02.LIZJ;
                        if (j8 < jLongValue + 1 || c1738210vE02.LIZIZ >= jLongValue2) {
                            long j9 = jLongValue2 + 1;
                            long j10 = c1738210vE02.LIZIZ;
                            if ((j9 > j10 || j10 > jLongValue) && (j9 > j8 || j8 > jLongValue)) {
                            }
                        }
                        arrayList4.add(next);
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.add(it2.next());
                    }
                    long j11 = (jLongValue - jLongValue2) / j2;
                    if (j11 >= 16) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            C1710930uW0 c1710930uW02 = (C1710930uW0) it3.next();
                            ActionType actionType = c1710930uW02.LIZ;
                            if (actionType != null) {
                                long j12 = (c1710930uW02.LIZJ - c1710930uW02.LIZIZ) / j2;
                                if (j12 >= 0) {
                                    Object c1738170vDw = linkedHashMap2.get(actionType);
                                    if (c1738170vDw == null) {
                                        c1738170vDw = new C1738170vDw(actionType, j11, 22);
                                        linkedHashMap2.put(actionType, c1738170vDw);
                                    }
                                    C1738170vDw c1738170vDw2 = (C1738170vDw) c1738170vDw;
                                    c1738170vDw2.LIZIZ++;
                                    c1738170vDw2.LIZJ += j12;
                                    Function0<? extends Map<String, String>> function0 = c1710930uW02.LIZLLL;
                                    if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                                        for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                                            String value = entry.getValue();
                                            if (value != null && value.length() != 0) {
                                                Map<String, Set<String>> map2 = c1738170vDw2.LJ;
                                                String key = entry.getKey();
                                                Set<String> linkedHashSet2 = map2.get(key);
                                                if (linkedHashSet2 == null) {
                                                    linkedHashSet2 = new LinkedHashSet<>();
                                                    map2.put(key, linkedHashSet2);
                                                }
                                                linkedHashSet2.add(entry.getValue());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (j11 < 50) {
                            dropType = DropType.NORMAL;
                        } else if (50 <= j11 && j11 < 121) {
                            dropType = DropType.DROP3;
                        } else {
                            dropType = DropType.DROP7;
                        }
                        if (j11 > ((Number) ImChatFpsReportUseDropFrameSettings.LIZJ.getValue()).intValue()) {
                            j4++;
                            j5 += j11;
                            long j13 = j11 - 16;
                            j6 += j13;
                            j7 += j13 / 16;
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                ActionType actionType2 = (ActionType) entry2.getKey();
                                C1738170vDw c1738170vDw3 = (C1738170vDw) entry2.getValue();
                                Object c1738170vDw4 = linkedHashMap.get(actionType2);
                                if (c1738170vDw4 == null) {
                                    c1738170vDw4 = new C1738170vDw(actionType2, 0L, 24);
                                    linkedHashMap.put(actionType2, c1738170vDw4);
                                }
                                C1738170vDw c1738170vDw5 = (C1738170vDw) c1738170vDw4;
                                c1738170vDw5.LIZIZ += c1738170vDw3.LIZIZ;
                                c1738170vDw5.LIZJ += c1738170vDw3.LIZJ;
                                c1738170vDw5.LIZLLL += c1738170vDw3.LIZLLL;
                                for (Map.Entry<String, Set<String>> entry3 : c1738170vDw3.LJ.entrySet()) {
                                    String key2 = entry3.getKey();
                                    Set<String> value2 = entry3.getValue();
                                    Map<String, Set<String>> map3 = c1738170vDw5.LJ;
                                    Set<String> linkedHashSet3 = map3.get(key2);
                                    if (linkedHashSet3 == null) {
                                        linkedHashSet3 = new LinkedHashSet<>();
                                        map3.put(key2, linkedHashSet3);
                                    }
                                    linkedHashSet3.addAll(value2);
                                }
                            }
                        }
                        arrayList2.add(new C1738190vDy(dropType, arrayList4, CollectionsKt___CollectionsKt.toList(linkedHashMap2.values()), j11));
                    }
                }
                i = i2;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            Iterator it4 = linkedHashSet.iterator();
            while (it4.hasNext()) {
                String str2 = ((C1738210vE0) it4.next()).LIZ;
                Integer num = (Integer) linkedHashMap3.get(str2);
                if (num == null) {
                    linkedHashMap3.put(str2, 1);
                } else {
                    linkedHashMap3.put(str2, Integer.valueOf(num.intValue() + 1));
                }
            }
            C1738170vDw c1738170vDw6 = (C1738170vDw) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS85S0000000_34(5)));
            Iterator<T> it5 = LJFF.iterator();
            while (it5.hasNext()) {
                ((C1710930uW0) it5.next()).LIZ();
            }
            LJFF.clear();
            LJ.clear();
            AbstractC1738130vDs abstractC1738130vDs = LIZLLL;
            if (abstractC1738130vDs != null) {
                str = abstractC1738130vDs.LIZ;
                abstractC1738130vDs.LIZ();
                map = abstractC1738130vDs.LIZIZ;
            } else {
                str = null;
                map = null;
            }
            long j14 = 1000;
            return new C1738180vDx(str, map, arrayList2, linkedHashMap3, j4, j3, j5, j6, (int) ((j6 * j14) / j3), (int) (((60 * j7) * j14) / j3), j7, c1738170vDw6, CollectionsKt___CollectionsKt.toList(linkedHashMap.values()));
        }
        return null;
    }

    public static void LIZLLL(AbstractC1738130vDs env) {
        Intrinsics.checkNotNullParameter(env, "env");
        Lazy lazy = ImChatFpsReportUseDropFrameSampleSettings.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0 && RangesKt___RangesKt.random(new IntRange(1, 10000), Random.Default) < ((Number) lazy.getValue()).intValue()) {
            LIZJ(env);
        }
    }

    public static void LIZJ(AbstractC1738130vDs abstractC1738130vDs) {
        if (LJII != null) {
            return;
        }
        LJII = abstractC1738130vDs;
        LJIIJ = false;
        LJIIIIZZ = System.nanoTime();
        ((ArrayList) LIZ).clear();
        ((ArrayList) LIZIZ).clear();
        LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyy event size = ");
        sb.append(LIZJ.size());
        IMLog.LIZ(StringBuilderCache.release(sb));
        Choreographer.getInstance().postFrameCallback((ChoreographerFrameCallbackC1738160vDv) LJIILIIL.getValue());
    }

    public static C1738210vE0 LJI(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("traceEvent eventName = ");
        sb.append(eventName);
        IMLog.LIZIZ("yyyyyyyyyyyyy", StringBuilderCache.release(sb));
        if (!ImChatFpsReportUseDropFrameExperiment.LIZ()) {
            return null;
        }
        ConcurrentLinkedDeque<C1738210vE0> concurrentLinkedDeque = C1738210vE0.LIZLLL;
        C1738210vE0 c1738210vE0LIZ = C1738240vE3.LIZ(eventName);
        LinkedList<C1738210vE0> linkedList = LIZJ;
        synchronized (linkedList) {
            linkedList.add(c1738210vE0LIZ);
        }
        Lazy lazy = LJIIJJI;
        C580930Mjg.LIZ((Runnable) lazy.getValue());
        C580930Mjg.LIZJ((Runnable) lazy.getValue(), 60000L);
        return c1738210vE0LIZ;
    }

    public static void LJIIIIZZ(String name, String value) {
        AbstractC1738130vDs abstractC1738130vDs;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyy updateEnv name = ");
        sb.append(name);
        sb.append(" value = ");
        sb.append(value);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (LJII != null && (abstractC1738130vDs = LJII) != null) {
            abstractC1738130vDs.LIZIZ.put(name, value);
        }
    }

    public static Object LJ(ActionType name, Function0 block, Function0 function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        if (LJII == null) {
            return block.invoke();
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), LJIIL)) {
            return block.invoke();
        }
        ConcurrentLinkedDeque<C1710930uW0> concurrentLinkedDeque = C1710930uW0.LJ;
        C1710930uW0 c1710930uW0LIZ = C1710940uW1.LIZ(name, function0);
        c1710930uW0LIZ.LIZIZ = System.nanoTime();
        Object objInvoke = block.invoke();
        c1710930uW0LIZ.LIZJ = System.nanoTime();
        ((ArrayList) LIZIZ).add(c1710930uW0LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyyy_");
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImLog_Perf traceEvent eventName = ");
        sb2.append(name);
        sb2.append(" cost = ");
        sb2.append((c1710930uW0LIZ.LIZJ - c1710930uW0LIZ.LIZIZ) / 100000);
        IMLog.LIZIZ(strRelease, StringBuilderCache.release(sb2));
        return objInvoke;
    }

    public static void LJFF(ActionType name, Function0 block, Function0 function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        if (LJII == null) {
            block.invoke();
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), LJIIL)) {
            block.invoke();
            return;
        }
        ConcurrentLinkedDeque<C1710930uW0> concurrentLinkedDeque = C1710930uW0.LJ;
        C1710930uW0 c1710930uW0LIZ = C1710940uW1.LIZ(name, function0);
        c1710930uW0LIZ.LIZIZ = System.nanoTime();
        block.invoke();
        c1710930uW0LIZ.LIZJ = System.nanoTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyyy_");
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImLog_Perf traceEvent eventName = ");
        sb2.append(name);
        sb2.append(" cost = ");
        sb2.append((c1710930uW0LIZ.LIZJ - c1710930uW0LIZ.LIZIZ) / 100000);
        IMLog.LIZIZ(strRelease, StringBuilderCache.release(sb2));
        ((ArrayList) LIZIZ).add(c1710930uW0LIZ);
    }

    public static void LIZIZ(final ActionType name, final long j, final long j2, final Function0 function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LJII == null) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), LJIIL)) {
            C580930Mjg.LIZIZ(new Runnable() { // from class: X.0v39
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<Long> list = ImDropMonitor.LIZ;
                    ImDropMonitor.LIZIZ(name, j, j2, function0);
                }
            });
            return;
        }
        ConcurrentLinkedDeque<C1710930uW0> concurrentLinkedDeque = C1710930uW0.LJ;
        C1710930uW0 c1710930uW0LIZ = C1710940uW1.LIZ(name, function0);
        c1710930uW0LIZ.LIZIZ = j;
        c1710930uW0LIZ.LIZJ = j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyyy_");
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImLog_Perf traceEvent eventName = ");
        sb2.append(name);
        sb2.append(" cost = ");
        sb2.append((j2 - j) / 100000);
        IMLog.LIZIZ(strRelease, StringBuilderCache.release(sb2));
        ((ArrayList) LIZIZ).add(c1710930uW0LIZ);
    }
}
