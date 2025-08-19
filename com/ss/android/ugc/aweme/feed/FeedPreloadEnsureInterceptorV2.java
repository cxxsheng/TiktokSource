package com.ss.android.ugc.aweme.feed;

import X.C1225390hss;
import X.C1241710iJC;
import X.C1241720iJD;
import X.C1259950imc;
import X.C1269920j2h;
import X.C1316170kFI;
import X.C997103oM;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class FeedPreloadEnsureInterceptorV2 implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) throws JSONException {
        HttpUrl.Builder builderNewBuilder;
        double volume;
        String strLIZ;
        int iLIZLLL;
        int iLIZJ;
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        TypedByteArray typedByteArrayLIZ = null;
        if (httpUrl != null && request.isAddCommonParam() && (builderNewBuilder = httpUrl.newBuilder()) != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C1241720iJD<Double> c1241720iJD = C1241710iJC.LIZIZ;
            C1241710iJC.LIZ(c1241720iJD);
            if (c1241720iJD != null && c1241720iJD.LIZIZ) {
                volume = c1241720iJD.LIZJ.doubleValue();
            } else {
                volume = AudioUtils.getVolume();
            }
            builderNewBuilder.setQueryParameter("volume", Double.toString(volume));
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJ(jUptimeMillis2, "audio_volume_params_interceptor_duration");
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            C1241720iJD<String> c1241720iJD2 = C1241710iJC.LIZJ;
            C1241710iJC.LIZ(c1241720iJD2);
            if (c1241720iJD2 != null && c1241720iJD2.LIZIZ) {
                strLIZ = c1241720iJD2.LIZJ;
            } else {
                strLIZ = C1316170kFI.LIZ();
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                builderNewBuilder.setQueryParameter("download_sdk_info", strLIZ);
            }
            c1259950imc.LJ(SystemClock.uptimeMillis() - jUptimeMillis3, "download_sdk_info_interceptor_duration");
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            C1241720iJD<Integer> c1241720iJD3 = C1241710iJC.LIZLLL;
            C1241710iJC.LIZ(c1241720iJD3);
            if (c1241720iJD3 != null && c1241720iJD3.LIZIZ) {
                iLIZLLL = c1241720iJD3.LIZJ.intValue();
            } else {
                iLIZLLL = C1225390hss.LIZLLL();
            }
            builderNewBuilder.setQueryParameter("teen_protector_vote_aweme_count", Integer.toString(iLIZLLL));
            C1241720iJD<Integer> c1241720iJD4 = C1241710iJC.LJ;
            C1241710iJC.LIZ(c1241720iJD4);
            if (c1241720iJD4 != null && c1241720iJD4.LIZIZ) {
                iLIZJ = c1241720iJD4.LIZJ.intValue();
            } else {
                iLIZJ = C1225390hss.LIZJ();
            }
            builderNewBuilder.setQueryParameter("last_teen_protector_vote_aweme_interval", Integer.toString(iLIZJ));
            c1259950imc.LJ(SystemClock.uptimeMillis() - jUptimeMillis4, "teens_params_interceptor_duration");
            if (httpUrl != null && C1269920j2h.LJ()) {
                typedByteArrayLIZ = C1269920j2h.LIZ(1, httpUrl.queryParameter("pull_type"), request);
            }
            ArrayList arrayList = new ArrayList();
            List<Header> headers = chain.request().getHeaders();
            if (headers != null) {
                arrayList.addAll(headers);
            }
            FeedPreloadEnsureInterceptor.LIZ(arrayList);
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.headers(arrayList);
            builderNewBuilder2.url(builderNewBuilder.toString());
            if (typedByteArrayLIZ != null) {
                builderNewBuilder2.method(request.getMethod(), typedByteArrayLIZ);
                request = builderNewBuilder2.build();
            } else {
                request = builderNewBuilder2.build();
            }
        }
        return chain.proceed(request);
    }
}
