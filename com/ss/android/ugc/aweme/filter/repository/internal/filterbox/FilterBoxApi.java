package com.ss.android.ugc.aweme.filter.repository.internal.filterbox;

import X.C1345060kzt;
import X.C345900DaT;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes24.dex */
public interface FilterBoxApi {
    @GET("effect/api/filterbox/list")
    Single<C345900DaT> listFilterBox(@Query("access_key") String str, @Query("sdk_version") String str2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("region") String str4, @Query("panel") String str5);

    @POST("effect/api/filterbox/update")
    Single<BaseNetResponse> updateFilterBox(@Body C1345060kzt c1345060kzt);
}
