package com.ss.android.ugc.aweme.live.feedpage;

import X.C0G06;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface SkylightUnreadApi {
    public static final C0G06 LIZ = C0G06.LIZ;

    @GET("/aweme/v1/user/following/update/count/")
    Observable<SkylightUnreadResp> fetchUnreadList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query(Scene.SCENE_SERVICE) int i, @Query("need_special") boolean z, @Query("need_high_value_follow") boolean z2);
}
