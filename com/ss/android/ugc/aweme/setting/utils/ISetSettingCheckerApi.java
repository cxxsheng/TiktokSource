package com.ss.android.ugc.aweme.setting.utils;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.setting.checker.CheckerResponse;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes24.dex */
public interface ISetSettingCheckerApi {
    @GET("/aweme/v1/familiar/report/")
    Single<CheckerResponse> check(@QueryMap Map<String, String> map);
}
