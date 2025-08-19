package com.ss.android.ugc.aweme.setting.utils;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.setting.checker.CheckerResponse;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes24.dex */
public final class API implements ISetSettingCheckerApi {
    public static final API LIZIZ = new API();
    public final /* synthetic */ ISetSettingCheckerApi LIZ = (ISetSettingCheckerApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ISetSettingCheckerApi.class);

    @Override // com.ss.android.ugc.aweme.setting.utils.ISetSettingCheckerApi
    @GET("/aweme/v1/familiar/report/")
    public Single<CheckerResponse> check(@QueryMap Map<String, String> map) {
        return this.LIZ.check(map);
    }
}
