package com.ss.android.ugc.aweme.projectscreen_impl.inner.data;

import X.C1220830hlW;

/* loaded from: classes20.dex */
public final class LandscapeAwemeFetchService extends C1220830hlW {
    public final String LIZIZ = "/aweme/v1/horizontal/feed/";

    @Override // X.C1220830hlW
    public final String LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // X.C1220830hlW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.HashMap<java.lang.String, java.lang.String> r18, int r19, kotlin.coroutines.Continuation<? super X.C2264911DeA> r20) {
        /*
            r17 = this;
            r3 = r20
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1
            r6 = r17
            if (r0 == 0) goto L2c
            r5 = r3
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1 r5 = (com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2c
            int r2 = r2 - r1
            r5.label = r2
        L16:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L3a
            if (r0 != r1) goto L32
            java.lang.Object r3 = r5.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService r5 = (com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService) r5
            goto L57
        L2c:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1 r5 = new com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1
            r5.<init>(r6, r3)
            goto L16
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            kotlin.ResultKt.throwOnFailure(r2)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L9f
            r3.<init>()     // Catch: java.lang.Exception -> L9f
            com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi$Api r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi.LIZ()     // Catch: java.lang.Exception -> L9f
            r5.L$0 = r6     // Catch: java.lang.Exception -> L9f
            r5.L$1 = r3     // Catch: java.lang.Exception -> L9f
            r5.label = r1     // Catch: java.lang.Exception -> L9f
            r2 = r19
            java.lang.Object r2 = r0.getLandscapeCastInnerAwemes(r2, r1, r5)     // Catch: java.lang.Exception -> L9f
            if (r2 != r4) goto L55
            return r4
        L55:
            r5 = r6
            goto L5a
        L57:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L9d
        L5a:
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedResponse r2 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedResponse) r2     // Catch: java.lang.Exception -> L9d
            java.util.ArrayList<com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem> r0 = r2.items     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L7c
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L9d
        L64:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L9d
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r0     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L64
            r3.add(r0)     // Catch: java.lang.Exception -> L9d
            goto L64
        L7c:
            X.1DeA r6 = new X.1DeA     // Catch: java.lang.Exception -> L9d
            java.lang.String r7 = r5.LIZIZ     // Catch: java.lang.Exception -> L9d
            java.util.List r8 = X.C2264821De1.LIZIZ(r3)     // Catch: java.lang.Exception -> L9d
            int r0 = r2.hasMore     // Catch: java.lang.Exception -> L9d
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L9d
            r10 = 0
            java.lang.String r13 = "success"
            int r0 = r2.statusCode     // Catch: java.lang.Exception -> L9d
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L9d
            java.lang.String r15 = r2.statusMsg     // Catch: java.lang.Exception -> L9d
            r16 = 56
            r11 = r10
            r12 = r10
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L9d
            return r6
        L9d:
            r4 = move-exception
            goto La1
        L9f:
            r4 = move-exception
            r5 = r6
        La1:
            java.lang.String r3 = "c.s.a.u.aw.pro20.inn1.dat.LandscapeAwemeFetchService"
            java.lang.String r2 = "loadMoreCastInnerAwemeList"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.1DeA r1 = new X.1DeA
            java.lang.String r2 = r5.LIZIZ
            r3 = 0
            java.lang.String r8 = "fail"
            int r0 = X.C21237017wz.LIZ(r4)
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r10 = r4.getMessage()
            r11 = 62
            r4 = r3
            r5 = r3
            r6 = r3
            r7 = r3
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService.LIZJ(java.util.HashMap, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
