package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import X.C592670N6g;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes7.dex */
public interface FollowImpressionAPI {
    public static final C592670N6g LIZ = C592670N6g.LIZ;

    @POST("/aweme/v2/commerce/common/impression")
    Observable<ImpressionResponse> impression(@Body ImpressionRequestData impressionRequestData);
}
