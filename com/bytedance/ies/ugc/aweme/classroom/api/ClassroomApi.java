package com.bytedance.ies.ugc.aweme.classroom.api;

import X.C01M4;
import X.C01PV;
import X.C0UTI;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.CreateNoteResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.GetStudentUidByAwemeResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.JoinVipImGroupResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.RecommendListResponse;
import com.bytedance.retrofit2.Call;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlinx.coroutines.BuildersKt;
import retrofit2.http.Body;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes14.dex */
public final class ClassroomApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(55));

    public interface RealApi {
        @GET("/ep/aweme/entrance/check_fast_entrance_window_condition")
        Object checkFastEntranceWindowCondition(@Query("check_condition_scene") int i, Continuation<? super ClassroomApiResponse<C01M4>> continuation);

        @POST("/ep/aweme/note/create")
        Object createNote(@Body CreateNoteRequestParams createNoteRequestParams, Continuation<? super ClassroomApiResponse<CreateNoteResponse>> continuation);

        @GET("/ep/aweme/student/get_student_uid_by_aweme")
        Object fetchEpStudentUid(Continuation<? super ClassroomApiResponse<GetStudentUidByAwemeResponse>> continuation);

        @GET("/ep/aweme/course/get_lesson_list")
        Object fetchLessonList(@QueryMap LessonListRequestParams lessonListRequestParams, Continuation<? super ClassroomApiResponse<LessonListResponse>> continuation);

        @GET("/ep/aweme/recommend/rank_teacher_goods")
        Call<ClassroomApiResponse<RecommendListResponse>> fetchRecommendList(@QueryMap RecommendListRequestParams recommendListRequestParams);

        @GET("/ep/aweme/course/get_course")
        Object getCourseInfo(@Query("course_id") long j, @Query("source_page") String str, Continuation<? super ClassroomApiResponse<CourseResponse>> continuation);

        @GET("/ep/aweme/feedback/get_link_unread_msg")
        Object getLinkChatUnreadMsgRequest(Continuation<? super ClassroomApiResponse<C0UTI>> continuation);

        @GET("/ep/aweme/feedback/get_link_chat_url")
        Object getLinkChatUrlRequest(@Query("channel_id") long j, @Query("item_type") Integer num, @Query("item_id") Long l, Continuation<? super ClassroomApiResponse<C01PV>> continuation);

        @POST("/ep/aweme/im/join_subscribe_group")
        Object joinVipImGroup(@Body JoinVipParams joinVipParams, Continuation<? super ClassroomApiResponse<JoinVipImGroupResponse>> continuation);

        @FormUrlEncoded
        @POST("/ep/aweme/history/report_play_records")
        Object reportHistory(@FieldMap HistoryRequestParams historyRequestParams, Continuation<? super BaseResponse> continuation);
    }

    public static RealApi LIZIZ() {
        return (RealApi) LIZ.getValue();
    }

    public static Object LIZ(RecommendListRequestParams recommendListRequestParams, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ClassroomApi$fetchRecommendList$2(recommendListRequestParams, null), continuationImpl);
    }
}
