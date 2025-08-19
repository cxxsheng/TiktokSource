package com.ss.android.ugc.aweme.discover.api;

import X.C1168140gOX;
import X.C895580Yy1;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.retrofit2.http.Body;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public final class SearchSugApi {
    public static final API LIZ;

    public interface API {
        @POST("/aweme/v1/search/sug/")
        ListenableFuture<SearchSugResponse> getSearchSugList(@Query("keyword") String str, @Query("source") String str2, @Query("from_group_id") String str3, @Query("no_trace_search_switch") String str4, @Query("enter_from") String str5, @Query("enter_from_second") String str6, @Query("sug_enter_type") int i, @Query("sug_gap_time") long j, @Query("sug_active_search_query") String str7, @Query("sug_server_extra") String str8, @Query("presearch") String str9, @Query("pitaya_upload_info") String str10, @Query("penetrate_params") String str11, @Body RequestBody requestBody);

        @POST("/aweme/v1/search/sug/")
        Task<SearchSugResponse> getSearchSugListTask(@Query("keyword") String str, @Query("source") String str2, @Query("from_group_id") String str3, @Query("enter_from") String str4, @Query("enter_from_second") String str5, @Query("sug_enter_type") int i, @Query("sug_gap_time") long j, @Query("sug_active_search_query") String str6, @Query("sug_server_extra") String str7, @Query("presearch") String str8, @Query("pitaya_upload_info") String str9, @Body RequestBody requestBody);
    }

    static {
        String host = Api.LIZIZ;
        String str = SearchApi.LIZ;
        Intrinsics.checkNotNullParameter(host, "host");
        LIZ = (API) SearchComponentApi.LIZ(host, null, true).create(API.class);
    }

    public static ListenableFuture<SearchSugResponse> LIZ(SearchSugRequest searchSugRequest, SearchEnterParam searchEnterParam) {
        int iIntValue;
        String strLIZ;
        String str = searchSugRequest.keyword;
        String str2 = searchSugRequest.source;
        String str3 = searchSugRequest.gid;
        String str4 = searchSugRequest.enterFrom;
        String str5 = searchSugRequest.enterFromSecond;
        Integer num = searchSugRequest.sugEnterType;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        long j = searchSugRequest.sugGapTime;
        String str6 = searchSugRequest.sessionInfoJson;
        String str7 = "";
        if (TextUtils.isEmpty(str6)) {
            str6 = "";
        }
        String str8 = searchSugRequest.generalSearchRequestParamsJson;
        if (TextUtils.isEmpty(str8)) {
            str8 = "";
        }
        String str9 = searchSugRequest.pitayaUploadInfo;
        if (!TextUtils.isEmpty(str9)) {
            str7 = str9;
        }
        String str10 = searchSugRequest.sugActiveSearchQuery;
        if (C895580Yy1.LIZ.LIZJ() != -1 && C1168140gOX.LJIIJJI(searchEnterParam)) {
            strLIZ = null;
        } else {
            strLIZ = PrivacySearchManager.LIZ();
        }
        return LIZ.getSearchSugList(str, str2, str3, strLIZ, str4, str5, iIntValue, j, str10, searchSugRequest.sugServerExtra, str8, str7, searchSugRequest.penetrateParams, RequestBody.create(MediaType.parse("application/json;charset=utf-8"), str6));
    }
}
