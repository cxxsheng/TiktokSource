package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net;

import X.C19854312fS;
import X.C21324518Qm;
import X.C805502yY;
import X.C965790b8A;
import X.C965800b8B;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugRequest;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes47.dex */
public interface IGuideAINetAPI {
    public static final C19854312fS LIZ = C19854312fS.LIZ;

    @POST("/api/future/odin_pro/v1/get_dynamic_data")
    Call<C965790b8A> getDynamicData(@Body C21324518Qm c21324518Qm);

    @POST("/api/marketing/odin/v1/get_stream_data")
    @Streaming
    Call<TypedInput> getDynamicStreamData(@Body C805502yY c805502yY);

    @POST("/api/future/odin_pro/v1/get_search_word")
    Observable<SearchWordResponseData> getSearchWord(@Body SearchWordRequestData searchWordRequestData);

    @POST("/api/future/odin_pro/v1/get_static_data")
    Observable<C965800b8B> getStaticData(@Body C21324518Qm c21324518Qm);

    @GET("/api/future/odin_pro/v1/get_sug_list")
    Call<TipSugResponse> getSugList(@Query("op_type") int i, @Query("session_id") String str, @Query("enter_from") String str2);

    @POST("/api/future/odin_pro/v1/get_input_list")
    Call<InputSuggestSugResponse> getSugList(@Body InputSuggestSugRequest inputSuggestSugRequest);

    @POST("/api/future/odin_pro/v1/stream_odin_chat")
    @Streaming
    Call<TypedInput> postChat(@Body RequestBody requestBody, @ExtraInfo Object obj);

    @POST("/api/marketing/odin/v1/submit_feed_back")
    Observable<SubmitFeedBackResponseData> postSubmitFeedback(@Body SubmitFeedBackRequestData submitFeedBackRequestData);
}
