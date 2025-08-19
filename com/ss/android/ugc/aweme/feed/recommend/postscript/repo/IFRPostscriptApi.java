package com.ss.android.ugc.aweme.feed.recommend.postscript.repo;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface IFRPostscriptApi {
    @FormUrlEncoded
    @POST("/aweme/v1/familiar/recommend/postscript/delete/")
    Object deleteSuspend(@FieldMap Map<String, String> map, Continuation<? super FRPostscriptDeleteResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/familiar/recommend/postscript/submit/")
    Object submitSuspend(@FieldMap Map<String, String> map, Continuation<? super FRPostscriptSubmitResponse> continuation);
}
