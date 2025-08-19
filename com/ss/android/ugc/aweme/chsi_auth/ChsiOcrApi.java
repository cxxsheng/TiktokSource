package com.ss.android.ugc.aweme.chsi_auth;

import X.C1018490cVA;
import com.bytedance.retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes17.dex */
public interface ChsiOcrApi {
    public static final C1018490cVA LIZ = C1018490cVA.LIZ;

    @FormUrlEncoded
    @POST("/data/v1/life/trip/card_ocr")
    Call<ChsiOcrResponse> fetchOCRResult(@Field("card_type") int i, @Field("image") String str);
}
