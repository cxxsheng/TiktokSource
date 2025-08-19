package com.ss.android.ugc.aweme.pad_impl.mob.service;

import X.C19252310Dm;
import X.C2380709Ek;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class ImageMonitor {
    public static final ImageMonitor LIZ = new ImageMonitor();
    public static final Map<String, Long> LIZIZ = new HashMap();
    public static final Map<String, Job> LIZJ = new HashMap();
    public static final Map<String, List<C2380709Ek>> LIZLLL = new HashMap();

    public static void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((HashMap) LIZIZ).put(key, Long.valueOf(System.currentTimeMillis()));
        ((HashMap) LIZJ).put(key, BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageMonitor$register$task$1(key, null), 2, null));
    }

    public final void onEvent(String str, long j) {
        long jLongValue;
        List list = (List) ((HashMap) LIZLLL).get(str);
        if (list != null) {
            boolean z = list instanceof Collection;
            int i = 0;
            if (!z || !list.isEmpty()) {
                Iterator it = list.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (((C2380709Ek) it.next()).LIZIZ == null && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
                if (i2 > 0) {
                    return;
                }
            }
            if (list.size() >= C19252310Dm.LIZ(str)) {
                HashMap map = (HashMap) LIZIZ;
                Long l = (Long) map.get(str);
                long jLongValue2 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (j - jLongValue <= 60000) {
                    Pair[] pairArr = new Pair[6];
                    Long l2 = (Long) map.get(str);
                    if (l2 != null) {
                        jLongValue2 = l2.longValue();
                    }
                    pairArr[0] = TuplesKt.to("duration", String.valueOf(j - jLongValue2));
                    pairArr[1] = TuplesKt.to("enter_from", str);
                    if (!z || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if ((!Intrinsics.areEqual(((C2380709Ek) it2.next()).LIZIZ, Boolean.TRUE)) && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    pairArr[2] = TuplesKt.to("error_num", String.valueOf(i));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!Intrinsics.areEqual(((C2380709Ek) obj).LIZIZ, Boolean.TRUE)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((C2380709Ek) it3.next()).LJFF);
                    }
                    pairArr[3] = TuplesKt.to("error_reason", arrayList2.toString());
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(Long.valueOf(((C2380709Ek) it4.next()).LIZLLL));
                    }
                    pairArr[4] = TuplesKt.to("definition", arrayList3.toString());
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        arrayList4.add(Integer.valueOf(((C2380709Ek) it5.next()).LJ));
                    }
                    pairArr[5] = TuplesKt.to("origin", arrayList4.toString());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_channel_refresh_image", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.pad_impl.mob.service.ImageMonitor", "com.ss.android.ugc.aweme.pad_impl.mob.service.ImageMonitor", "onEvent", "(Ljava/lang/String;J)V", "0");
                }
            }
        }
    }
}
