package com.ss.android.ugc.aweme.poi.ocr.api;

import X.C1781000wL1;
import com.bytedance.retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes30.dex */
public interface LifeServiceOCRApi {
    public static final C1781000wL1 LIZ = C1781000wL1.LIZ;

    @FormUrlEncoded
    @POST("/data/v1/life/trip/card_ocr")
    Call<OCRResponse> fetchOCRResult(@Field("card_type") int i, @Field("image") String str);
}
