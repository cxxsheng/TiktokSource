package com.ss.android.ugc.aweme.comment.entertainment;

import X.C412190FzC;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface EntertainmentCommentApi {
    public static final C412190FzC LIZ = C412190FzC.LIZ;

    @GET("/aweme/v1/medium/loadmore/comments/")
    Observable<JsonObject> getCommentList(@Query("cid") String str, @Query("sort_by") String str2, @Query("list_type") int i, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) int i3, @Query("tag") int i4, @Query("need_tag_count") int i5, @Query("is_folded") int i6, @Query("need_medium") int i7);

    @GET("/aweme/v1/medium/loadmore/comments/")
    Observable<String> getCommentListString(@Query("cid") String str, @Query("sort_by") String str2, @Query("list_type") int i, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) int i3, @Query("tag") int i4, @Query("need_tag_count") int i5, @Query("is_folded") int i6, @Query("need_medium") int i7);
}
