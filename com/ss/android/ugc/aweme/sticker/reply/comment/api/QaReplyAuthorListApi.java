package com.ss.android.ugc.aweme.sticker.reply.comment.api;

import X.C2308951FJi;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes47.dex */
public interface QaReplyAuthorListApi {
    public static final C2308951FJi LIZ = C2308951FJi.LIZ;

    @GET("/aweme/v1/question/reply/author/list/")
    Observable<QaReplyAuthorListResp> getQuestionReplyAuthorList(@Query("question_id") String str, @Query("source") int i);
}
