package com.ss.android.ugc.aweme.minigame.merge.live;

import X.C1809860x5Z;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes30.dex */
public interface LiveLotteryApi {
    public static final C1809860x5Z LIZ = C1809860x5Z.LIZ;

    @GET("/webcast/lottery/melon/check_user_right/")
    Observable<NetResult<MiniGameLotteryCheckUserRight>> checkUserRight(@Query("room_id") long j, @Query("lottery_id") long j2);
}
