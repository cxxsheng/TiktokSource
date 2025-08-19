package com.ss.android.ugc.aweme.link;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.share.DefaultShortHostServiceImpl;
import io.reactivex.Maybe;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class ShortenUrlApi {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(DefaultShortHostServiceImpl.LIZ().shortenShareHost()).create(RetrofitApi.class);

    public interface RetrofitApi {
        @GET("/shorten/")
        Maybe<ShortenModel> fetchShortenUrl(@Query("target") String str, @Query("belong") String str2, @Query("persist") String str3);

        @FormUrlEncoded
        @POST("/shorten/")
        Maybe<ShortenModelByPost> fetchShortenUrlByPost(@Field("targets") String str, @Field("belong") String str2, @Field("persist") String str3);
    }

    public static Maybe<ShortenModel> LIZ(String str, String str2) {
        return LIZ.fetchShortenUrl(str, str2, ProfileManager.VERSION);
    }

    public static Maybe<ShortenModelByPost> LIZIZ(String str, String str2) {
        return LIZ.fetchShortenUrlByPost(str, str2, ProfileManager.VERSION);
    }
}
