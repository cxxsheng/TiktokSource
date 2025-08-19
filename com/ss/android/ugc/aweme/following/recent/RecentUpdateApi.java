package com.ss.android.ugc.aweme.following.recent;

import X.AnonymousClass0212;
import X.C1301990jsQ;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface RecentUpdateApi {
    public static final C1301990jsQ LIZ = C1301990jsQ.LIZ;

    @GET("/aweme/v1/user/following/update/")
    Observable<AnonymousClass0212> fetch(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") long j, @Query("count") int i, @Query(Scene.SCENE_SERVICE) int i2, @Query("pull_type") int i3, @Query("need_total") boolean z, @Query("level") int i4, @Query("insert_unread_uids") String str3, @Query("special_follow") boolean z2);
}
