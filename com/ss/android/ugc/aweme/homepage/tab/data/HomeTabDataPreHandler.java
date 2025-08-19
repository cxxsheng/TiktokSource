package com.ss.android.ugc.aweme.homepage.tab.data;

import X.C1241530iIu;
import X.C1BNJ;
import X.C1BNK;
import X.C1BOD;
import X.C1BOO;
import X.C1BP1;
import X.C2186041AaF;
import X.C2208231BNy;
import X.C2208481BOx;
import X.C806920VeJ;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpHomeDataProcessOptExp;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabDataSLO;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTabDataPreHandler {
    public static final List<C1BP1> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new C2208481BOx());
        arrayList.add(new C1BP1() { // from class: X.1BOP
            @Override // X.C1BP1
            public final String tag() {
                return "LiveChannelPluginInstallHandler";
            }

            @Override // X.C1BP1
            public final List<String> LIZIZ(C1BOO data) {
                Object next;
                C1BOD c1bodLJIILIIL;
                List<C2208231BNy> listLJFF;
                Intrinsics.checkNotNullParameter(data, "data");
                List<C1BNJ> listLJFF2 = data.LJFF();
                if (listLJFF2 != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1BNJ c1bnj = (C1BNJ) next;
                    if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                        Iterator<T> it2 = listLJFF.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((C1BNK) next2).LIZLLL(), "homepage_tablive")) {
                                if (next2 != null) {
                                    return CollectionsKt__CollectionsJVMKt.listOf("homepage_tablive");
                                }
                            }
                        }
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C1BP1
            public final void LIZ(C1BOO data) {
                Object next;
                C1BOD c1bodLJIILIIL;
                List<C2208231BNy> listLJFF;
                List<C2208231BNy> listLJFF2;
                Intrinsics.checkNotNullParameter(data, "data");
                ALog.i("LiveChannelPluginInstallHandler", "check_live_plugin");
                Keva keva = C2208331BOi.LIZ;
                List<C1BNJ> listLJFF3 = data.LJFF();
                if (listLJFF3 != null) {
                    Iterator<T> it = listLJFF3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1BNJ c1bnj = (C1BNJ) next;
                    if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                        for (Object obj : listLJFF) {
                            if (Intrinsics.areEqual(((C1BNK) obj).LIZLLL(), "homepage_tablive")) {
                                if (obj != null) {
                                    if (!LiveOuterService.LLLLLLIL().LLIIJI()) {
                                        C1BOD c1bodLJIILIIL2 = c1bnj.LJIILIIL();
                                        if (c1bodLJIILIIL2 != null && (listLJFF2 = c1bodLJIILIIL2.LJFF()) != null) {
                                            listLJFF2.remove(obj);
                                        }
                                        ALog.i("LiveChannelPluginInstallHandler", "remove_live_tab");
                                        return;
                                    }
                                    ALog.i("LiveChannelPluginInstallHandler", "not remove_live_tab");
                                    C2208331BOi.LJII(-1);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        });
        arrayList.add(new C1BP1() { // from class: X.1BOJ
            @Override // X.C1BP1
            public final String tag() {
                return "RecommendSortListHandler";
            }

            @Override // X.C1BP1
            public final List<String> LIZIZ(C1BOO data) {
                List<C394101Yi> listLJI;
                Intrinsics.checkNotNullParameter(data, "data");
                C1918630zv0 c1918630zv0LIZLLL = data.LIZLLL();
                if (c1918630zv0LIZLLL != null && (listLJI = c1918630zv0LIZLLL.LJI()) != null) {
                    if (listLJI.isEmpty()) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listLJI) {
                        if (((C394101Yi) obj).LIZ() != null) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String strLIZ = ((C394101Yi) it.next()).LIZ();
                        Intrinsics.checkNotNull(strLIZ);
                        arrayList3.add(strLIZ);
                    }
                    return arrayList3;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C1BP1
            public final void LIZ(C1BOO data) {
                List<C394101Yi> listLJI;
                List<C1BNJ> listLJFF;
                Object next;
                C1BOD c1bodLJIILIIL;
                List<C2208231BNy> listLJFF2;
                Intrinsics.checkNotNullParameter(data, "data");
                C1918630zv0 c1918630zv0LIZLLL = data.LIZLLL();
                if (c1918630zv0LIZLLL != null && (listLJI = c1918630zv0LIZLLL.LJI()) != null && !listLJI.isEmpty() && (listLJFF = data.LJFF()) != null) {
                    Iterator<T> it = listLJFF.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1BNJ c1bnj = (C1BNJ) next;
                    if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF2 = c1bodLJIILIIL.LJFF()) != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF2, 10));
                        Iterator<T> it2 = listLJFF2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((C1BNK) it2.next()).LIZLLL());
                        }
                        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
                        if (mutableSet != null) {
                            Iterator<C394101Yi> it3 = listLJI.iterator();
                            while (it3.hasNext()) {
                                C394101Yi next2 = it3.next();
                                if (!mutableSet.contains(next2.LIZ())) {
                                    C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("recommend_sort_list remove not contains tab: ");
                                    sb.append(next2.LIZ());
                                    sb.append('.');
                                    c806920VeJ.LIZLLL("HomeTabDataPreHandler", StringBuilderCache.release(sb));
                                    it3.remove();
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    public static void LIZIZ(C1BOO data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processActivityInfo before hot switch.");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            C1BP1 c1bp1 = (C1BP1) it.next();
            if (c1bp1 instanceof C2208481BOx) {
                c1bp1.getClass();
                C2208481BOx.LIZJ(data, true, false);
                return;
            }
        }
    }

    public static void LIZ(C1BOO data, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            C1BP1 c1bp1 = (C1BP1) it.next();
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (c1bp1 instanceof C2208481BOx) {
                    ((C2208481BOx) c1bp1).getClass();
                    try {
                        C2208481BOx.LIZJ(data, z, true);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.dat.hom61", "pr", "java/lang/Exception", ProfileManager.VERSION);
                        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pre handle failed. ");
                        sb.append(e.getMessage());
                        c806920VeJ.LIZ("HomeTabDataPreHandler", StringBuilderCache.release(sb));
                    }
                } else {
                    c1bp1.LIZ(data);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1bp1.tag());
                sb2.append(" consume ");
                sb2.append(jElapsedRealtime2);
                sb2.append("ms");
                c806920VeJ2.LIZLLL("HomeTabDataPreHandler", StringBuilderCache.release(sb2));
                String strTag = c1bp1.tag();
                Intrinsics.checkNotNullExpressionValue(strTag, "tag(...)");
                HomeTabDataSLO.LIZ(strTag, jElapsedRealtime2, z2, true, null, null);
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    public static void LIZJ(C1BOO data, final int i, final boolean z, final boolean z2, final Function2 function2) {
        boolean z3;
        long jLongValue;
        C1BOD c1bodLJIILIIL;
        List<C2208231BNy> listLJFF;
        List<String> listLIZIZ;
        C806920VeJ c806920VeJ;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(data, "data");
        C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processAsync start");
        List<C1BP1> list = LIZ;
        final ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            z3 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C1BP1 c1bp1 = (C1BP1) next;
            List<String> listLIZJ = HpHomeDataProcessOptExp.LIZ().LIZJ();
            if (listLIZJ != null && listLIZJ.contains(c1bp1.tag())) {
                arrayList.add(next);
            }
        }
        List<C1BP1> list2 = LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) list2).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!arrayList.contains(next2)) {
                arrayList2.add(next2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C1BP1 c1bp12 = (C1BP1) it3.next();
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (c1bp12 instanceof C2208481BOx) {
                    ((C2208481BOx) c1bp12).getClass();
                    try {
                        C2208481BOx.LIZJ(data, z, z3);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.dat.hom61", "processAsync", "java/lang/Exception", ProfileManager.VERSION);
                        C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("processAsync pre handle failed. ");
                        sb2.append(e.getMessage());
                        c806920VeJ2.LIZ("HomeTabDataPreHandler", StringBuilderCache.release(sb2));
                        z3 = true;
                    }
                } else {
                    c1bp12.LIZ(data);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("processAsync ");
                sb3.append(c1bp12.tag());
                sb3.append(" consume ");
                sb3.append(jElapsedRealtime2);
                sb3.append("ms");
                c806920VeJ3.LIZLLL("HomeTabDataPreHandler", StringBuilderCache.release(sb3));
                String strTag = c1bp12.tag();
                Intrinsics.checkNotNullExpressionValue(strTag, "tag(...)");
                HomeTabDataSLO.LIZ(strTag, jElapsedRealtime2, z2, true, null, null);
            } catch (Exception e2) {
                e = e2;
            }
            z3 = true;
        }
        if (arrayList.isEmpty()) {
            C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processAsync whiteListHandlers is empty return");
            return;
        }
        final C1BOO c1booLIZ = data.LIZ();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            C1BP1 c1bp13 = (C1BP1) it4.next();
            try {
                listLIZIZ = c1bp13.LIZIZ(data);
                c806920VeJ = C806920VeJ.LIZIZ;
                sb = StringBuilderCache.get();
                sb.append("processAsync ");
            } catch (Exception e3) {
                e = e3;
            }
            try {
                sb.append(c1bp13.tag());
                sb.append(" remove targetTabs: ");
                sb.append(listLIZIZ);
                c806920VeJ.LIZLLL("HomeTabDataPreHandler", StringBuilderCache.release(sb));
                arrayList3.addAll(c1bp13.LIZIZ(data));
            } catch (Exception e4) {
                e = e4;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.dat.hom61", "processAsync", "java/lang/Exception", ProfileManager.VERSION);
                C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("pre get targetTabs failed. ");
                sb4.append(e.getMessage());
                c806920VeJ4.LIZ("HomeTabDataPreHandler", StringBuilderCache.release(sb4));
            }
        }
        if (arrayList3.isEmpty()) {
            C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processAsync removeTabList is empty return");
            return;
        }
        List<C1BNJ> listLJFF2 = data.LJFF();
        Object obj = null;
        if (listLJFF2 != null) {
            Iterator<T> it5 = listLJFF2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next3 = it5.next();
                if (Intrinsics.areEqual(((C1BNK) next3).LIZLLL(), "homepage_home")) {
                    obj = next3;
                    break;
                }
            }
            C1BNJ c1bnj = (C1BNJ) obj;
            if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) listLJFF, (Function1) new ALambdaS930S0100000_46(arrayList3, (List<C2186041AaF>) 483));
            }
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
        Runnable runnable = new Runnable() { // from class: X.1AS7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processAsync over time");
                } else {
                    C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processAsync already finish");
                }
            }
        };
        Long lLJFF = HpHomeDataProcessOptExp.LIZ().LJFF();
        if (lLJFF != null) {
            jLongValue = lLJFF.longValue();
        } else {
            jLongValue = 0;
        }
        scheduledExecutor.schedule(runnable, jLongValue, TimeUnit.MILLISECONDS);
        C1241530iIu.LIZIZ.LIZ().post(new Runnable() { // from class: X.1BOw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1BP1> list3 = arrayList;
                C1BOO c1boo = c1booLIZ;
                boolean z4 = z;
                boolean z5 = z2;
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                for (C1BP1 c1bp14 : list3) {
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        if (c1bp14 instanceof C2208481BOx) {
                            ((C2208481BOx) c1bp14).getClass();
                            C2208481BOx.LIZJ(c1boo, z4, true);
                        } else {
                            c1bp14.LIZ(c1boo);
                        }
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("processWhiteHandlerAsync ");
                        sb5.append(c1bp14.tag());
                        sb5.append(" consume ");
                        sb5.append(jElapsedRealtime4);
                        sb5.append("ms");
                        c806920VeJ5.LIZLLL("HomeTabDataPreHandler", StringBuilderCache.release(sb5));
                        String strTag2 = c1bp14.tag();
                        Intrinsics.checkNotNullExpressionValue(strTag2, "tag(...)");
                        HomeTabDataSLO.LIZ(strTag2, jElapsedRealtime4, z5, false, Boolean.valueOf(atomicBoolean2.get()), HpHomeDataProcessOptExp.LIZ().LJFF());
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ho.tab.dat.HomeTabDataPreHandler$processWhiteHandlerAsync$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C806920VeJ c806920VeJ6 = C806920VeJ.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("processWhiteHandlerAsync pre handle failed. ");
                        sb6.append(e5.getMessage());
                        c806920VeJ6.LIZ("HomeTabDataPreHandler", StringBuilderCache.release(sb6));
                    }
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    C806920VeJ.LIZIZ.LIZLLL("HomeTabDataPreHandler", "processAsync finish");
                    Function2<C1BOO, Integer, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(c1booLIZ, Integer.valueOf(i));
                    }
                }
            }
        });
    }
}
