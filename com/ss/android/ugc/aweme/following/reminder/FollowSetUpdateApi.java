package com.ss.android.ugc.aweme.following.reminder;

import X.C1104720ekF;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bean.FollowBellPushResp;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes6.dex */
public interface FollowSetUpdateApi {
    public static final C1104720ekF LIZ = C1104720ekF.LIZ;

    @GET("/aweme/v1/bell/push/list/")
    Observable<FollowBellPushListResp> getBellPushList(@Query("cursor") long j, @Query("push_status") String str, @Query(Scene.SCENE_SERVICE) int i, @Query("count") int i2);

    @GET("/aweme/v1/bell/push/")
    Observable<FollowBellPushResp> getBellPushStatus(@Query("to_uid") String str);

    @GET("/aweme/v1/bell/push/set/")
    Observable<BaseResponse> setBellPushStatus(@Query("to_uid") String str, @Query("push_status") String str2);
}
