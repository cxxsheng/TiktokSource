package com.ss.android.ugc.aweme.usercenter.internal.db.dao;

import X.C379350EnK;
import X.InterfaceC380590EpK;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public abstract class IBaseDao<T extends InterfaceC380590EpK> {
    public abstract int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery);

    public abstract int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery);

    public abstract long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery);

    public abstract List LJ(SimpleSQLiteQuery simpleSQLiteQuery);

    public abstract String LJIIIZ();

    public abstract List<Long> LJIIJJI(List<? extends T> list);

    public abstract void LJIIL(List<? extends T> list);

    public final int LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select count(*) from ");
        sb.append(LJIIIZ());
        return LIZJ(new SimpleSQLiteQuery(StringBuilderCache.release(sb)));
    }

    public final List<T> LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from ");
        sb.append(LJIIIZ());
        List<T> listLJ = LJ(new SimpleSQLiteQuery(StringBuilderCache.release(sb)));
        if (listLJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLJ;
    }

    public final void LIZ(List list) {
        String strLJIIJ = LJIIJ(list);
        if (strLJIIJ.length() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete from ");
        sb.append(LJIIIZ());
        sb.append(" where ");
        sb.append("uid");
        sb.append(" in ");
        sb.append(strLJIIJ);
        LIZLLL(new SimpleSQLiteQuery(StringBuilderCache.release(sb), null));
    }

    public static String LJIIJ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str = (String) obj;
                if (str != null && str.length() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append('\'');
                sb.append(str2);
                sb.append('\'');
                arrayList2.add(StringBuilderCache.release(sb));
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, "(", ")", 0, null, AFLambdaS360S0000000_8.get$arr$(315), 24, null);
            }
            return "";
        }
        return "";
    }

    public final Map<String, T> LJI(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        String strLJIIJ = LJIIJ(ids);
        if (strLJIIJ.length() == 0) {
            return MapsKt__MapsKt.emptyMap();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from ");
        sb.append(LJIIIZ());
        sb.append(" where ");
        sb.append("uid");
        sb.append(" in ");
        sb.append(strLJIIJ);
        List listLJ = LJ(new SimpleSQLiteQuery(StringBuilderCache.release(sb), null));
        if (listLJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10)), 16));
            for (Object obj : listLJ) {
                linkedHashMap.put(((InterfaceC380590EpK) obj).LIZ(), obj);
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final int LJIIIIZZ(String whereCondition, boolean z) {
        Intrinsics.checkNotNullParameter(whereCondition, "whereCondition");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select count(*) from ");
        sb.append(LJIIIZ());
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" where ");
        sb3.append(whereCondition);
        sb2.append(StringBuilderCache.release(sb3));
        if (!z) {
            sb2.append(" and deleted != 1");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getCount by sql: ");
        sb4.append(string);
        C379350EnK.LIZLLL(StringBuilderCache.release(sb4));
        return LIZJ(new SimpleSQLiteQuery(string));
    }
}
