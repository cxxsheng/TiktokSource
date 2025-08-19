package com.ss.android.ugc.aweme.session.cleaner;

import X.C1279310jHq;
import X.C1279330jHs;
import X.C1279350jHu;
import android.content.Context;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SessionHistory {
    public final long LIZ;
    public CopyOnWriteArrayList<C1279330jHs> LIZIZ;
    public final Lazy LIZJ;

    public final Keva LIZJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final void LIZ() {
        if (this.LIZIZ == null) {
            CollectionsKt__CollectionsKt.emptyList();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList = this.LIZIZ;
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        ArrayList arrayList = new ArrayList();
        Iterator<C1279330jHs> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1279330jHs next = it.next();
            if (next.LIZ() + this.LIZ < jCurrentTimeMillis) {
                arrayList.add(next);
            }
        }
        CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList2 = this.LIZIZ;
        Intrinsics.checkNotNull(copyOnWriteArrayList2);
        copyOnWriteArrayList2.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String strLIZIZ = ((C1279330jHs) it2.next()).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            arrayList2.add(strLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[Catch: Exception -> 0x003b, TRY_ENTER, TryCatch #0 {Exception -> 0x003b, blocks: (B:7:0x0013, B:11:0x0035, B:8:0x0019, B:10:0x001f), top: B:16:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r5 = this;
            java.util.concurrent.CopyOnWriteArrayList<X.0jHs> r0 = r5.LIZIZ
            if (r0 != 0) goto L55
            com.bytedance.keva.Keva r2 = r5.LIZJ()
            java.lang.String r1 = "sessionIds"
            java.lang.String r0 = ""
            java.lang.String r2 = r2.getString(r1, r0)
            if (r2 == 0) goto L13
            goto L19
        L13:
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Exception -> L3b
            r0.<init>()     // Catch: java.lang.Exception -> L3b
            goto L35
        L19:
            int r0 = r2.length()     // Catch: java.lang.Exception -> L3b
            if (r0 <= 0) goto L13
            X.0jHt r0 = new X.0jHt     // Catch: java.lang.Exception -> L3b
            r0.<init>()     // Catch: java.lang.Exception -> L3b
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Exception -> L3b
            java.lang.String r0 = "getType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L3b
            com.google.gson.Gson r0 = X.C1279310jHq.LIZ     // Catch: java.lang.Exception -> L3b
            java.lang.Object r0 = r0.fromJson(r2, r1)     // Catch: java.lang.Exception -> L3b
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Exception -> L3b
        L35:
            r5.LIZIZ = r0     // Catch: java.lang.Exception -> L3b
            r5.LIZ()     // Catch: java.lang.Exception -> L3b
            return
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ses.cle9.ses5"
            java.lang.String r2 = "enssesids"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r5.LIZIZ = r0
            com.bytedance.keva.Keva r0 = r5.LIZJ()
            r0.clear()
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.session.cleaner.SessionHistory.LIZIZ():void");
    }

    public SessionHistory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 86400000L;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1369));
    }

    public final void LIZLLL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LIZIZ();
        C1279330jHs c1279330jHsLIZ = C1279350jHu.LIZ(sessionId);
        CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList = this.LIZIZ;
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        if (copyOnWriteArrayList.contains(c1279330jHsLIZ)) {
            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList2 = this.LIZIZ;
            Intrinsics.checkNotNull(copyOnWriteArrayList2);
            copyOnWriteArrayList2.remove(c1279330jHsLIZ);
        }
        LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(this.LIZIZ)));
    }
}
