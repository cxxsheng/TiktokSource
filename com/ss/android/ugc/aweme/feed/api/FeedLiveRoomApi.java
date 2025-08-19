package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.response.BaseResponse;
import com.ss.android.ugc.aweme.live.response.Extra;

/* loaded from: classes5.dex */
public final class FeedLiveRoomApi {
    public static final RoomApi LIZ;

    /* loaded from: classes16.dex */
    public interface RoomApi {
        @GET("webcast/d/topview_room/")
        Call<BaseResponse<Room, Extra>> queryRoomInfo(@Query("uid") long j, @Query("sec_uid") String str);

        @GET("/webcast/topview/room/")
        Call<BaseResponse<Room, Extra>> queryTopViewLiveRoomInfo(@Query("uid") long j, @Query("sec_uid") String str);
    }

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LiveOuterService.LLLLLLIL().LLL().getClass();
        sb.append(Live.getLiveDomain());
        LIZ = (RoomApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(RoomApi.class);
    }
}
