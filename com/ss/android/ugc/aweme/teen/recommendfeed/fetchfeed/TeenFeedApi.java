package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed;

import X.C1259950imc;
import X.C997103oM;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenAwemeListResp;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenFeedItemList;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorResp;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenSubscribeNew;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenFeedApi {
    public static final TeenFeedApi LIZ = new TeenFeedApi();
    public static boolean LIZIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(616));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(617));

    public interface RetrofitApi {
        @GET("/aweme/v1/minor/feed/")
        @Priority(2)
        Observable<TeenFeedItemList> fetchRecommendFeed(@Query("type") int i, @Query("pull_type") int i2, @Query("gender") Integer num, @Query("birthday") String str, @Query("stick_item_ids") String str2, @Query("interest_channel_id") String str3, @Query("age_scope") Integer num2, @Query("age") Integer num3, @Query("is_double_column") int i3);

        @GET("/aweme/v1/minor/subscribe/feed/")
        @Priority(2)
        Observable<TeenFeedItemList> fetchSubscribeFeed(@Query("cursor") long j, @Query("count") int i, @Query("stick_item_ids") String str);

        @GET("/aweme/v1/minor/feed/")
        @Priority(2)
        Object fetchSuspendRecommendFeed(@Query("type") int i, @Query("pull_type") int i2, @Query("gender") Integer num, @Query("birthday") String str, @Query("stick_item_ids") String str2, @Query("interest_channel_id") String str3, @Query("age_scope") Integer num2, @Query("age") Integer num3, @Query("is_double_column") int i3, Continuation<? super TeenFeedItemList> continuation);

        @GET("/aweme/v1/minor/multi/item/info/")
        Observable<TeenAwemeListResp> getAwemeList(@Query("aweme_ids") String str);

        @GET("/aweme/v1/minor/recommend/author/")
        Observable<TeenRecommendAuthorResp> getRecommendAuthor(@Query("opt_type") int i, @Query("age") Integer num, @Query("gender") Integer num2, @Query("count") int i2);

        @GET("/aweme/v1/minor/subscribe/status/")
        Observable<BaseResponse> recordStatus(@Query("item_id") String str);

        @GET("/aweme/v1/minor/subscribe/new/")
        Observable<TeenSubscribeNew> subscribeHasNew();
    }

    public static RetrofitApi LIZJ() {
        return (RetrofitApi) LIZJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(int r20, java.lang.String r21, java.lang.String r22, java.lang.Integer r23, java.lang.Integer r24, boolean r25, kotlin.coroutines.Continuation r26) {
        /*
            r19 = this;
            r9 = 0
            r13 = 0
            r3 = r26
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi$fetchSuspendRecommendFeed$1
            r7 = r19
            if (r0 == 0) goto L88
            r6 = r3
            com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi$fetchSuspendRecommendFeed$1 r6 = (com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi$fetchSuspendRecommendFeed$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L88
            int r2 = r2 - r1
            r6.label = r2
        L18:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L3f
            if (r0 != r3) goto L8e
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r2)
        L2b:
            r0.getClass()
            X.0imc r1 = X.C997103oM.LIZ
            boolean r0 = r1.LJ
            if (r0 == 0) goto L3e
            java.lang.String r0 = "feed_net_api_to_feed_api"
            r1.LJI(r0, r4)
            java.lang.String r0 = "feed_api_to_ui_response"
            r1.LIZLLL(r0, r4)
        L3e:
            return r2
        L3f:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0imc r8 = X.C997103oM.LIZ
            boolean r0 = r8.LJ
            java.lang.String r1 = "feed_compose_params"
            if (r0 == 0) goto L52
            java.lang.String r0 = "feed_request_to_feed_api"
            r8.LJI(r0, r9)
            r8.LIZLLL(r1, r9)
        L52:
            boolean r0 = r8.LJ
            if (r0 == 0) goto L62
            r8.LJI(r1, r9)
            java.lang.String r2 = "feed_api_to_net_api"
            long r0 = java.lang.System.currentTimeMillis()
            r8.LIZJ(r2, r0, r9)
        L62:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi.LIZLLL
            java.lang.Object r8 = r0.getValue()
            com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi$RetrofitApi r8 = (com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi.RetrofitApi) r8
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r20)
            r6.L$0 = r7
            r6.label = r3
            r17 = r25
            r15 = r23
            r14 = r22
            r12 = r21
            r16 = r24
            r10 = r9
            r18 = r6
            java.lang.Object r2 = r8.fetchSuspendRecommendFeed(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            if (r2 != r5) goto L86
            return r5
        L86:
            r0 = r7
            goto L2b
        L88:
            com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi$fetchSuspendRecommendFeed$1 r6 = new com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi$fetchSuspendRecommendFeed$1
            r6.<init>(r7, r3)
            goto L18
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi.LIZIZ(int, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Observable LIZ(int i, int i2, String birthday, String str, String str2, boolean z, Integer num, Integer num2, boolean z2) {
        RetrofitApi retrofitApiLIZJ;
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_request_to_feed_api", false);
            c1259950imc.LIZLLL("feed_compose_params", false);
        }
        if (z) {
            retrofitApiLIZJ = (RetrofitApi) LIZLLL.getValue();
        } else {
            retrofitApiLIZJ = LIZJ();
        }
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_compose_params", false);
            c1259950imc.LIZJ("feed_api_to_net_api", System.currentTimeMillis(), false);
        }
        Observable<TeenFeedItemList> observableFetchRecommendFeed = retrofitApiLIZJ.fetchRecommendFeed(0, i, Integer.valueOf(i2), birthday, str, str2, num, num2, z2 ? 1 : 0);
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_net_api_to_feed_api", false);
            c1259950imc.LIZLLL("feed_api_to_ui_response", false);
        }
        return observableFetchRecommendFeed;
    }
}
