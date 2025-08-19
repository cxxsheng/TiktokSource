package com.ss.android.ugc.aweme.im.ecom.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface EcomListApi {
    @POST("/aweme/v1/notice/mark_read/")
    Observable<BaseResponse> markRead(@Query("group_list") String str);
}
