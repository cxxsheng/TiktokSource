package com.bytedance.android.monitorV2;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.util.ReportDataUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ValidationReport {
    public static HybridSettingInitConfig LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(47));
    public static final String LIZJ = "/monitor/data/validation";
    public static final Map<String, String> LIZLLL;

    static {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        Application application = HybridMultiMonitor.getInstance().LIZ;
        Pair[] pairArr = new Pair[10];
        String string10 = null;
        if (application != null) {
            string = application.getString(R.string.__res_0x7f112c46);
        } else {
            string = null;
        }
        pairArr[0] = TuplesKt.to("EVENT_CREATE", string);
        if (application != null) {
            string2 = application.getString(R.string.__res_0x7f112c4b);
        } else {
            string2 = null;
        }
        pairArr[1] = TuplesKt.to("EVENT_UPLOAD", string2);
        if (application != null) {
            string3 = application.getString(R.string.__res_0x7f11771c);
        } else {
            string3 = null;
        }
        pairArr[2] = TuplesKt.to("SAMPLE_THROW", string3);
        if (application != null) {
            string4 = application.getString(R.string.__res_0x7f112c4a);
        } else {
            string4 = null;
        }
        pairArr[3] = TuplesKt.to("EVENT_TERMINATED", string4);
        if (application != null) {
            string5 = application.getString(R.string.__res_0x7f11871a);
        } else {
            string5 = null;
        }
        pairArr[4] = TuplesKt.to("SWITCH_OFF", string5);
        if (application != null) {
            string6 = application.getString(R.string.__res_0x7f116624);
        } else {
            string6 = null;
        }
        pairArr[5] = TuplesKt.to("PARAM_EXCEPTION", string6);
        if (application != null) {
            string7 = application.getString(R.string.__res_0x7f110fe7);
        } else {
            string7 = null;
        }
        pairArr[6] = TuplesKt.to("CATCH_EXCEPTION", string7);
        if (application != null) {
            string8 = application.getString(R.string.__res_0x7f112c49);
        } else {
            string8 = null;
        }
        pairArr[7] = TuplesKt.to("EVENT_REPEATED", string8);
        if (application != null) {
            string9 = application.getString(R.string.__res_0x7f114f07);
        } else {
            string9 = null;
        }
        pairArr[8] = TuplesKt.to("INVALID_CASE", string9);
        if (application != null) {
            string10 = application.getString(R.string.__res_0x7f114f07);
        }
        pairArr[9] = TuplesKt.to("BLOCK_LIST", string10);
        LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public static void LIZ(String str) {
        String host;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json"), str);
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(mediaType, jsonString)");
        Request.Builder builder = new Request.Builder();
        StringBuilder sb = new StringBuilder();
        HybridSettingInitConfig hybridSettingInitConfig = LIZ;
        if (hybridSettingInitConfig != null) {
            host = hybridSettingInitConfig.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        sb.append(LIZJ);
        builder.url(sb.toString());
        builder.method("POST", requestBodyCreate);
        builder.addHeader("Content-Type", "application/json");
        Request requestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(requestBuild, "Builder()\n            .u…on\")\n            .build()");
        try {
            Object value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-client>(...)");
            MonitorLog.d("Validation", "report code " + ((OkHttpClient) value).newCall(requestBuild).execute().code());
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.val2", "doval11r", "java/io/IOException", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
        }
    }

    public static void LIZJ(HybridEvent event) throws JSONException {
        JSONObject jSONObjectCustomEventToJsonObj;
        boolean z;
        String str;
        String str2;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String strName = null;
        if (event instanceof CommonEvent) {
            jSONObjectCustomEventToJsonObj = ReportDataUtils.INSTANCE.commonEventToJsonObj((CommonEvent) event);
        } else if (event instanceof CustomEvent) {
            jSONObjectCustomEventToJsonObj = ReportDataUtils.INSTANCE.customEventToJsonObj((CustomEvent) event);
        } else {
            jSONObjectCustomEventToJsonObj = null;
        }
        JSONObject body = new JSONObject().put(MiPushMessage.KEY_EXTRA, jSONObjectCustomEventToJsonObj);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "module", "monitor");
        HybridEvent.EventPhase eventPhase = HybridEvent.EventPhase.EVENT_UPLOAD;
        if (eventPhase != event.getState().getEventPhase() && HybridEvent.EventPhase.SAMPLE_THROW != event.getState().getEventPhase()) {
            JsonUtils.safePut(jSONObject, "body", new JSONObject());
        } else {
            JsonUtils.safePut(jSONObject, "body", body);
        }
        JsonUtils.safePut(jSONObject, "ev_type", event.getEventType());
        JsonUtils.safePut(jSONObject, "timestamp", System.currentTimeMillis());
        int i = 1;
        if (HybridEvent.EventPhase.SAMPLE_THROW != event.getState().getEventPhase()) {
            z = true;
        } else {
            z = false;
        }
        JsonUtils.safePut(jSONObject, "hit_sample", Boolean.valueOf(z));
        HybridSettingInitConfig hybridSettingInitConfig = LIZ;
        if (hybridSettingInitConfig != null) {
            str = hybridSettingInitConfig.LJFF;
        } else {
            str = null;
        }
        JsonUtils.safePut(jSONObject, "device_id", str);
        HybridSettingInitConfig hybridSettingInitConfig2 = LIZ;
        if (hybridSettingInitConfig2 != null) {
            str2 = hybridSettingInitConfig2.LIZJ;
        } else {
            str2 = null;
        }
        JsonUtils.safePut(jSONObject, "os", str2);
        String eventType = event.getEventType();
        Intrinsics.checkNotNullExpressionValue(body, "body");
        JsonUtils.safePut(jSONObject, "container_name", LIZIZ("container_name", eventType, body));
        JsonUtils.safePut(jSONObject, "container_type", event.getNativeBase().containerType);
        JsonUtils.safePut(jSONObject, "url", LIZIZ("url", event.getEventType(), body));
        JsonUtils.safePut(jSONObject, "bid", ReportDataUtils.INSTANCE.determineBid(event));
        HybridSettingInitConfig hybridSettingInitConfig3 = LIZ;
        if (hybridSettingInitConfig3 != null) {
            aid = hybridSettingInitConfig3.getAid();
        } else {
            aid = null;
        }
        JsonUtils.safePut(jSONObject, "aid", aid);
        JsonUtils.safePut(jSONObject, "sdk_version", "9.2.0");
        JsonUtils.safePut(jSONObject, "sdk_name", "Android Hybrid Monitor");
        JsonUtils.safePut(jSONObject, "trace_id", event.getEventId());
        if (eventPhase != event.getState().getEventPhase() && HybridEvent.EventPhase.EVENT_CREATE != event.getState().getEventPhase()) {
            i = 0;
        }
        JsonUtils.safePut(jSONObject, "trace_type", i);
        if (HybridEvent.EventPhase.EVENT_TERMINATED == event.getState().getEventPhase()) {
            HybridEvent.TerminateType terminateType = event.getState().getTerminateType();
            if (terminateType != null) {
                strName = terminateType.name();
            }
        } else {
            HybridEvent.EventPhase eventPhase2 = event.getState().getEventPhase();
            if (eventPhase2 != null) {
                strName = eventPhase2.name();
            }
        }
        String str3 = LIZLLL.get(strName);
        if (str3 != null) {
            strName = str3;
        }
        JsonUtils.safePut(jSONObject, "trace_content", strName);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r6, java.lang.String r7, org.json.JSONObject r8) {
        /*
            java.lang.String r2 = "url"
            java.lang.String r5 = ""
            boolean r0 = android.text.TextUtils.equals(r2, r6)     // Catch: org.json.JSONException -> L4f
            java.lang.String r1 = "extra"
            if (r0 == 0) goto L32
            java.lang.String r0 = "custom"
            boolean r0 = android.text.TextUtils.equals(r0, r7)     // Catch: org.json.JSONException -> L4f
            if (r0 == 0) goto L1f
            org.json.JSONObject r0 = r8.optJSONObject(r1)     // Catch: org.json.JSONException -> L4f
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.optString(r2)     // Catch: org.json.JSONException -> L4f
            goto L5f
        L1f:
            org.json.JSONObject r1 = r8.optJSONObject(r1)     // Catch: org.json.JSONException -> L4f
            if (r1 == 0) goto L4d
            java.lang.String r0 = "nativeBase"
            org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: org.json.JSONException -> L4f
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.optString(r6)     // Catch: org.json.JSONException -> L4f
            goto L5f
        L32:
            java.lang.String r0 = "container_name"
            boolean r0 = android.text.TextUtils.equals(r0, r6)     // Catch: org.json.JSONException -> L4f
            if (r0 == 0) goto L5e
            org.json.JSONObject r1 = r8.optJSONObject(r1)     // Catch: org.json.JSONException -> L4f
            if (r1 == 0) goto L4d
            java.lang.String r0 = "containerBase"
            org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: org.json.JSONException -> L4f
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.optString(r6)     // Catch: org.json.JSONException -> L4f
            goto L5f
        L4d:
            r0 = 0
            goto L5f
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.mon1.val2"
            java.lang.String r2 = "extifok"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.monitorV2.util.ExceptionUtil.handleException(r4)
        L5e:
            r0 = r5
        L5f:
            if (r0 == 0) goto L62
            return r0
        L62:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.ValidationReport.LIZIZ(java.lang.String, java.lang.String, org.json.JSONObject):java.lang.String");
    }
}
