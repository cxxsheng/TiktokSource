package com.ss.android.ugc.aweme.task.widgettask;

import X.C01S4;
import com.ss.android.ugc.aweme.task.core.model.ProvideTaskData;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface IncentiveWidgetRequest {
    @GET("/aweme/ug/incentive/luckyapi/v1/awemeug/mall_widget_guide/re_get_data/")
    Observable<C01S4<ProvideTaskData>> getWidgetGuideDataInCoin(@Query("widget_info") String str);

    @GET("/aweme/ug/incentive/luckyapi/v1/awemeug/mole_mall_widget_guide/re_get_data/")
    Observable<C01S4<ProvideTaskData>> getWidgetGuideDataOutCoin(@Query("widget_info") String str);

    @POST("/aweme/ug/incentive/luckyapi/v1/awemeug/mall_widget_guide/report_increase/")
    Observable<C01S4<Object>> reportIncreaseInCoin();

    @POST("/aweme/ug/incentive/luckyapi/v1/awemeug/mole_mall_widget_guide/report_increase/")
    Observable<C01S4<Object>> reportIncreaseOutCoin();
}
