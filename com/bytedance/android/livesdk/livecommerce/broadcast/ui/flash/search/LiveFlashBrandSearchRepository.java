package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search;

import X.C15YX;
import X.C1880860yw5;
import X.C19871112iA;
import X.InterfaceC533050Koe;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes32.dex */
public final class LiveFlashBrandSearchRepository implements InterfaceC533050Koe {
    public final C15YX LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public boolean LJFF;

    @Override // X.InterfaceC533050Koe
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC533050Koe
    public final boolean LIZJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC533050Koe
    public final String LJ() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    @Override // X.InterfaceC533050Koe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>> LIZLLL() {
        /*
            r10 = this;
            X.15YX r0 = r10.LIZ
            java.lang.String r9 = ""
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto Ld
        Lc:
            r0 = r9
        Ld:
            X.0yw5 r8 = LJFF(r0)
            if (r8 == 0) goto L69
            boolean r1 = r8.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L69
        L1a:
            r10.LJFF = r0
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            X.15YX r0 = r10.LIZ
            if (r0 == 0) goto Ld6
            java.util.List r7 = r0.LIZLLL()
            if (r7 == 0) goto Ld6
            if (r8 == 0) goto L38
            java.util.List r4 = r8.LIZ()
            if (r4 != 0) goto L3c
        L38:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L3c:
            kotlin.ranges.IntRange r0 = kotlin.collections.CollectionsKt.getIndices(r7)
            java.util.Iterator r3 = r0.iterator()
        L44:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6b
            r0 = r3
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r2 = r0.nextInt()
            int r0 = r4.size()
            if (r0 <= r2) goto L67
            java.lang.Object r1 = r4.get(r2)
        L5b:
            java.lang.Object r0 = r7.get(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5.add(r0)
            goto L44
        L67:
            r1 = r9
            goto L5b
        L69:
            r0 = 0
            goto L1a
        L6b:
            if (r8 == 0) goto Ld6
            java.util.Map r0 = r8.LIZJ()
            if (r0 == 0) goto Ld6
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r7 = r0.iterator()
        L7b:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld6
            java.lang.Object r3 = r7.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r1 = r3.getValue()     // Catch: java.lang.Exception -> Lbe
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> Lbe
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lbe
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Exception -> Lbe
            r2.<init>(r0)     // Catch: java.lang.Exception -> Lbe
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> Lbe
        L9c:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> Lbe
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> Lbe
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> Lbe
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> Lbe
            java.lang.Object r0 = r5.get(r0)     // Catch: java.lang.Exception -> Lbe
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Exception -> Lbe
            r2.add(r0)     // Catch: java.lang.Exception -> Lbe
            goto L9c
        Lb6:
            java.lang.Object r0 = r3.getKey()     // Catch: java.lang.Exception -> Lbe
            r6.put(r0, r2)     // Catch: java.lang.Exception -> Lbe
            goto L7b
        Lbe:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.bro.ui.fla.sea.liv317"
            java.lang.String r2 = "goridma"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
            goto L7b
        Ld6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashBrandSearchRepository.LIZLLL():java.util.Map");
    }

    public static C1880860yw5 LJFF(String str) {
        try {
            return (C1880860yw5) C19871112iA.LIZ.fromJson(str, C1880860yw5.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.sea.liv317", "con1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    @Override // X.InterfaceC533050Koe
    public final Object LIZ(String str, Continuation<? super List<Pair<String, String>>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LiveFlashBrandSearchRepository$searchData$2(this, str, null), continuation);
    }

    public LiveFlashBrandSearchRepository(C15YX c15yx, String categoryId, String shopId, String originText, String defaultString) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(originText, "originText");
        Intrinsics.checkNotNullParameter(defaultString, "defaultString");
        this.LIZ = c15yx;
        this.LIZIZ = categoryId;
        this.LIZJ = shopId;
        this.LIZLLL = originText;
        this.LJ = defaultString;
    }
}
