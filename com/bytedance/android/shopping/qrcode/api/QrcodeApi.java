package com.bytedance.android.shopping.qrcode.api;

import X.C336960D2t;
import com.bytedance.android.shopping.qrcode.dto.CodeCheckResponseDTO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface QrcodeApi {
    public static final C336960D2t LIZ = C336960D2t.LIZ;

    @GET("/v1/item/scan/barcode")
    Observable<CodeCheckResponseDTO> checkPromotionSource(@Query("scan_code") String str);
}
