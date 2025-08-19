package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C08D0;
import X.C090C;
import X.C097Y;
import X.C2341908zm;
import X.C2342508zs;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager {
    public static final LandscapeFeedCacheManager LIZ = new LandscapeFeedCacheManager();
    public static final long LIZIZ;
    public static Job LIZJ;
    public static final CopyOnWriteArrayList<LandscapeFeedItem> LIZLLL;
    public static Job LJ;
    public static final CopyOnWriteArrayList<C08D0> LJFF;

    static {
        Lazy lazy = LandscapeCacheHelper.LIZ;
        LIZIZ = ((Number) LandscapeCacheHelper.LJ.getValue()).longValue();
        LIZLLL = new CopyOnWriteArrayList<>();
        LJFF = new CopyOnWriteArrayList<>();
    }

    public static boolean LIZIZ() {
        if (!((Boolean) LandscapeCacheHelper.LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LandscapeFeedCache.LIZ;
        if (jCurrentTimeMillis - keva.getLong("cache_time_stamp", 0L) >= LIZIZ || keva.getInt("cache_count", 0) <= 0) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        if (!((Boolean) LandscapeCacheHelper.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Job job = LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = LJ;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        LIZJ = null;
        LJ = null;
        if (!LIZIZ()) {
            C2341908zm.LIZ(new C2342508zs(new Exception("cache is invalid or empty")));
            return;
        }
        C090C c090c = C090C.b;
        LIZJ = C097Y.LIZ(c090c, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.DEFAULT, new LandscapeFeedCacheManager$tryAsyncLoadCache$1(jCurrentTimeMillis, null));
        LJ = C097Y.LIZ(c090c, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new LandscapeFeedCacheManager$tryAsyncLoadCache$2(null));
    }

    public static void LIZJ(String str) {
        if (str == null) {
            return;
        }
        C097Y.LIZ(C090C.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), CoroutineStart.DEFAULT, new LandscapeFeedCacheManager$onPlayed$1(str, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super java.util.List<X.C08D0>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1
            if (r0 == 0) goto L3e
            r4 = r6
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1 r4 = (com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L44
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.util.concurrent.CopyOnWriteArrayList<X.08D0> r0 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LJFF
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.Job r0 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LJ
            if (r0 != 0) goto L35
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L35:
            r4.label = r1
            java.lang.Object r0 = r0.join(r4)
            if (r0 != r2) goto L22
            return r2
        L3e:
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1 r4 = new com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1
            r4.<init>(r5, r6)
            goto L12
        L44:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1
            if (r0 == 0) goto L22
            r5 = r7
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1 r5 = (com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L22
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L30
            if (r0 != r3) goto L28
            java.lang.Object r2 = r5.L$0
            goto L50
        L22:
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1 r5 = new com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1
            r5.<init>(r6, r7)
            goto L12
        L28:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L91
            boolean r0 = LIZIZ()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L89
            kotlinx.coroutines.Job r0 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LIZJ     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L4e
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L91
            r5.J$0 = r1     // Catch: java.lang.Throwable -> L91
            r5.label = r3     // Catch: java.lang.Throwable -> L91
            java.lang.Object r0 = r0.join(r5)     // Catch: java.lang.Throwable -> L91
            if (r0 != r4) goto L4e
            return r4
        L4e:
            r2 = r6
            goto L53
        L50:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L91
        L53:
            kotlinx.coroutines.Job r0 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LJ     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L5f
            boolean r0 = r0.isCompleted()     // Catch: java.lang.Throwable -> L91
            if (r0 != r3) goto L5f
            r0 = 1
            goto L60
        L5f:
            r0 = 0
        L60:
            if (r0 == 0) goto L79
            java.util.concurrent.CopyOnWriteArrayList<X.08D0> r1 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LJFF     // Catch: java.lang.Throwable -> L91
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L91
            r0 = r0 ^ 1
            if (r0 == 0) goto L79
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem> r0 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LIZLLL     // Catch: java.lang.Throwable -> L91
            r2.getClass()     // Catch: java.lang.Throwable -> L91
            LIZ(r0, r1)     // Catch: java.lang.Throwable -> L91
            X.08zq r0 = new X.AbstractC2342008zn() { // from class: X.08zq
                static {
                    /*
                        X.08zq r0 = new X.08zq
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.08zq) X.08zq.LIZ X.08zq
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2342308zq.<clinit>():void");
                }

                @Override // X.AbstractC2342008zn
                public final java.lang.String LIZ() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "get_cache_list"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2342308zq.LIZ():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2342308zq.<init>():void");
                }
            }     // Catch: java.lang.Throwable -> L91
            X.C2341908zm.LIZJ(r0)     // Catch: java.lang.Throwable -> L91
        L79:
            r2.getClass()     // Catch: java.lang.Throwable -> L91
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem> r1 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LIZLLL     // Catch: java.lang.Throwable -> L91
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r1)     // Catch: java.lang.Throwable -> L91
            r1.clear()     // Catch: java.lang.Throwable -> L91
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCache.LIZIZ()
            return r0
        L89:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L91
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCache.LIZIZ()
            return r0
        L91:
            r0 = move-exception
            com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCache.LIZIZ()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager.LJFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZLLL(String from, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(from, "from");
        C097Y.LIZ(C090C.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), CoroutineStart.DEFAULT, new LandscapeFeedCacheManager$startCache$1(list, from, null));
    }

    public static void LIZ(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2) {
        Iterator it = copyOnWriteArrayList2.iterator();
        while (it.hasNext()) {
            C08D0 c08d0 = (C08D0) it.next();
            if (c08d0.LIZJ().length() != 0) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((LandscapeFeedItem) next).getId(), c08d0.LIZJ())) {
                            if (next != null) {
                                copyOnWriteArrayList.remove(next);
                            }
                        }
                    }
                }
            }
        }
        copyOnWriteArrayList2.clear();
    }
}
