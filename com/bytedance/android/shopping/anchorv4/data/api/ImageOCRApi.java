package com.bytedance.android.shopping.anchorv4.data.api;

import X.C0D3M;
import com.bytedance.android.shopping.anchorv4.dto.ImageOCRResponseDTO;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface ImageOCRApi {
    public static final C0D3M LIZ = C0D3M.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/ocr/")
    Observable<ImageOCRResponseDTO> requestImageOCR(@Field("uris") String str);
}
