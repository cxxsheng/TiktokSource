package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedResponse;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;

/* loaded from: classes17.dex */
public interface VideoDoubleFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("https://ecom.snssdk.com/ecom/video/trend/feed")
    Object fetchAwemeListLoadMore(@Query("aweme_id") String str, @Query("penetrate_data") String str2, @Query("cursor") int i, @Query("count") int i2, @Query("scene_type") int i3, @Query("show_label") String str3, Continuation<? super VideoDoubleFeedResponse> continuation);

    @GET("https://ecom.snssdk.com/ecom/video/trend/feed")
    Observable<VideoDoubleFeedResponse> fetchVideoDoubleFeedData(@Query("aweme_id") String str, @Query("penetrate_data") String str2, @Query("cursor") int i, @Query("count") int i2, @Query("scene_type") int i3, @Query("label_name") String str3);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final VideoDoubleFeedApi LIZIZ = (VideoDoubleFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(VideoDoubleFeedApi.class);

        /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(X.C975720bOB r12, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedResponse> r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1
                if (r0 == 0) goto L46
                r10 = r13
                com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1 r10 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1) r10
                int r2 = r10.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L46
                int r2 = r2 - r1
                r10.label = r2
            L12:
                java.lang.Object r3 = r10.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r0 = 1
                if (r1 == 0) goto L2a
                if (r1 != r0) goto L4c
                kotlin.ResultKt.throwOnFailure(r3)
            L22:
                if (r3 != 0) goto L29
            L24:
                com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedResponse r3 = new com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedResponse
                r3.<init>()
            L29:
                return r3
            L2a:
                kotlin.ResultKt.throwOnFailure(r3)
                com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi r3 = com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi.Companion.LIZIZ
                if (r3 == 0) goto L24
                java.lang.String r4 = r12.LIZ
                java.lang.String r5 = r12.LIZIZ
                int r6 = r12.LIZJ
                int r7 = r12.LIZLLL
                int r8 = r12.LJ
                java.lang.String r9 = r12.LJFF
                r10.label = r0
                java.lang.Object r3 = r3.fetchAwemeListLoadMore(r4, r5, r6, r7, r8, r9, r10)
                if (r3 != r2) goto L22
                return r2
            L46:
                com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1 r10 = new com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi$Companion$fetchAwemeListLoadMore$1
                r10.<init>(r11, r13)
                goto L12
            L4c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi.Companion.LIZ(X.0bOB, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
