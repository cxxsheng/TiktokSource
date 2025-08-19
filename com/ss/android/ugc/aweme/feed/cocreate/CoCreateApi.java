package com.ss.android.ugc.aweme.feed.cocreate;

import X.C379090Emu;
import com.bytedance.retrofit2.Call;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.GetCoCreatorListResponse;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.SceneUserModel;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.VerifyModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import okhttp3.RequestBody;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public interface CoCreateApi {
    public static final C379090Emu LIZ = C379090Emu.LIZ;

    @GET("/aweme/v1/co/cocreator/list/")
    Call<GetCoCreatorListResponse> getCoCreatorList(@Query("item_id") String str, @Query("index") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/co/status/")
    Single<BaseResponse> handleInvitation(@Field("item_id") String str, @Field("status") int i);

    @GET("/aweme/v1/user/profile/scene/")
    Observable<SceneUserModel> queryUserWithScene(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("source") String str3, @Query("wish_flag") String str4, @Query(Scene.SCENE_SERVICE) int i);

    @POST("/account/v1/api/verification/detail/")
    @Multipart
    Observable<VerifyModel> queryVerifyList(@Part("aid") RequestBody requestBody, @Part("sec_user_ids") RequestBody requestBody2);
}
