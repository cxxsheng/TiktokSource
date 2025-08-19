package com.ss.android.ugc.aweme.following.qa.ask;

import X.C0X59;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes14.dex */
public interface QuestionAskApi {
    public static final C0X59 LIZ = C0X59.LIZ;

    @GET("/aweme/v1/publish/question/text/")
    Observable<QATextPublishResponse> publishTextQuestion(@Query("question_text") String str, @Query("asked_user_id") Long l, @Query("question_source") Integer num);
}
