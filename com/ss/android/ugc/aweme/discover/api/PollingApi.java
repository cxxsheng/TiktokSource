package com.ss.android.ugc.aweme.discover.api;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.ugc.aweme.search.realtime.PollingApiResponse;
import com.ss.android.ugc.aweme.search.realtime.SearchRealtimeResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes.dex */
public interface PollingApi {
    @GET
    Observable<SearchRealtimeResponse> getSyncDetail(@Url String str);

    @FormUrlEncoded
    @POST("/aweme/v1/search/sign")
    Observable<PollingApiResponse> poll(@Query("uid") String str, @FieldMap Map<String, Object> map);
}
