package com.ss.android.ugc.aweme.requestcombine.api;

import X.C1292500jd7;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes21.dex */
public interface SettingCombineApi {
    public static final C1292500jd7 LIZ = C1292500jd7.LIZ;

    @GET("tfe/api/request_combine/v1/")
    Observable<SsResponse<String>> request(@Header("x-tt-request-tag") String str, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("tfe/api/request_combine/v1/")
    Observable<SsResponse<String>> requestPost(@Header("x-tt-request-tag") String str, @Header("Tfe-Splited") int i, @QueryMap Map<String, String> map, @FieldMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("tfe/api/request_combine/v1/")
    @Streaming
    Observable<SsResponse<TypedInput>> requestPostStream(@Header("x-tt-request-tag") String str, @Header("Tfe-Splited") int i, @QueryMap Map<String, String> map, @FieldMap Map<String, String> map2);
}
