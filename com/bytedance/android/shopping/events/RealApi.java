package com.bytedance.android.shopping.events;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RealApi {
    @FormUrlEncoded
    @POST("/aweme/v2/shop/user/behavior/")
    Observable<Object> post(@Field("data") String str);
}
