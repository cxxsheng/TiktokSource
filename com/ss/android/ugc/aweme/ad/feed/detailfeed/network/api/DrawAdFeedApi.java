package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdV2Response;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface DrawAdFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/api/ad/v1/inspire/")
    Object getAdFeedInternal(@Query("ad_count") Integer num, @Query("ad_from") String str, @Query("creator_id") String str2, @Query("pull_type") int i, @Query("reward_type") int i2, @Query("pre_send_count") int i3, @Query("context_trace") String str3, @Query("ad_session") String str4, @Query("launch_times") Integer num2, @Query("feed_recommend_req_index") Integer num3, Continuation<? super SsResponse<DrawAdV2Response>> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static int LIZIZ;
        public static final DrawAdFeedApi LIZJ;

        static {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ad.zijieapi.com").create(DrawAdFeedApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            LIZJ = (DrawAdFeedApi) objCreate;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(java.lang.Integer r16, java.lang.String r17, java.lang.String r18, int r19, int r20, int r21, java.lang.String r22, java.lang.String r23, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdV2Response> r24) {
            /*
                r15 = this;
                r3 = r24
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion$getAdFeed$1
                if (r0 == 0) goto L6e
                r14 = r3
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion$getAdFeed$1 r14 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion$getAdFeed$1) r14
                int r2 = r14.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L6e
                int r2 = r2 - r1
                r14.label = r2
            L14:
                java.lang.Object r3 = r14.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r0 = 1
                if (r1 == 0) goto L38
                if (r1 != r0) goto L74
                java.lang.Object r1 = r14.L$0
                kotlin.ResultKt.throwOnFailure(r3)
            L26:
                com.bytedance.retrofit2.SsResponse r3 = (com.bytedance.retrofit2.SsResponse) r3
                r0 = 151(0x97, float:2.12E-43)
                kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = kotlin.jvm.internal.AFLambdaS342S0000000_44.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = (kotlin.jvm.internal.AFLambdaS342S0000000_44) r0
                r1.getClass()
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse r0 = X.C19D5.LIZ(r3, r0)
                return r0
            L38:
                kotlin.ResultKt.throwOnFailure(r3)
                X.19D5 r1 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse.Companion
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi r3 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi.Companion.LIZJ
                r14.L$0 = r1
                r14.label = r0
                int r0 = com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.LIZ()
                java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion r0 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi.LIZ
                int r0 = com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi.Companion.LIZIZ
                int r0 = r0 + 1
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi.Companion.LIZIZ = r0
                java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
                r11 = r23
                r10 = r22
                r9 = r21
                r8 = r20
                r7 = r19
                r6 = r18
                r5 = r17
                r4 = r16
                java.lang.Object r3 = r3.getAdFeedInternal(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                if (r3 != r2) goto L26
                return r2
            L6e:
                com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion$getAdFeed$1 r14 = new com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion$getAdFeed$1
                r14.<init>(r15, r3)
                goto L14
            L74:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi.Companion.LIZ(java.lang.Integer, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
