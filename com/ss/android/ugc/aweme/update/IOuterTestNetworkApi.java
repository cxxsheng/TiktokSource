package com.ss.android.ugc.aweme.update;

import com.bytedance.retrofit2.http.MaxLength;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes17.dex */
public interface IOuterTestNetworkApi {
    @GET
    Observable<String> getResponse(@HeaderMap Map<String, String> map, @Url String str, @MaxLength int i);

    @FormUrlEncoded
    @POST
    Observable<String> postResponse(@HeaderMap Map<String, String> map, @Url String str, @FieldMap Map<String, String> map2, @MaxLength int i);
}
