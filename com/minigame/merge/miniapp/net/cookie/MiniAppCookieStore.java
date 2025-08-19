package com.minigame.merge.miniapp.net.cookie;

import X.C2228531C4a;
import X.C2228551C4c;
import Y.AComparatorS78S0000000_25;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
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
    public final C2228531C4a LIZ;
    public final HashSet<C2228551C4c> LIZIZ;

    public final synchronized List<C2228551C4c> LIZ(Uri uri) {
        ArrayList arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        HashSet<C2228551C4c> hashSet = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C2228551C4c> it = hashSet.iterator();
        while (it.hasNext()) {
            C2228551C4c next = it.next();
            C2228551C4c c2228551C4c = next;
            if (c2228551C4c.LIZIZ(uri) && !c2228551C4c.LIZ()) {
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
            C2228551C4c c2228551C4c2 = (C2228551C4c) it2.next();
            c2228551C4c2.LJIIJJI = System.currentTimeMillis();
            arrayList.add(c2228551C4c2);
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, (MiniAppCookieStore) arrayList, (List<C2228551C4c>) 35));
        return arrayList;
    }

    public final synchronized boolean LIZIZ(List<C2228551C4c> setCookies) {
        Intrinsics.checkNotNullParameter(setCookies, "setCookies");
        if (setCookies.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCookies) {
            C2228551C4c c2228551C4c = (C2228551C4c) obj;
            if (!c2228551C4c.LIZ() && c2228551C4c.LIZ.length() + c2228551C4c.LIZIZ.length() + c2228551C4c.LIZJ.length() < 4096) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2228551C4c c2228551C4c2 = (C2228551C4c) it.next();
            this.LIZIZ.remove(c2228551C4c2);
            this.LIZIZ.add(c2228551C4c2);
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.LIZIZ.size() > 1000) {
            List listDropLast = CollectionsKt___CollectionsKt.dropLast(CollectionsKt___CollectionsKt.sortedWith(this.LIZIZ, new AComparatorS78S0000000_25(30)), 1000);
            arrayList2.addAll(listDropLast);
            this.LIZIZ.removeAll(listDropLast);
        }
        if (this.LIZIZ.size() > 50) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C2228551C4c c2228551C4c3 = (C2228551C4c) it2.next();
                HashSet<C2228551C4c> hashSet = this.LIZIZ;
                if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
                    Iterator<C2228551C4c> it3 = hashSet.iterator();
                    int i = 0;
                    while (it3.hasNext()) {
                        if (Intrinsics.areEqual(it3.next().LIZJ, c2228551C4c3.LIZJ) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                    if (i > 50) {
                        List listDropLast2 = CollectionsKt___CollectionsKt.dropLast(CollectionsKt___CollectionsKt.sortedWith(this.LIZIZ, new AComparatorS78S0000000_25(31)), 50);
                        arrayList2.addAll(listDropLast2);
                        this.LIZIZ.removeAll(listDropLast2);
                    }
                }
            }
        }
        BdpLogger.i("MiniAppCookieStore", "update: " + arrayList + ", drop: " + arrayList2);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS320S0300000_47((List) arrayList, (List<C2228551C4c>) this, (MiniAppCookieStore) arrayList2, (ArrayList<C2228551C4c>) 19));
        return true;
    }

    public MiniAppCookieStore(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        String absolutePath = new File(PathUtil.getAppCookieDir(context, appId), "cookies.db").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "mCookieDbFile.absolutePath");
        C2228531C4a c2228531C4a = new C2228531C4a(context, absolutePath);
        this.LIZ = c2228531C4a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C2228551C4c c2228551C4c : (List) c2228531C4a.rawQuery("select name,value,domain,version,expires_utc,path,is_secure,is_httponly,is_persistent,host_only,creation_utc,last_access_utc from cookies", CollectionsKt__CollectionsKt.emptyList(), AFLambdaS406S0000000_47.get$arr$(8))) {
            if (c2228551C4c.LJIIIIZZ && !c2228551C4c.LIZ()) {
                arrayList2.add(c2228551C4c);
            } else {
                arrayList.add(c2228551C4c);
            }
        }
        this.LIZIZ = new HashSet<>(arrayList2);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, (MiniAppCookieStore) arrayList, (ArrayList<C2228551C4c>) 34));
    }
}
