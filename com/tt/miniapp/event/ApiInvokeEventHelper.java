package com.tt.miniapp.event;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ApiInvokeEventHelper {
    public static HashSet<String> highSamplingRateApis;
    public static HashSet<String> ignoreApis;
    public static final ApiInvokeEventHelper INSTANCE = new ApiInvokeEventHelper();
    public static final Lazy lazyIgnoreApis$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(534));
    public static final Lazy lazyHighSamplingRateApis$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(533));
    public static final boolean isOpt = BdpApiOptAb.isApiCostOpt();

    private final HashSet<String> getLazyHighSamplingRateApis() {
        return (HashSet) lazyHighSamplingRateApis$delegate.getValue();
    }

    private final HashSet<String> getLazyIgnoreApis() {
        return (HashSet) lazyIgnoreApis$delegate.getValue();
    }

    private final boolean hasCachedHighSamplingRateApi() {
        if (highSamplingRateApis != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    private final boolean hasCachedIgnoreApis() {
        if (ignoreApis != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void preload() {
        ApiInvokeEventHelper apiInvokeEventHelper = INSTANCE;
        apiInvokeEventHelper.getLazyIgnoreApis();
        apiInvokeEventHelper.getLazyHighSamplingRateApis();
    }

    private final boolean testHitHighSamplingRateApi(String str) {
        HashSet<String> hashSet = highSamplingRateApis;
        if (hashSet != null && hashSet.contains(str)) {
            return true;
        }
        return false;
    }

    private final boolean testHitIgnoreApi(String str) {
        HashSet<String> hashSet = ignoreApis;
        if (hashSet != null && hashSet.contains(str)) {
            return true;
        }
        return false;
    }

    public final boolean checkHitHighSamplingRateApiOpt(String str) {
        return getLazyHighSamplingRateApis().contains(str);
    }

    public final boolean checkHitIgnoreApiOpt(String str) {
        return getLazyIgnoreApis().contains(str);
    }

    public final boolean checkHitHighSamplingRateApi(Context context, String str) {
        if (!hasCachedHighSamplingRateApi()) {
            highSamplingRateApis = new HashSet<>(SettingsDAO.getListString(context, Settings.BDP_INVOKE_EVENT_SETTINGS, Settings.BdpInvokeEvent.HIGH_SAMPLING_RATE_APIS));
        }
        return testHitHighSamplingRateApi(str);
    }

    public final boolean checkHitIgnoreApi(Context context, String str) {
        if (!hasCachedIgnoreApis()) {
            ignoreApis = new HashSet<>(SettingsDAO.getListString(context, Settings.BDP_INVOKE_EVENT_SETTINGS, Settings.BdpInvokeEvent.IGNORE_APIS));
        }
        return testHitIgnoreApi(str);
    }

    @JvmStatic
    public static final String getInvokeStatus(String str, String str2) {
        if (str2 == null) {
            return "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(":ok");
        if (StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb), false, 2, null)) {
            return "success";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(":fail");
        if (StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb2), false, 2, null)) {
            return "fail";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(":cancel");
        if (!StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb3), false, 2, null)) {
            return "unknown";
        }
        return "cancel";
    }

    @JvmStatic
    public static final void buildEventAndFlush(String str, BdpAppContext bdpAppContext, String str2, String str3, long j, JSONObject jSONObject) {
        String invokeStatus = getInvokeStatus(str2, jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder(str, bdpAppContext, null, null);
        builder.kv("invokeType", str3);
        builder.kv("method", str2);
        builder.kv("duration", Long.valueOf(j));
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
        builder.kv("errNo", Integer.valueOf(jSONObject.optInt("errNo")));
        builder.kv("errorType", jSONObject.optString("errorType"));
        builder.kv("errorCode", Integer.valueOf(jSONObject.optInt("errorCode")));
        builder.kv("status", invokeStatus);
        builder.kv("resultType", invokeStatus);
        builder.flush();
    }

    private final void mpApiInvokeOpt(final BdpAppContext bdpAppContext, final String str, final boolean z, final String str2, final long j, final long j2, final JSONObject jSONObject) {
        if (bdpAppContext == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpPoolUtils.postEventTask(new Runnable() { // from class: com.tt.miniapp.event.ApiInvokeEventHelper.mpApiInvokeOpt.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                ApiInvokeDurMetric.INSTANCE.addApiInvokeInfo(bdpAppContext, str, z, j, j2, jCurrentTimeMillis);
                ApiInvokeEventHelper apiInvokeEventHelper = ApiInvokeEventHelper.INSTANCE;
                if (apiInvokeEventHelper.checkHitIgnoreApiOpt(str)) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("event ");
                        sb.append(str);
                        sb.append(" hit ignoreApis");
                        BdpLogger.d("ApiInvokeEventHelper", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                if (apiInvokeEventHelper.checkHitHighSamplingRateApiOpt(str)) {
                    str3 = "mp_invoke_high_sampling_rate";
                } else {
                    str3 = "mp_invoke_normal";
                }
                ApiInvokeEventHelper.buildEventAndFlush(str3, bdpAppContext, str, str2, jCurrentTimeMillis - j, jSONObject);
            }
        });
    }

    public final void mpApiInvoke(final BdpAppContext bdpAppContext, final String method, boolean z, final String invokeType, long j, long j2, final JSONObject jsonResult) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(invokeType, "invokeType");
        Intrinsics.checkNotNullParameter(jsonResult, "jsonResult");
        if (isOpt) {
            mpApiInvokeOpt(bdpAppContext, method, z, invokeType, j, j2, jsonResult);
            return;
        }
        if (bdpAppContext == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final long j3 = jCurrentTimeMillis - j;
        ApiInvokeDurMetric.INSTANCE.addApiInvokeInfo(bdpAppContext, method, z, j, j2, jCurrentTimeMillis);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "mp_invoke_normal";
        if (hasCachedIgnoreApis() && hasCachedHighSamplingRateApi()) {
            if (testHitIgnoreApi(method)) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("event ");
                    sb.append(method);
                    sb.append(" hit ignoreApis");
                    BdpLogger.d("ApiInvokeEventHelper", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            if (testHitHighSamplingRateApi(method)) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("event ");
                    sb2.append(method);
                    sb2.append(" hit highSamplingRateApis");
                    BdpLogger.d("ApiInvokeEventHelper", StringBuilderCache.release(sb2));
                }
                objectRef.element = "mp_invoke_high_sampling_rate";
            }
            BdpPoolUtils.postEventTask(new Runnable() { // from class: com.tt.miniapp.event.ApiInvokeEventHelper.mpApiInvoke.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ApiInvokeEventHelper.buildEventAndFlush(objectRef.element, bdpAppContext, method, invokeType, j3, jsonResult);
                }
            });
            return;
        }
        BdpPoolUtils.postEventTask(new Runnable() { // from class: com.tt.miniapp.event.ApiInvokeEventHelper.mpApiInvoke.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ApiInvokeEventHelper apiInvokeEventHelper = ApiInvokeEventHelper.INSTANCE;
                if (apiInvokeEventHelper.checkHitIgnoreApi(bdpAppContext.getApplicationContext(), method)) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("event ");
                        sb3.append(method);
                        sb3.append(" hit ignoreApis");
                        BdpLogger.d("ApiInvokeEventHelper", StringBuilderCache.release(sb3));
                        return;
                    }
                    return;
                }
                if (apiInvokeEventHelper.checkHitHighSamplingRateApi(bdpAppContext.getApplicationContext(), method)) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("event ");
                        sb4.append(method);
                        sb4.append(" hit highSamplingRateApis");
                        BdpLogger.d("ApiInvokeEventHelper", StringBuilderCache.release(sb4));
                    }
                    objectRef.element = "mp_invoke_high_sampling_rate";
                }
                ApiInvokeEventHelper.buildEventAndFlush(objectRef.element, bdpAppContext, method, invokeType, j3, jsonResult);
            }
        });
    }
}
