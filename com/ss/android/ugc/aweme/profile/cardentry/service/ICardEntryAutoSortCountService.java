package com.ss.android.ugc.aweme.profile.cardentry.service;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface ICardEntryAutoSortCountService {
    @FormUrlEncoded
    @POST("/aweme/v1/user/cards/record/")
    Observable<Object> postCardShowOrClick(@Field("user_id") String str, @Field("click_type_id") String str2, @Field("show_type_id") String str3);
}
