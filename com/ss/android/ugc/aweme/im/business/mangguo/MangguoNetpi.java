package com.ss.android.ugc.aweme.im.business.mangguo;

import X.C0K53;
import X.C504640Jjv;
import com.bytedance.retrofit2.http.Body;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerUploadResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.service.model.RecognizeSenseExerciseUploadResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface MangguoNetpi {
    @POST("/aweme/v1/im/service/recognize_sense/answer/upload")
    Observable<RecognizeSenseAnswerUploadResponse> commitAnswerResult(@Body C0K53 c0k53);

    @POST("/aweme/v1/im/service/recognize_sense/exercise/upload")
    Observable<RecognizeSenseExerciseUploadResponse> generateExercise(@Body C504640Jjv c504640Jjv);

    @GET("/aweme/v1/im/service/recognize_sense/answer/get")
    Observable<RecognizeSenseAnswerGetResponse> queryAnswerInfo(@Query("sec_exercise_user_id") String str, @Query("sec_exercise_id") String str2, @Query("sec_answer_user_id") String str3, @Query("sec_exercise_answer_id") String str4, @Query("answer_get_source_type") int i, @Query("conversation_short_id") Long l, @Query("conversation_id") String str5, @Query("conversation_type") int i2, @Query("server_msg_id") Long l2, @Query("need_user_info") boolean z);

    @GET("/aweme/v1/im/service/recognize_sense/exercise/get")
    Observable<RecognizeSenseExerciseGetResponse> queryTopicInfo(@Query("sec_exercise_id") String str, @Query("sec_exercise_user_id") String str2, @Query("exercise_get_source_type") int i, @Query("conversation_id") String str3, @Query("conversation_short_id") Long l, @Query("conversation_type") int i2, @Query("server_msg_id") Long l2);
}
