package com.ss.android.ugc.aweme.search.tag.network.api;

import bolts.Task;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchLongpressTagResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import retrofit2.http.Multipart;

/* loaded from: classes20.dex */
public final class SearchLongpressTagApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(827));

    public interface RealApi {
        @POST("/aweme/v1/search/visual_longpress/key_msg")
        @Priority(3)
        @Multipart
        Task<SearchLongpressTagResponse> fetchSearchLongpressTag(@Part("image") TypedOutput typedOutput, @Part("gid") String str, @Part("author_id") String str2, @Part("frame_time") Integer num);
    }
}
