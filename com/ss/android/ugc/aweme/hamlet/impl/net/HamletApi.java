package com.ss.android.ugc.aweme.hamlet.impl.net;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.hamlet.impl.model.RoomResponse;
import com.ss.android.ugc.aweme.hamlet.impl.model.RtcRoomInfoResponse;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public interface HamletApi {
    @POST("/room/user/create")
    Call<RoomResponse> createRoom(@Body Map<String, Object> map, @HeaderList List<Header> list);

    @POST("/room/user/enter")
    Call<RoomResponse> enterRoom(@Body Map<String, Object> map, @HeaderList List<Header> list);

    @GET("/room/settings/apk/meta")
    Call<WorldMetaResponse> getApkMeta(@QueryMap Map<String, Object> map, @HeaderList List<Header> list);

    @POST("/room/user/rtc/private_chat")
    Call<RtcRoomInfoResponse> getRtcRoomInfo(@Body Map<String, Object> map, @HeaderList List<Header> list);
}
