package com.bytedance.locallife.aweme.groupon.basicmodule.location;

import X.C0W7R;
import X.C1000400c1z;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.keva.Keva;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public class LocationInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_location_interceptor_get_location_from_cache", "");
        try {
            return LIZ(chain);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public static SsResponse LIZ(Interceptor.Chain chain) {
        String provinceCode;
        String cityCode;
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(C1000400c1z.LJ);
        if (httpUrl != null && locationFromCache != null) {
            String districtCode = "";
            if (locationFromCache.getProvinceCode() == null) {
                provinceCode = "";
            } else {
                provinceCode = locationFromCache.getProvinceCode();
            }
            if (locationFromCache.getCityCode() == null) {
                cityCode = "";
            } else {
                cityCode = locationFromCache.getCityCode();
            }
            if (locationFromCache.getDistrictCode() != null) {
                districtCode = locationFromCache.getDistrictCode();
            }
            if (C0W7R.LIZIZ == null) {
                synchronized (C0W7R.class) {
                    if (C0W7R.LIZIZ == null) {
                        C0W7R.LIZIZ = new C0W7R();
                    }
                }
            }
            Keva keva = C0W7R.LIZIZ.LIZ;
            if (keva != null) {
                keva.getBoolean("enable_fake_gps", false);
            }
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            builderNewBuilder.addQueryParameter("c_province_code", provinceCode);
            builderNewBuilder.addQueryParameter("c_city_code", cityCode);
            builderNewBuilder.addQueryParameter("c_district_code", districtCode);
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(builderNewBuilder.build().toString());
            request = builderNewBuilder2.build();
        }
        return chain.proceed(request);
    }
}
