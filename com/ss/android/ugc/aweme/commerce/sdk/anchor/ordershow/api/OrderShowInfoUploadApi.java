package com.ss.android.ugc.aweme.commerce.sdk.anchor.ordershow.api;

import X.C1358730lLw;
import X.C1384400m1L;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes24.dex */
public interface OrderShowInfoUploadApi {
    public static final C1384400m1L LIZ = C1384400m1L.LIZ;

    @FormUrlEncoded
    @POST("/comment/level/userShowOrderInfoUpload")
    Observable<C1358730lLw> uploadOrderInfo(@Field("post_item_id") String str, @Field("order_id") String str2, @Field("enter_from") String str3);
}
