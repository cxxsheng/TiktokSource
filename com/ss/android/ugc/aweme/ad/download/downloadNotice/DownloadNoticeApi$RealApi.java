package com.ss.android.ugc.aweme.ad.download.downloadNotice;

import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes2.dex */
public interface DownloadNoticeApi$RealApi {
    @POST("/aweme/v1/app/download/auth/")
    ListenableFuture<BaseResponse> downloadAuth();

    @POST("/aweme/v1/app/download/notice/")
    ListenableFuture<BaseResponse> downloadNotice();
}
