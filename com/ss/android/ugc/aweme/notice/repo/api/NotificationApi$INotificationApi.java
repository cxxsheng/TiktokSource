package com.ss.android.ugc.aweme.notice.repo.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;

/* loaded from: classes2.dex */
public interface NotificationApi$INotificationApi {
    @GET("/aweme/v1/feedback/cancel/")
    Call<String> cancelFeedback();

    @GET("/aweme/v1/notice/count/")
    Call<NoticeList> query(@Query("source") int i, @Query("address_book_access") Integer num);
}
