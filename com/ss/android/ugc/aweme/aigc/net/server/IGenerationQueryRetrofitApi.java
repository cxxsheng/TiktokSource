package com.ss.android.ugc.aweme.aigc.net.server;

import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import io.reactivex.Observable;
import kotlin.Deprecated;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface IGenerationQueryRetrofitApi {
    @Deprecated(message = "老的query接口，多模态统一了入参还有返回结果，请用queryTask2")
    @GET("/aweme/v1/ai/generation/query/")
    Observable<AICreationQueueTaskResponse> queryTask(@Query("task_queries") String str, @Query("need_raw_media") boolean z, @Query("query_scene") int i, @Query("query_source") String str2, @Query("conversation_short_id") String str3, @Query("server_msg_id") String str4, @Query("use_new") boolean z2);

    @GET("/aweme/v1/ai/generation/query/")
    Observable<AICreationQueueTaskResponse> queryTask2(@Query("task_queries") String str, @Query("need_raw_media") boolean z, @Query("query_source") String str2, @Query("use_new") boolean z2);
}
