package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;
import kotlinx.coroutines.Deferred;

/* loaded from: classes5.dex */
public interface PastMemoryThemeVideoExitApi {
    @FormUrlEncoded
    @POST("/aweme/v1/past_memory/exit/topic/")
    Deferred<PastMemoryThemeVideoExitResponse> exit(@FieldMap Map<String, String> map);
}
