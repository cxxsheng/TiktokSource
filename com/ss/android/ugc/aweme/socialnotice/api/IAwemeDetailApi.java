package com.ss.android.ugc.aweme.socialnotice.api;

import X.C378100ElJ;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import kotlin.coroutines.Continuation;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface IAwemeDetailApi {
    public static final C378100ElJ LIZ = C378100ElJ.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/notice/aweme/detail/")
    Object queryAwemeDetail(@Field("aweme_id") String str, @Field("notice_id") String str2, @Field("notice_biz_id") Long l, @Field("origin_type") String str3, @Field("request_source") Integer num, @Field("is_story") Integer num2, @Field("location_permission") Integer num3, @Field("aweme_type") String str4, @Field("recommend_collect_feedback") Integer num4, @Field("from_push") Integer num5, @Field("item_level") Integer num6, @Field("sub_scene") String str5, @Field("group_id") String str6, @Field("meta_params") String str7, Continuation<? super NoticeAwemeDetailResponse> continuation);
}
