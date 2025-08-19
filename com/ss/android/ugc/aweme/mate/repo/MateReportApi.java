package com.ss.android.ugc.aweme.mate.repo;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes33.dex */
public final class MateReportApi implements IMateReportApi {
    public static final MateReportApi LIZIZ = new MateReportApi();
    public final /* synthetic */ IMateReportApi LIZ = (IMateReportApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IMateReportApi.class);

    @Override // com.ss.android.ugc.aweme.mate.repo.IMateReportApi
    @GET("/aweme/v1/mate/report/rate/")
    public Observable<MateReportResponse> report(@QueryMap Map<String, String> map) {
        return this.LIZ.report(map);
    }

    @Override // com.ss.android.ugc.aweme.mate.repo.IMateReportApi
    @GET("/aweme/v1/mate/report/rate/")
    public Object reportSuspend(@QueryMap Map<String, String> map, Continuation<? super MateReportResponse> continuation) {
        return this.LIZ.reportSuspend(map, continuation);
    }
}
