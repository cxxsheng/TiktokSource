package com.ss.android.ugc.aweme.search.tag.network.api;

import bolts.Task;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchVTagResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes20.dex */
public final class SearchVTagApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(828));

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/search/vtag/")
        @Priority(3)
        Task<SearchVTagResponse> fetchSearchVTag(@Field("aweme_id") String str, @Field("author_id") String str2, @Field("extra_info") String str3);
    }
}
