package com.ixigua.videomanage.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import java.util.HashMap;

/* loaded from: classes48.dex */
public interface IVideoManageApi {
    @GET("/xigua/video/app/manage/video/set_video_exclusive/")
    Call<String> cancelExclusive(@QueryMap HashMap<String, Object> map);

    @GET("/xigua/video/app/manage/video/cell/")
    Call<String> getSingleUserVideo(@QueryMap HashMap<String, Object> map);

    @GET("/xigua/video/app/manage/video/list/")
    Call<String> getUserVideo(@QueryMap HashMap<String, Object> map);

    @GET("/xigua/video/app/user/get_top/v1/")
    Call<String> querySetTopNum();

    @GET("/xigua/video/app/user/set_top/v1/")
    Call<String> setTop(@Query("group_id") long j);

    @GET("/xigua/video/app/user/unset_top/v1/")
    Call<String> unsetTop(@Query("group_id") long j);
}
