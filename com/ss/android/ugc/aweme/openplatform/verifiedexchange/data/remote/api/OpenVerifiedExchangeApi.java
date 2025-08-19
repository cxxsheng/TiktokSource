package com.ss.android.ugc.aweme.openplatform.verifiedexchange.data.remote.api;

import X.C0LID;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model.VerifiedExchangeModel;
import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface OpenVerifiedExchangeApi {
    public static final C0LID LIZ = C0LID.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/open/auth/info/real_name_login/")
    Single<VerifiedExchangeModel> fetchModel(@Field("source_from") String str, @Field("client_key") String str2);
}
