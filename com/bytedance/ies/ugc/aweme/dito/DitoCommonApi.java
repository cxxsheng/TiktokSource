package com.bytedance.ies.ugc.aweme.dito;

import com.bytedance.ies.ugc.aweme.dito.data.DitoResponse;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.QueryMap;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface DitoCommonApi {
    @GET("{path}")
    Observable<SsResponse<DitoResponse>> getDitoData(@Path(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @QueryMap Map<String, Object> map);
}
