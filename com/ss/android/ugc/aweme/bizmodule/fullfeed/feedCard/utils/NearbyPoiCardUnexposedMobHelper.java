package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils;

import X.C1002310c54;
import X.C408400Ft5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NearbyPoiCardUnexposedMobHelper {
    public static final List<C408400Ft5> LIZ = new ArrayList();
    public static boolean LIZIZ;

    @JvmStatic
    public static final void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder sb = new StringBuilder("origin : ");
        List<C408400Ft5> list = LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C408400Ft5) it.next()).LIZ);
        }
        sb.append(arrayList);
        sb.append(" , remove : ");
        sb.append(id);
        sb.append(" ， thread : ");
        sb.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(3, "NearbyPoiCardMobKeva", sb.toString());
        CollectionsKt__MutableCollectionsKt.removeAll((List) LIZ, (Function1) new ALambdaS60S1000000_9(id, 5));
    }

    @JvmStatic
    public static final void LIZ(List<C408400Ft5> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        if (((ArrayList) infoList).isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("origin : ");
        List<C408400Ft5> list = LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C408400Ft5) it.next()).LIZ);
        }
        sb.append(arrayList);
        sb.append(" , add : ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(infoList, 10));
        Iterator<C408400Ft5> it2 = infoList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().LIZ);
        }
        sb.append(arrayList2);
        sb.append(" ， thread : ");
        sb.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(3, "NearbyPoiCardMobKeva", sb.toString());
        List<C408400Ft5> list2 = LIZ;
        CollectionsKt__MutableCollectionsKt.removeAll((List) list2, (Function1) new ALambdaS893S0100000_9((List) infoList, 108));
        ((ArrayList) list2).addAll(infoList);
    }

    @JvmStatic
    public static final void LIZJ(Integer num, Long l, int i) {
        StringBuilder sb = new StringBuilder("origin : ");
        List<C408400Ft5> list = LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C408400Ft5) it.next()).LIZ);
        }
        sb.append(arrayList);
        sb.append(" , updateAllInfo code : ");
        sb.append(i);
        sb.append(" ， thread : ");
        sb.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(3, "NearbyPoiCardMobKeva", sb.toString());
        switch (i) {
            case 397:
            case 398:
                LIZIZ = true;
                break;
            case 399:
                LIZIZ = false;
                break;
        }
        Iterator it2 = ((ArrayList) LIZ).iterator();
        while (it2.hasNext()) {
            C408400Ft5 c408400Ft5 = (C408400Ft5) it2.next();
            c408400Ft5.LIZJ = i;
            c408400Ft5.LJII = num;
            c408400Ft5.LJI = l;
        }
        StringBuilder sb2 = new StringBuilder("mobCardUnexposed, infoList : ");
        List<C408400Ft5> list2 = LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it3 = ((ArrayList) list2).iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C408400Ft5) it3.next()).LIZ);
        }
        sb2.append(arrayList2);
        sb2.append(" ， thread : ");
        sb2.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(3, "NearbyPoiCardMobKeva", sb2.toString());
        ArrayList arrayList3 = (ArrayList) LIZ;
        if (!arrayList3.isEmpty()) {
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                C408400Ft5 c408400Ft52 = (C408400Ft5) it4.next();
                HashMap map = new HashMap();
                map.put("id", c408400Ft52.LIZ);
                map.put("type", String.valueOf(c408400Ft52.LIZIZ));
                map.put("code", String.valueOf(c408400Ft52.LIZJ));
                map.put("card_index", String.valueOf(c408400Ft52.LJ));
                String str = c408400Ft52.LJFF;
                if (str != null) {
                    map.put("msg", str);
                }
                Long l2 = c408400Ft52.LJI;
                if (l2 != null) {
                    map.put("duration", String.valueOf(l2.longValue() - c408400Ft52.LIZLLL));
                }
                Integer num2 = c408400Ft52.LJII;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    map.put("video_index", String.valueOf(iIntValue));
                    map.put("index_diff", String.valueOf(c408400Ft52.LJ - iIntValue));
                }
                C1002310c54.LIZJ("nearby_unexposed_poi_card", map);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("reset ， thread : ");
        sb3.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(3, "NearbyPoiCardMobKeva", StringBuilderCache.release(sb3));
        ((ArrayList) LIZ).clear();
    }
}
