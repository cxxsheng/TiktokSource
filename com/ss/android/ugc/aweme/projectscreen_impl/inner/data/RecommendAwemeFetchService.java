package com.ss.android.ugc.aweme.projectscreen_impl.inner.data;

import X.C1220830hlW;

/* loaded from: classes20.dex */
public final class RecommendAwemeFetchService extends C1220830hlW {
    public final String LIZIZ = "/aweme/v2/screen/casting/feed/";

    @Override // X.C1220830hlW
    public final String LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    @Override // X.C1220830hlW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.HashMap<java.lang.String, java.lang.String> r18, int r19, kotlin.coroutines.Continuation<? super X.C2264911DeA> r20) {
        /*
            r17 = this;
            r3 = r20
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService$loadMoreCastInnerAwemeList$1
            r4 = r17
            if (r0 == 0) goto L28
            r12 = r3
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService$loadMoreCastInnerAwemeList$1 r12 = (com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService$loadMoreCastInnerAwemeList$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r12.label = r2
        L16:
            java.lang.Object r2 = r12.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r0 = 1
            if (r1 == 0) goto L36
            if (r1 != r0) goto L2e
            java.lang.Object r4 = r12.L$0
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService r4 = (com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService) r4
            goto L51
        L28:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService$loadMoreCastInnerAwemeList$1 r12 = new com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService$loadMoreCastInnerAwemeList$1
            r12.<init>(r4, r3)
            goto L16
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r2)
            com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi$Api r5 = com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi.LIZ()     // Catch: java.lang.Exception -> L8f
            r10 = 10
            r12.L$0 = r4     // Catch: java.lang.Exception -> L8f
            r12.label = r0     // Catch: java.lang.Exception -> L8f
            r6 = 0
            r11 = r19
            r8 = r6
            java.lang.Object r2 = r5.getRecommendCastInnerAwemes(r6, r8, r10, r11, r12)     // Catch: java.lang.Exception -> L8f
            if (r2 != r3) goto L4f
            return r3
        L4f:
            r4 = r4
            goto L54
        L51:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L8d
        L54:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r2 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r2     // Catch: java.lang.Exception -> L8d
            X.1DeA r6 = new X.1DeA     // Catch: java.lang.Exception -> L8d
            java.lang.String r7 = r4.LIZIZ     // Catch: java.lang.Exception -> L8d
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r0 = X.C2264821De1.LIZ     // Catch: java.lang.Exception -> L8d
            java.util.List r0 = r2.getItems()     // Catch: java.lang.Exception -> L8d
            java.util.List r8 = X.C2264821De1.LIZIZ(r0)     // Catch: java.lang.Exception -> L8d
            int r0 = r2.getHasMore()     // Catch: java.lang.Exception -> L8d
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L8d
            r10 = 0
            long r0 = r2.getMaxCursor()     // Catch: java.lang.Exception -> L8d
            java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)     // Catch: java.lang.Exception -> L8d
            long r0 = r2.getMinCursor()     // Catch: java.lang.Exception -> L8d
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r13 = "success"
            int r0 = r2.status_code     // Catch: java.lang.Exception -> L8d
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r15 = r2.status_msg     // Catch: java.lang.Exception -> L8d
            r16 = 8
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L8d
            return r6
        L8d:
            r5 = move-exception
            goto L91
        L8f:
            r5 = move-exception
            r4 = r4
        L91:
            java.lang.String r3 = "c.s.a.u.aw.pro20.inn1.dat.RecommendAwemeFetchService"
            java.lang.String r2 = "loadMoreCastInnerAwemeList"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            X.1DeA r6 = new X.1DeA
            java.lang.String r1 = r4.LIZIZ
            r8 = 0
            java.lang.String r13 = "fail"
            int r0 = X.C21237017wz.LIZ(r5)
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r15 = r5.getMessage()
            r16 = 62
            r6 = r6
            r7 = r1
            r9 = r8
            r10 = r8
            r11 = r8
            r12 = r8
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.data.RecommendAwemeFetchService.LIZJ(java.util.HashMap, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
