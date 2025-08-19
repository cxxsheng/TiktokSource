package com.ss.android.ugc.aweme.face2face.net;

import X.C00DI;
import X.C1382110lxe;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;

/* loaded from: classes24.dex */
public final class Face2FaceApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ);

    public interface RealApi {
        @GET("/aweme/v3/f2f/exit/")
        ListenableFuture<BaseResponse> exitLocation(@Query("longitude") double d, @Query("latitude") double d2, @Query("shake_24h_status") int i, @Query("enable_share") int i2);

        @FormUrlEncoded
        @POST("/aweme/v3/f2f/exit/")
        ListenableFuture<BaseResponse> exitLocationByPost(@Field("longitude") double d, @Field("latitude") double d2, @Field("shake_24h_status") int i, @Field("enable_share") int i2);

        @GET("/aweme/v3/f2f/hbget/")
        Observable<Face2FaceResponse> fetchNearbyObject(@Query("longitude") double d, @Query("latitude") double d2, @Query("need_group") int i, @Query("new_struct") int i2, @Query("need_24h_user") int i3, @Query("is_first") boolean z, @Query("need_backup") boolean z2, @Query("enable_share") int i4);

        @FormUrlEncoded
        @POST("/aweme/v3/f2f/hbget/")
        Observable<Face2FaceResponse> fetchNearbyObjectByPost(@Field("longitude") double d, @Field("latitude") double d2, @Field("need_group") int i, @Field("new_struct") int i2, @Field("need_24h_user") int i3, @Field("is_first") boolean z, @Field("need_backup") boolean z2, @Field("enable_share") int i4);

        @GET("/aweme/v3/f2f/activity/")
        ListenableFuture<Face2FaceAdvertisementActivityInfo> getAdvertisementActivityInfo();

        @GET("/aweme/v3/f2f/invite/start/")
        ListenableFuture<Face2FaceFollowResponse> inviteAndFollow(@Query("invitee_user_id") String str);

        @GET("/aweme/v1/user/set/settings/")
        Observable<BaseResponse> setSetting(@Query("field") String str, @Query("value") int i);

        @GET("/aweme/v3/f2f/invite/close/")
        ListenableFuture<BaseResponse> unAcceptFollowUser(@Query("inviter_user_id") String str);
    }

    public static Observable<Face2FaceResponse> LIZIZ(C1382110lxe c1382110lxe) {
        boolean z = c1382110lxe.LIZJ;
        boolean z2 = c1382110lxe.LIZLLL;
        boolean z3 = c1382110lxe.LJI;
        if (C00DI.LIZ) {
            return ((RealApi) LIZ.create(RealApi.class)).fetchNearbyObjectByPost(c1382110lxe.LIZ, c1382110lxe.LIZIZ, z ? 1 : 0, 1, z2 ? 1 : 0, c1382110lxe.LJ, c1382110lxe.LJFF, z3 ? 1 : 0);
        }
        return ((RealApi) LIZ.create(RealApi.class)).fetchNearbyObject(c1382110lxe.LIZ, c1382110lxe.LIZIZ, z ? 1 : 0, 1, z2 ? 1 : 0, c1382110lxe.LJ, c1382110lxe.LJFF, z3 ? 1 : 0);
    }

    public static ListenableFuture<BaseResponse> LIZ(double d, double d2, int i) {
        boolean z = C00DI.LIZ;
        if (C00DI.LIZ) {
            return ((RealApi) LIZ.create(RealApi.class)).exitLocationByPost(d, d2, i, 1);
        }
        return ((RealApi) LIZ.create(RealApi.class)).exitLocation(d, d2, i, 1);
    }
}
