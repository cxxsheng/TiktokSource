package com.ss.android.ugc.aweme.feed.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.model.NoticeResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class FeedSelfseeNoticeApi {
    public static final FeedSelfseeNotice LIZ = (FeedSelfseeNotice) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FeedSelfseeNotice.class);

    public interface FeedSelfseeNotice {
        @FormUrlEncoded
        @POST("/aweme/v3/share/review/notice/")
        ListenableFuture<NoticeResponse> getNotice(@Field("aweme_id") String str);
    }
}
