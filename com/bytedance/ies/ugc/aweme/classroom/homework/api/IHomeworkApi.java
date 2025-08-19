package com.bytedance.ies.ugc.aweme.classroom.homework.api;

import X.C859500Xgv;
import X.C859520Xgx;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public interface IHomeworkApi {
    @POST("/ep/aweme/student_paper/submit_student_answer")
    Object submitStudentAnswer(@Body C859520Xgx c859520Xgx, Continuation<? super ClassroomApiResponse<C859500Xgv>> continuation);
}
