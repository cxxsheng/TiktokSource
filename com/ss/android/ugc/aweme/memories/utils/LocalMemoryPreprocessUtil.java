package com.ss.android.ugc.aweme.memories.utils;

import X.C0RYG;
import X.C1387700m6f;
import X.C676990QaE;
import X.C677870Qbe;
import android.content.Context;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class LocalMemoryPreprocessUtil {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('%');
        String str = File.separator;
        sb.append(str);
        sb.append("%screen%record%");
        sb.append(str);
        sb.append('%');
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('%');
        sb2.append(str);
        sb2.append("%screen%shot%");
        sb2.append(str);
        sb2.append('%');
        LIZIZ = StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v15, types: [T, java.lang.Integer] */
    public static final Pair<List<MediaModel>, List<Pair<Long, Long>>> LIZ(Context context, List<C676990QaE> aggregationInfos) {
        Pair pair;
        String str;
        String str2;
        String str3;
        String str4;
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfos, "aggregationInfos");
        aggregationInfos.isEmpty();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0RYG c0ryg = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
        if (Build.VERSION.SDK_INT >= 29) {
            Boolean bool = Boolean.TRUE;
            pair = new Pair("date_modified >= ? AND date_modified <= ? OR date_added >= ? AND date_added <= ? OR datetaken >= ? AND datetaken <= ?", CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{bool, bool, Boolean.FALSE}));
        } else {
            Boolean bool2 = Boolean.TRUE;
            pair = new Pair("date_modified >= ? AND date_modified <= ? OR date_added >= ? AND date_added <= ? ", CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{bool2, bool2}));
        }
        String str5 = (String) pair.getFirst();
        List conditionInS = (List) pair.getSecond();
        int i = 0;
        for (C676990QaE c676990QaE : aggregationInfos) {
            int size3 = conditionInS.size() * 2;
            ArrayList<Pair<Long, Long>> arrayList = c676990QaE.LIZ;
            if (arrayList != null) {
                size2 = arrayList.size();
            } else {
                size2 = 0;
            }
            i += size3 * size2;
        }
        Iterator<T> it = aggregationInfos.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            ArrayList<Pair<Long, Long>> arrayList2 = ((C676990QaE) it.next()).LIZ;
            if (arrayList2 != null) {
                size = arrayList2.size();
            } else {
                size = 0;
            }
            i2 += size;
        }
        int i3 = i + 2;
        String[] strArr = new String[i3];
        int i4 = 0;
        while (true) {
            str = "";
            if (i4 >= i3) {
                break;
            }
            strArr[i4] = "";
            i4++;
        }
        ArrayList arrayList3 = new ArrayList();
        int size4 = 0;
        for (C676990QaE c676990QaE2 : aggregationInfos) {
            Iterable<Pair> iterableEmptyList = c676990QaE2.LIZ;
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (Pair timeRangeInS : iterableEmptyList) {
                Intrinsics.checkNotNullParameter(timeRangeInS, "timeRangeInS");
                Intrinsics.checkNotNullParameter(conditionInS, "conditionInS");
                String strValueOf = String.valueOf(((Number) timeRangeInS.getFirst()).longValue());
                String strValueOf2 = String.valueOf(((Number) timeRangeInS.getSecond()).longValue());
                long j = 1000;
                String strValueOf3 = String.valueOf(((Number) timeRangeInS.getFirst()).longValue() * j);
                String strValueOf4 = String.valueOf(((Number) timeRangeInS.getSecond()).longValue() * j);
                int i5 = 0;
                for (Object obj : conditionInS) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    int i7 = (i5 * 2) + size4;
                    if (zBooleanValue) {
                        str3 = strValueOf;
                    } else {
                        str3 = strValueOf3;
                    }
                    strArr[i7] = str3;
                    int i8 = i7 + 1;
                    if (zBooleanValue) {
                        str4 = strValueOf2;
                    } else {
                        str4 = strValueOf4;
                    }
                    strArr[i8] = str4;
                    i5 = i6;
                }
                size4 += conditionInS.size() * 2;
            }
            ArrayList<Pair<Long, Long>> arrayList4 = c676990QaE2.LIZ;
            if (arrayList4 != null) {
                arrayList3.addAll(arrayList4);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(str5);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        for (int i9 = 1; i9 < i2; i9++) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" OR ");
            sb3.append(str5);
            sb2.append(StringBuilderCache.release(sb3));
        }
        sb2.append(") AND _data NOT LIKE ? AND _data NOT LIKE ?");
        strArr[i] = LIZ;
        strArr[i + 1] = LIZIZ;
        Triple triple = new Triple(sb2.toString(), strArr, arrayList3);
        String str6 = (String) triple.getFirst();
        String[] strArr2 = (String[]) triple.getSecond();
        Object third = triple.getThird();
        StringBuilder sb4 = new StringBuilder("Query Media for album ");
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aggregationInfos, 10));
        Iterator<T> it2 = aggregationInfos.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((C676990QaE) it2.next()).LJI);
        }
        sb4.append(arrayList5);
        sb4.append(": selection: ");
        sb4.append(str6);
        sb4.append(" args: ");
        sb4.append(strArr2);
        C1387700m6f.LIZ(sb4.toString());
        c0ryg.LJ = str6;
        c0ryg.LJFF = strArr2;
        ArrayList arrayList6 = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z = aggregationInfos instanceof Collection;
        if (!z || !aggregationInfos.isEmpty()) {
            Iterator<T> it3 = aggregationInfos.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (((C676990QaE) it3.next()).LIZIZ) {
                    MediaQueryBusinessManager.LIZIZ.getClass();
                    List<MediaModel> listLIZ = C677870Qbe.LIZ().LIZ(context, 1000000, 0, c0ryg, 16);
                    objectRef.element = Integer.valueOf(listLIZ.size());
                    arrayList6.addAll(listLIZ);
                    break;
                }
            }
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (!z || !aggregationInfos.isEmpty()) {
            Iterator<T> it4 = aggregationInfos.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((C676990QaE) it4.next()).LIZJ) {
                    MediaQueryBusinessManager.LIZIZ.getClass();
                    List<MediaModel> listLIZIZ = C677870Qbe.LIZ().LIZIZ(context, 1000000, 0, c0ryg, 16);
                    ArrayList arrayList7 = new ArrayList();
                    Iterator<T> it5 = aggregationInfos.iterator();
                    while (it5.hasNext()) {
                        Integer num = ((C676990QaE) it5.next()).LIZLLL;
                        if (num != null) {
                            arrayList7.add(num);
                        }
                    }
                    if (((Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) arrayList7)) != null) {
                        ArrayList arrayList8 = new ArrayList();
                        for (MediaModel mediaModel : listLIZIZ) {
                            if (mediaModel.getDuration() <= r12.intValue()) {
                                arrayList8.add(mediaModel);
                            }
                        }
                        objectRef2.element = Integer.valueOf(arrayList8.size());
                        arrayList6.addAll(arrayList8);
                    } else {
                        objectRef2.element = Integer.valueOf(listLIZIZ.size());
                        arrayList6.addAll(listLIZIZ);
                    }
                }
            }
        }
        C1387700m6f.LIZ("query media with aggregate_cost_time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms  mediaList size: " + arrayList6.size() + " albumKey:" + CollectionsKt___CollectionsKt.joinToString$default(aggregationInfos, null, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(114), 31, null));
        long size5 = (long) arrayList6.size();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C676990QaE c676990QaE3 = (C676990QaE) CollectionsKt___CollectionsKt.firstOrNull((List) aggregationInfos);
        if (c676990QaE3 != null && (str2 = c676990QaE3.LJI) != null) {
            str = str2;
        }
        MemoriesPlayerMob.LIZIZ(size5, jCurrentTimeMillis2, "query_media_store", str, new ALambdaS489S0200000_16(objectRef, (Ref.ObjectRef<Integer>) objectRef2, (Ref.ObjectRef<Integer>) 94));
        return new Pair<>(arrayList6, third);
    }
}
