package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import X.C430410GnU;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface ICoSearchApi {
    public static final C430410GnU LIZ = C430410GnU.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/co/cocreator/search")
    Observable<CoSearchResponse> searchCoCreateUser(@Field("search_content") String str, @Field("penetrate_params") String str2);
}
