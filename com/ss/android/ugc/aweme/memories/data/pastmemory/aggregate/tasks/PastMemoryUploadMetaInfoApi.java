package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.memories.data.model.PastMemoryUploadMetaInfoResponse;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface PastMemoryUploadMetaInfoApi {
    @FormUrlEncoded
    @POST("/aweme/v1/past_memory/upload/media/info/")
    Object uploadMetaInfo(@Field("is_first_upload") boolean z, @FieldMap Map<String, String> map, Continuation<? super PastMemoryUploadMetaInfoResponse> continuation);
}
