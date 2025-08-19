package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.SearchTextCopyResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface SearchTextCopyApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SearchTextCopyApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(291));
    }

    @GET("/aweme/v1/search/video/copywite/getword/")
    Task<SearchTextCopyResponse> getTextList(@Query("gid") String str, @Query("is_aweme_image") String str2);

    @GET("/aweme/v1/search/video/copywite/increment/")
    Task<SearchTextCopyResponse> postCopiedIdList(@Query("gid") String str, @Query("cpw_ids") String str2, @Query("is_aweme_image") String str3);
}
