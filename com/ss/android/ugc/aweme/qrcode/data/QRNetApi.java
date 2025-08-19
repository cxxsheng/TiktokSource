package com.ss.android.ugc.aweme.qrcode.data;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes6.dex */
public interface QRNetApi {
    @FormUrlEncoded
    @POST("/aweme/v1/aigc/code/mark/")
    Observable<BaseResponse> codeMark(@Field("type") int i, @Field("uri") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/aigc/code/delete/")
    Observable<BaseResponse> deleteAigcCode(@Field("uri") String str);

    @GET("/aweme/v1/aigc/code/list/")
    Object getAigcCodeList(@Query("meta_params") String str, Continuation<? super GetQRStyleListResponse> continuation);
}
