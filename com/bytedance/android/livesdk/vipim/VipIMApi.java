package com.bytedance.android.livesdk.vipim;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface VipIMApi {
    @GET("/webcast/ark/api/user/nabob/customer_service_entrance/")
    Observable<C12M5<VipIMResult>> checkSupportVipIM(@Query("room_id") Long l);
}
