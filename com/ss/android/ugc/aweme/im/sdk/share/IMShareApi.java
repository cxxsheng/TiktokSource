package com.ss.android.ugc.aweme.im.sdk.share;

import X.C01NF;
import X.C2002507m8;
import X.C319030CVu;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface IMShareApi {
    @POST("im_communication/share_report/")
    ListenableFuture<BaseResponse> reportRecentShare(@Body C2002507m8 c2002507m8);

    @POST("im/biz_event/")
    Observable<C01NF> reportSocialNetworkShow(@Body C319030CVu c319030CVu);
}
