package com.ss.android.ugc.aweme.story.shootvideo.publish.upload.api;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedHashMap;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface CreateStoryApi$API {
    @FormUrlEncoded
    @POST("/aweme/v1/life/create/story/")
    ListenableFuture<CreateStoryApi$CreateStoryResponse> createStory(@Field("media_id") String str, @FieldMap LinkedHashMap<String, String> linkedHashMap);
}
