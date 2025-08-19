package com.bytedance.ug.sdk.luckydog.api.network;

import X.AnonymousClass1509;
import X.C1161810gEK;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class LuckyDogTimeInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        String bdnEnv;
        Request request = chain.request();
        String value = null;
        if (request == null) {
            return chain.proceed(null);
        }
        if (C1161810gEK.LIZ(request.getPath())) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            if (request.getHeaders() != null) {
                arrayList.addAll(request.getHeaders());
            }
            arrayList.add(new Header("X-Bdn-Client-Timestamp", String.valueOf(System.currentTimeMillis())));
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(arrayList);
            Request requestBuild = builderNewBuilder.build();
            SsResponse ssResponseProceed = chain.proceed(requestBuild);
            try {
                List<Header> listHeaders = ssResponseProceed.headers();
                if (listHeaders != null) {
                    long j = 0;
                    for (Header header : listHeaders) {
                        if (header != null) {
                            if ("X-Bdn-Timestamp".equalsIgnoreCase(header.getName())) {
                                j = Long.parseLong(header.getValue());
                            } else if ("X-Bdn-Env".equalsIgnoreCase(header.getName())) {
                                String value2 = header.getValue();
                                LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
                                if (localSettings != null) {
                                    localSettings.setBdnEnv(value2);
                                }
                            } else if ("X-Tt-Logid".equalsIgnoreCase(header.getName())) {
                                value = header.getValue();
                            }
                        }
                    }
                    if (j != 0) {
                        TimeManager.inst().LIZ(j, jElapsedRealtime);
                        return ssResponseProceed;
                    }
                    String url = requestBuild.getUrl();
                    LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                    if (localSettings2 == null || (bdnEnv = localSettings2.getBdnEnv()) == null) {
                        bdnEnv = "";
                    }
                    AnonymousClass1509.LIZIZ(url, bdnEnv, value);
                    return ssResponseProceed;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.n.LuckyDogTimeInterceptor", "responseIntercept", "java/lang/Throwable", ProfileManager.VERSION);
                if (LuckyDogLogger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("time manager:");
                    sb.append(th.getLocalizedMessage());
                    LuckyDogLogger.e("LuckyDogTimeInterceptor", StringBuilderCache.release(sb));
                }
            }
            return ssResponseProceed;
        }
        return chain.proceed(request);
    }
}
