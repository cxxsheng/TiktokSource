package com.ss.android.ugc.aweme.notification.api;

import X.C158V;
import com.ss.android.ugc.aweme.notification.api.model.GeneralNoticeCaptionResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes37.dex */
public interface GeneralNoticeApi {
    public static final C158V LIZ = C158V.LIZ;

    @GET("/aweme/v1/notice/caption/")
    Observable<GeneralNoticeCaptionResponse> fetchCaption(@Query("group") int i);
}
