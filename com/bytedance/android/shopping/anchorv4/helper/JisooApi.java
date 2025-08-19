package com.bytedance.android.shopping.anchorv4.helper;

import X.C336540D1d;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface JisooApi {
    public static final C336540D1d LIZ = C336540D1d.LIZ;

    @FormUrlEncoded
    @POST("/faas/services/invoke/olympus_ecomm/bff_output_find")
    Observable<JisooResponse> requestPack(@Field("uid") String str);
}
