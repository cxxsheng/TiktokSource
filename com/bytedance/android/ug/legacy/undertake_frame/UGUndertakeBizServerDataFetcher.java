package com.bytedance.android.ug.legacy.undertake_frame;

import X.C1104770ekK;
import X.C1108620eqX;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.task.core.model.UGUndertakeBizInitDataListResponse;
import com.ss.android.ugc.aweme.task.core.model.UGUndertakeBizServerResponse;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public final class UGUndertakeBizServerDataFetcher {
    public static final Map<String, C1104770ekK> LIZ = new ConcurrentHashMap();
    public static final API LIZIZ = (API) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(API.class);

    public interface API {
        @FormUrlEncoded
        @POST("/aweme/v2/undertaking/material/")
        Call<UGUndertakeBizServerResponse> requestUndertakeBiz(@Header("x-tt-request-tag") String str, @Field("ug_undertake_request_data") String str2);

        @GET("/aweme/v2/undertaking/settings/")
        Call<UGUndertakeBizInitDataListResponse> requestUndertakeBizList(@Header("x-tt-request-tag") String str, @Query("brand_sys_version") int i, @Query("batch_id") String str2, @Query("total_not_incentive_share") Integer num, @Query("ignore_incentive_share_days") Integer num2, @Query("widget_info") String str3);
    }

    public static Map LIZ() {
        List<C1104770ekK> listLJJLIIIJLJLI;
        if (((ConcurrentHashMap) LIZ).isEmpty()) {
            C1108620eqX c1108620eqX = C1108620eqX.LIZ;
            UGUndertakeBizInitDataListResponse uGUndertakeBizInitDataListResponseLIZ = C1108620eqX.LIZ();
            if (uGUndertakeBizInitDataListResponseLIZ != null && (listLJJLIIIJLJLI = uGUndertakeBizInitDataListResponseLIZ.LJJLIIIJLJLI()) != null) {
                for (C1104770ekK c1104770ekK : listLJJLIIIJLJLI) {
                    String strLIZ = c1104770ekK.LIZ();
                    if (strLIZ != null && strLIZ.length() != 0) {
                        ((ConcurrentHashMap) LIZ).put(String.valueOf(c1104770ekK.LIZ()), c1104770ekK);
                    }
                }
            }
        }
        return LIZ;
    }
}
