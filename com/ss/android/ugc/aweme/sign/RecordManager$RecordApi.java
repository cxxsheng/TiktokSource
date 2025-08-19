package com.ss.android.ugc.aweme.sign;

import com.google.common.util.concurrent.ListenableFuture;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface RecordManager$RecordApi {
    @GET("/aweme/v1/sign/gain/url/")
    ListenableFuture<RecordResponseInfo> getRecordInfo(@Query("video_id") String str);
}
