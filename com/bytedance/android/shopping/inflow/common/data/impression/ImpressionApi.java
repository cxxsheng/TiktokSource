package com.bytedance.android.shopping.inflow.common.data.impression;

import X.C0D8M;
import X.C342240DNb;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes53.dex */
public interface ImpressionApi {
    public static final C342240DNb LIZ = C342240DNb.LIZ;

    @POST("/aweme/v2/commerce/common/impression")
    Single<CommerceBaseResponse> impressionReport(@Body C0D8M c0d8m);
}
