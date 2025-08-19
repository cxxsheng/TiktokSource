package com.ss.android.ugc.aweme.following.qa;

import X.C1488305lO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes28.dex */
public interface QuestionAnswerDetailApi {
    public static final C1488305lO LIZ = C1488305lO.LIZ;

    @GET("/aweme/v1/collect/question/")
    Observable<BaseResponse> collect(@Query("question_id") String str, @Query("question_type") int i, @Query(Scene.SCENE_SERVICE) int i2);

    @GET("/aweme/v1/question/reply/item/list/")
    Observable<QuestionAnswerDetailResponse> getQuestionAnswerDetail(@Query("question_id") String str, @Query("source") int i, @Query("offset") long j, @Query("count") int i2, @Query(MiPushMessage.KEY_EXTRA) String str2);
}
