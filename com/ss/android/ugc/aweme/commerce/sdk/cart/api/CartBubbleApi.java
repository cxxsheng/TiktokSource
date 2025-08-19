package com.ss.android.ugc.aweme.commerce.sdk.cart.api;

import X.AnonymousClass1672;
import X.C412310FzO;
import X.C412320FzP;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface CartBubbleApi {
    @POST("/cart/homepage/bubble/trigger")
    Observable<AnonymousClass1672> getBubbleInfo(@Body C412320FzP c412320FzP);

    @POST("/cart/homepage/bubble/exp")
    Observable<AnonymousClass1672> postBubbleShowed(@Body C412310FzO c412310FzO);
}
