package com.bytedance.android.shopping.anchorv3.compat;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface AdNationalShoppingTaskApi {
    @POST("/ad/mission/openapi/report_event")
    Observable<Object> finishProductScan(@Query("event_type") int i, @Body TypedOutput typedOutput);
}
