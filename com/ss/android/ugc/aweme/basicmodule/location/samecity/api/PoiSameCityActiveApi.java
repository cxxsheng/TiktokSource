package com.ss.android.ugc.aweme.basicmodule.location.samecity.api;

import X.C2401111IsM;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class PoiSameCityActiveApi {
    public static final PoiSameCityActiveRetrofitApi LIZ = (PoiSameCityActiveRetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiSameCityActiveRetrofitApi.class);

    public interface PoiSameCityActiveRetrofitApi {
        @GET("/aweme/v1/poi/samecity/active/")
        Task<PoiSameCityActiveResponse> getPoiSameCityActive(@Header("x-tt-request-tag") String str, @Query("location_permission") int i, @Query("has_groupon_tab") Boolean bool, @Query("roam_city_name") String str2, @Query("roam_city_code") String str3);
    }

    public static Task<PoiSameCityActiveResponse> LIZ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        String str;
        if (iBDNetworkTagContextProvider != null) {
            str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second;
        } else {
            str = "";
        }
        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
        boolean zZ7 = C2401111IsM.LIZIZ.z7();
        return LIZ.getPoiSameCityActive(str, zIsLocationEnabled ? 1 : 0, Boolean.valueOf(zZ7), null, null);
    }
}
