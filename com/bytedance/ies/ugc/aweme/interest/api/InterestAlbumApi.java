package com.bytedance.ies.ugc.aweme.interest.api;

import X.C411820Fyb;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public interface InterestAlbumApi {
    public static final C411820Fyb LIZ = C411820Fyb.LIZ;

    @POST("/interest/activity/album/add_media")
    Object addMedia(@Body AlbumAddMediaRequest albumAddMediaRequest, Continuation<? super AddMediaListResponse> continuation);

    @POST("/interest/activity/album/delete_media")
    Object deleteMedia(@Body AlbumDeleteMediaRequest albumDeleteMediaRequest, Continuation<? super BaseResponse> continuation);

    @GET("/interest/activity/album/inner_video")
    ListenableFuture<ActivityInnerVideoResponse> getActivityAwemeList(@QueryMap Map<String, String> map);

    @GET("/interest/activity/album/list")
    ListenableFuture<GetAlbumListResponse> getAlbumList(@QueryMap Map<String, String> map);

    @GET("/interest/activity/album/media_list")
    Object getAlbumMediaList(@QueryMap Map<String, String> map, Continuation<? super GetAlbumMediaListResponse> continuation);

    @GET("/interest/activity/album/upload_auth")
    Object getUploadAuth(@QueryMap Map<String, String> map, Continuation<? super AlbumUploadAuthResponse> continuation);
}
