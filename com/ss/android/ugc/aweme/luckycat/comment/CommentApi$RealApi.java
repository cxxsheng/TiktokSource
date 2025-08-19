package com.ss.android.ugc.aweme.luckycat.comment;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface CommentApi$RealApi {
    @GET("/aweme/ug/lite/excitation_ad/comment/detail")
    Observable<Object> getCommentDetail(@Query("aggr_income_id") String str, @Query(Scene.SCENE_SERVICE) String str2);
}
