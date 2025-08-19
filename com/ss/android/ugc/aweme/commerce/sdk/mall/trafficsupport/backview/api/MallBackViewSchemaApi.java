package com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.api;

import X.C01PE;
import X.C806820Ve9;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes7.dex */
public interface MallBackViewSchemaApi {
    public static final C806820Ve9 LIZ = C806820Ve9.LIZ;

    @POST("/aweme/v2/commerce/mall/schema")
    Observable<CommonGetSchemaResponse> getSchema(@Body C01PE c01pe);
}
