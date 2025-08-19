package com.bytedance.bdp.app.miniapp.business.net.cookie;

import X.C1C4Z;
import X.C2228541C4b;
import Y.AComparatorS78S0000000_25;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MiniAppCookieStore {
    public final C1C4Z LIZ;
    public final HashSet<C2228541C4b> LIZIZ;

    public final synchronized List<C2228541C4b> LIZ(Uri uri) {
        ArrayList arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        HashSet<C2228541C4b> hashSet = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C2228541C4b> it = hashSet.iterator();
        while (it.hasNext()) {
            C2228541C4b next = it.next();
            C2228541C4b c2228541C4b = next;
            if (c2228541C4b.LIZIZ(uri) && !c2228541C4b.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C2228541C4b c2228541C4b2 = (C2228541C4b) it2.next();
            c2228541C4b2.LJIIJJI = System.currentTimeMillis();
            arrayList.add(c2228541C4b2);
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, (MiniAppCookieStore) arrayList, (List<C2228541C4b>) 5));
        return arrayList;
    }

    public final synchronized boolean LIZIZ(List<C2228541C4b> setCookies) {
        Intrinsics.checkNotNullParameter(setCookies, "setCookies");
        if (setCookies.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCookies) {
            C2228541C4b c2228541C4b = (C2228541C4b) obj;
            if (!c2228541C4b.LIZ() && c2228541C4b.LIZ.length() + c2228541C4b.LIZIZ.length() + c2228541C4b.LIZJ.length() < 4096) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2228541C4b c2228541C4b2 = (C2228541C4b) it.next();
            this.LIZIZ.remove(c2228541C4b2);
            this.LIZIZ.add(c2228541C4b2);
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.LIZIZ.size() > 1000) {
            List listDropLast = CollectionsKt___CollectionsKt.dropLast(CollectionsKt___CollectionsKt.sortedWith(this.LIZIZ, new AComparatorS78S0000000_25(17)), 1000);
            arrayList2.addAll(listDropLast);
            this.LIZIZ.removeAll(listDropLast);
        }
        if (this.LIZIZ.size() > 50) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C2228541C4b c2228541C4b3 = (C2228541C4b) it2.next();
                HashSet<C2228541C4b> hashSet = this.LIZIZ;
                if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
                    Iterator<C2228541C4b> it3 = hashSet.iterator();
                    int i = 0;
                    while (it3.hasNext()) {
                        if (Intrinsics.areEqual(it3.next().LIZJ, c2228541C4b3.LIZJ) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                    if (i > 50) {
                        List listDropLast2 = CollectionsKt___CollectionsKt.dropLast(CollectionsKt___CollectionsKt.sortedWith(this.LIZIZ, new AComparatorS78S0000000_25(18)), 50);
                        arrayList2.addAll(listDropLast2);
                        this.LIZIZ.removeAll(listDropLast2);
                    }
                }
            }
        }
        CpRequestHelper.LJIIL(new ALambdaS320S0300000_47((List) arrayList, (List<C2228541C4b>) arrayList2, (ArrayList<C2228541C4b>) this, (MiniAppCookieStore) 3));
        return true;
    }

    public MiniAppCookieStore(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        String absolutePath = new File(PathUtil.getAppCookieDir(context, appId), "cookies.db").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "mCookieDbFile.absolutePath");
        C1C4Z c1c4z = new C1C4Z(context, absolutePath);
        this.LIZ = c1c4z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C2228541C4b c2228541C4b : (List) c1c4z.rawQuery("select name,value,domain,version,expires_utc,path,is_secure,is_httponly,is_persistent,host_only,creation_utc,last_access_utc from cookies", CollectionsKt__CollectionsKt.emptyList(), AFLambdaS406S0000000_47.get$arr$(3))) {
            if (c2228541C4b.LJIIIIZZ && !c2228541C4b.LIZ()) {
                arrayList2.add(c2228541C4b);
            } else {
                arrayList.add(c2228541C4b);
            }
        }
        this.LIZIZ = new HashSet<>(arrayList2);
        if (!arrayList.isEmpty()) {
            BdpPool.postIOQuickly(new ALambdaS572S0200000_47(this, (MiniAppCookieStore) arrayList, (ArrayList<C2228541C4b>) 4));
        }
    }
}
