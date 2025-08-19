package com.ss.android.ugc.aweme.feed.llm.api;

import X.AnonymousClass0308;
import X.C1918920zvT;
import X.C2029207qR;
import X.C2049407th;
import X.C2318708w2;
import X.C2318908w4;
import X.C409270FuU;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface LLMRecommendWordApi {
    public static final C2318708w2 LIZ = C2318708w2.LIZ;

    @POST("aweme/v2/content/consume/llm/chat/")
    Object chat(@Query("input") String str, @Query("type") int i, @Query("session_id") String str2, Continuation<? super C409270FuU> continuation);

    @GET("/aweme/v2/content/consume/llm/word/list/")
    Object getWordList(@Query("text") int i, Continuation<? super LLMWordListResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/react/")
    Object reactCardWord(@Query("req_id") String str, @Query("item_id") String str2, @Query("gid") String str3, @Query("is_delete") boolean z, @Body C2318908w4 c2318908w4, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/react/")
    Object reactWord(@Query("status") int i, @Body C2049407th c2049407th, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/react/")
    Object reactWordV2(@Query("req_id") String str, @Query("item_id") String str2, @Query("gid") String str3, @Body C1918920zvT c1918920zvT, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/show/update/")
    Object showCardWords(@Query("req_id") String str, @Query("item_id") String str2, @Query("gid") String str3, @Body AnonymousClass0308 anonymousClass0308, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/show/update/")
    Object showWord(@Body C2029207qR c2029207qR, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/show/update/")
    Object showWordV2(@Query("req_id") String str, @Query("item_id") String str2, @Query("gid") String str3, @Body C1918920zvT c1918920zvT, Continuation<? super BaseResponse> continuation);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v2/content/consume/llm/word/update/")
    Object updateWord(@Query("option") int i, @Body C2049407th c2049407th, Continuation<? super BaseResponse> continuation);
}
