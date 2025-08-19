package com.ss.android.ugc.aweme.favorites.api;

import X.C19458110xk;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public final class MediumApi {
    public static final MediumDataApi LIZ = (MediumDataApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(MediumDataApi.class);

    public interface MediumDataApi {
        @GET("/aweme/v1/anchor/medium/collect/")
        ListenableFuture<C19458110xk> changeMediumState(@Query("medium_id") String str, @Query("action") int i);

        @GET("/aweme/v1/lvideo/collection/list/")
        Object getMediumFeedList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") long j, @Query("count") int i, Continuation<? super C19458110xk> continuation);

        @GET("/aweme/v1/anchor/medium/collection/")
        ListenableFuture<C19458110xk> getMediumList(@Query("cursor") int i, @Query("count") int i2);

        @GET("/aweme/v1/lvideo/collection/list/")
        ListenableFuture<C19458110xk> getMediumList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") long j, @Query("count") int i);
    }
}
