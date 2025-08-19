package com.ss.android.ugc.aweme.download.component_api.utils;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes21.dex */
public final class SicilyNewUserGreyManager {
    public static final SicilyNewUserGreyManager LIZ = new SicilyNewUserGreyManager();
    public static final Gson LIZIZ;
    public static final OkHttpClient LIZJ;
    public static SicilyGreyDownloadBean LIZLLL;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setPrettyPrinting();
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LIZIZ = gsonCreate;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.retryOnConnectionFailure(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(2L, timeUnit);
        builder.readTimeout(2L, timeUnit);
        builder.writeTimeout(2L, timeUnit);
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        Intrinsics.checkNotNullExpressionValue(okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build, "build(...)");
        LIZJ = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
    }

    public static void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            StringBuilder sb = new StringBuilder();
            Map mapLIZIZ = LIZIZ(context);
            LIZJ(0, -1);
            LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("Connection", "close")), mapLIZIZ, sb, new ALambdaS911S0100000_27(sb, 27));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.do.com45.ut.SicilyNewUserGreyManager", "requestPatchInfoSync", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static Map LIZIZ(Context context) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("device_id", DeviceRegisterManager.getDeviceId());
        linkedHashMap.put("channel", DeviceRegisterManager.getChannel(context));
        linkedHashMap.put("aid", "581895");
        linkedHashMap.put("device_platform", "android");
        linkedHashMap.put("device_type", Build.MODEL);
        linkedHashMap.put("device_brand", Build.BRAND);
        linkedHashMap.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        if (Process.is64Bit()) {
            str = "64";
        } else {
            str = "32";
        }
        linkedHashMap.put("cpu_abi", str);
        linkedHashMap.put("diff_sdk_version", "3");
        linkedHashMap.put("alg", "wp");
        linkedHashMap.put("current_identity", "empty_cur_identity");
        linkedHashMap.put("base_identity", "empty_base_identity");
        linkedHashMap.put("update_version_code", ProfileManager.VERSION);
        linkedHashMap.put("base_update_version_code", ProfileManager.VERSION);
        Locale locale = context.getResources().getConfiguration().locale;
        if (locale != null) {
            linkedHashMap.put("language", locale.getLanguage());
            linkedHashMap.put("country", locale.getCountry());
        }
        return linkedHashMap;
    }

    public static void LIZJ(int i, int i2) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("action", i);
        eventMapBuilder.appendParam("update_version_code", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sicily_new_grey_event", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.download.component_api.utils.SicilyNewUserGreyManager", "com.ss.android.ugc.aweme.download.component_api.utils.SicilyNewUserGreyManager", "reportNewUserEvent", "(II)V", "0");
    }

    public static void LIZ(Map map, Map map2, StringBuilder sb, final Function1 function1) {
        HttpUrl.Builder builderNewBuilder;
        Set<Map.Entry> setEntrySet;
        if (TextUtils.isEmpty("https://thanos.zijieapi.com//thanos/update/v1")) {
            sb.append("url is empty");
            function1.invoke(null);
            return;
        }
        Request.Builder builder = new Request.Builder();
        if (map != null && (setEntrySet = map.entrySet()) != null && (r2 = setEntrySet.iterator()) != null) {
            for (Map.Entry entry : setEntrySet) {
                builder.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        HttpUrl httpUrl = HttpUrl.parse("https://thanos.zijieapi.com//thanos/update/v1");
        if (httpUrl != null && (builderNewBuilder = httpUrl.newBuilder()) != null) {
            Set<Map.Entry> setEntrySet2 = ((LinkedHashMap) map2).entrySet();
            if (setEntrySet2 == null || (r2 = setEntrySet2.iterator()) == null) {
                function1.invoke(null);
                return;
            }
            for (Map.Entry entry2 : setEntrySet2) {
                builderNewBuilder.addQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
            }
            builder.url(builderNewBuilder.build());
            Request requestBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
            LIZJ.newCall(requestBuild).enqueue(new Callback() { // from class: X.0is8
                @Override // okhttp3.Callback
                public final void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    function1.invoke(response);
                }

                @Override // okhttp3.Callback
                public final void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    function1.invoke(null);
                }
            });
            return;
        }
        function1.invoke(null);
    }
}
