package com.bytedance.android.shopping.deepfeed.data.api;

import X.C20622615g5;
import X.C345150DYg;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes38.dex */
public interface DeepFeedImpressionApi {
    public static final C20622615g5 LIZ = C20622615g5.LIZ;

    @POST("/aweme/v2/commerce/common/impression")
    Single<CommerceBaseResponse> impressionReport(@Body C345150DYg c345150DYg);
}
