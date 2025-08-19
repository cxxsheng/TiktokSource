package com.ss.android.ugc.aweme.deeplink;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class UGLibraQueryParamHandler implements Interceptor {
    public static volatile long c;
    public static volatile String d;
    public static volatile String e;
    public static final UGLibraQueryParamHandler a = new UGLibraQueryParamHandler();
    public static volatile String b = "";
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));

    public final String LIZ() {
        String str = b;
        if (str.length() > 0) {
            return str;
        }
        String string = ((Keva) f.getValue()).getString("gd_label", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            Request request = chain.request();
            HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
            if (httpUrl == null) {
                SsResponse<?> ssResponseProceed = chain.proceed(request);
                Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
                return ssResponseProceed;
            }
            String strEncodedPath = httpUrl.encodedPath();
            if (!Intrinsics.areEqual(strEncodedPath, "/aweme/v2/feed/") && !Intrinsics.areEqual(strEncodedPath, "/tfe/api/request_combine/v1/")) {
                SsResponse<?> ssResponseProceed2 = chain.proceed(request);
                Intrinsics.checkNotNullExpressionValue(ssResponseProceed2, "proceed(...)");
                return ssResponseProceed2;
            }
            if (!ABManager.getInstance().getBooleanValue(true, "upload_gd_label_to_feed_v2", 31744, true)) {
                Intrinsics.checkNotNull(request);
                return LIZIZ(chain, request, strEncodedPath);
            }
            try {
                String strQueryParameter = httpUrl.queryParameter("ug_ab_params");
                if (strQueryParameter != null && strQueryParameter.length() != 0) {
                    jSONObject = new JSONObject(strQueryParameter);
                } else {
                    jSONObject = new JSONObject();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ugl", "int", "java/lang/Throwable", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            try {
                String strLIZ = a.LIZ();
                if (strLIZ.length() > 0) {
                    jSONObject.put("gd_label", strLIZ);
                    long j = c;
                    if (j <= 0) {
                        j = ((Keva) f.getValue()).getLong("gd_label_active_timestamp", 0L);
                    }
                    jSONObject.put("gd_label_active_timestamp", j);
                }
                String str = d;
                if (StringExtKt.isNotNullOrEmpty(str) && str != null) {
                    jSONObject.put("gids", d);
                }
                String str2 = e;
                if (StringExtKt.isNotNullOrEmpty(str2) && str2 != null) {
                    jSONObject.put("cids", e);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dee.ugl", "int", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "UGLibraQueryParamHandler", Log.getStackTraceString(th2));
            }
            builderNewBuilder.addQueryParameter("ug_ab_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("widget_install_status", AppWidgetKevaHelper.LIZ().getString("ug_custom_key_widget_has_install", "0"));
            builderNewBuilder.addQueryParameter("ug_custom_key", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            String string = builderNewBuilder.build().url().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(string);
            Request requestBuild = builderNewBuilder2.build();
            Intrinsics.checkNotNull(requestBuild);
            return LIZIZ(chain, requestBuild, strEncodedPath);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.dee.ugl", "int", "java/lang/Throwable", ProfileManager.VERSION);
            throw th3;
        }
    }

    public static SsResponse LIZIZ(Interceptor.Chain chain, Request request, String str) {
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            if (Intrinsics.areEqual(str, "/aweme/v2/feed/")) {
                IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                Intrinsics.checkNotNull(ssResponseProceed);
                iRouteMonitorApiLJJJJLL.LJIJJLI(ssResponseProceed);
            }
            Intrinsics.checkNotNull(ssResponseProceed);
            return ssResponseProceed;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ugl", "noferes1", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }
}
