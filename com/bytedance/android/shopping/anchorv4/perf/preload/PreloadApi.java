package com.bytedance.android.shopping.anchorv4.perf.preload;

import X.C335080Cy7;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes53.dex */
public interface PreloadApi {
    public static final C335080Cy7 LIZ = C335080Cy7.LIZ;

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/ecom/product/detail/preload")
    Observable<PreloadDataDTO> fetchPreloadData(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/ecom/product/detail/preload/list")
    Observable<PreloadMultiDataDTO> fetchPreloadMultiData(@FieldMap Map<String, String> map);
}
