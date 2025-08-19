package com.ss.android.ugc.aweme.pizza_impl.db;

import X.AbstractC1789980wZV;
import X.C1789090wY4;
import X.C1789140wY9;
import X.C1789640wYx;
import X.C1789860wZJ;
import X.C1789870wZK;
import X.C1790010wZY;
import X.InterfaceC1789800wZD;
import X.InterfaceC1789850wZI;
import android.content.Context;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PzDBHelper {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final InterfaceC1789850wZI LIZLLL() {
        return (InterfaceC1789850wZI) this.LIZLLL.getValue();
    }

    public final PzDBCacheHelper LJ() {
        return (PzDBCacheHelper) this.LJII.getValue();
    }

    public final AbstractC1789980wZV LJFF() {
        return (AbstractC1789980wZV) this.LJ.getValue();
    }

    public PzDBHelper(String domain, String uid, Context context) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = domain;
        this.LIZIZ = uid;
        this.LIZJ = context;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 276));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 279));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 278));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 280));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 277));
    }

    public static List LIZIZ(List list, List list2, List list3) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C1789860wZJ c1789860wZJ = (C1789860wZJ) obj;
            Set<C1789090wY4> set = c1789860wZJ.LIZIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C1789090wY4) it.next()).LIZJ);
            }
            if (list2 == null || list2.isEmpty() || arrayList2.containsAll(list2)) {
                Set<C1789140wY9> set2 = c1789860wZJ.LIZJ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C1789140wY9) it2.next()).LIZJ);
                }
                if (list3 == null || list3.isEmpty() || arrayList3.containsAll(list3)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final long LIZ(String str, String str2, long j, List<String> list, List<String> list2, C1789640wYx c1789640wYx) {
        long jLIZLLL = ((C1789870wZK) LJFF()).LIZLLL(new C1790010wZY(null, str, str2, this.LIZIZ, this.LIZ, j, 193));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1789800wZD) this.LJFF.getValue()).LIZLLL(new C1789090wY4(jLIZLLL, null, it.next()));
        }
        Iterator<String> it2 = list2.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1789800wZD) this.LJI.getValue()).LIZLLL(new C1789140wY9(jLIZLLL, null, it2.next()));
        }
        PzDBCacheHelper pzDBCacheHelperLJ = LJ();
        if (pzDBCacheHelperLJ != null) {
            pzDBCacheHelperLJ.LIZ(jLIZLLL, str, str2, j, list, list2, c1789640wYx);
        }
        return jLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<C1789860wZJ> LIZJ(String str, String str2, String str3, String str4, List<String> list, List<String> list2, long j, Boolean bool, C1789640wYx c1789640wYx) {
        int i;
        boolean z;
        boolean z2;
        List<C1789860wZJ> listEmptyList;
        if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
            PzDBCacheHelper pzDBCacheHelperLJ = LJ();
            if (pzDBCacheHelperLJ != null) {
                z2 = 1;
                listEmptyList = pzDBCacheHelperLJ.LIZLLL(str, str2, str3, str4, j, c1789640wYx);
            } else {
                z2 = 1;
                listEmptyList = null;
            }
            i = z2;
            if (Intrinsics.areEqual(bool, Boolean.TRUE) || listEmptyList != null) {
                if (c1789640wYx != null) {
                    c1789640wYx.LIZ = z2;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return LIZIZ(listEmptyList, list, list2);
            }
        } else {
            i = 1;
        }
        StringBuilder sb = new StringBuilder("SELECT * FROM pz_journals WHERE time_of_show >= ?");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" AND domain = '");
            sb2.append(str);
            sb2.append('\'');
            sb.append(StringBuilderCache.release(sb2));
        }
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND uid = '");
            sb3.append(str2);
            sb3.append('\'');
            sb.append(StringBuilderCache.release(sb3));
        }
        if (str3 != null && str3.length() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND component_id = '");
            sb4.append(str3);
            sb4.append('\'');
            sb.append(StringBuilderCache.release(sb4));
        }
        if (str4 != null && str4.length() != 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND component_type = '");
            sb5.append(str4);
            sb5.append('\'');
            sb.append(StringBuilderCache.release(sb5));
        }
        sb.append(" ORDER BY time_of_show");
        String string = sb.toString();
        Object[] objArr = new Object[i];
        objArr[0] = Long.valueOf(j);
        return LIZIZ(LJFF().LJIILJJIL(new SimpleSQLiteQuery(string, objArr)), list, list2);
    }
}
