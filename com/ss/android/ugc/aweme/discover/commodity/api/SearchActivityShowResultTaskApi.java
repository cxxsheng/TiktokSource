package com.ss.android.ugc.aweme.discover.commodity.api;

import X.C877210YMq;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.discover.tab.SearchSchemaVerifyResponse;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes20.dex */
public final class SearchActivityShowResultTaskApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @FormUrlEncoded
        @POST("/ecom/activity/biz_mesh_api/update_tasks_by_task_type/")
        Observable<SearchCommodityAggregateResponse> searchActivityShowResultTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("https://ecom.snssdk.com/aweme/v2/ecom/search/schema/check_schema")
        Observable<SearchSchemaVerifyResponse> sendSchemaVerifyObservable(@Field("scene_id") int i, @Field("schema") String str);
    }

    static {
        ISearchBusinessService.LIZ.getClass();
        LIZ = (RealApi) C877210YMq.LIZ().LJIIZILJ(RealApi.class);
    }
}
