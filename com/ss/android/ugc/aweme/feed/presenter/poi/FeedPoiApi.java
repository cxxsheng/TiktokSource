package com.ss.android.ugc.aweme.feed.presenter.poi;

import X.AnonymousClass0849;
import X.C411110FxS;
import com.bytedance.retrofit2.http.Field;
import io.reactivex.Single;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FeedPoiApi {
    public static final C411110FxS LIZ = C411110FxS.LIZ;

    @GET("/aweme/v1/poi/keyuser/post_guide/show/")
    Single<AnonymousClass0849> checkKeyUserCardShow(@Query("card_type") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/poi/keyuser/post_guide/report/")
    Single<AnonymousClass0849> reportKeyUserCardShow(@Field("card_type") String str);
}
