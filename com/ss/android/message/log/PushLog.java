package com.ss.android.message.log;

import O.O;
import X.C0HAB;
import X.C0HAR;
import X.C0HAT;
import X.C0HZA;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushLog {
    public static void onEventV3(String str, JSONObject jSONObject) throws JSONException {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("_event_v3", 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mes.log.PushLog", "oev3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onEvent(null, "event_v3", str, null, 0L, 0L, jSONObject);
    }

    public static void onEventNow(String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("_event_v3", 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mes.log.PushLog", "onEventNow", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C0HAT c0hat = new C0HAT();
        c0hat.LIZ = "event_v3";
        c0hat.LIZIZ = str;
        c0hat.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (C0HZA.LIZ) {
            C0HZA.LIZIZ("PushLog", O.C("category = ", c0hat.LIZ, " tag = ", c0hat.LIZIZ, " label = ", c0hat.LIZJ, " value = ", Long.valueOf(c0hat.LIZLLL), " ext_json = ", c0hat.LJFF));
        }
        C0HAR c0harLIZJ = C0HAR.LIZJ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication);
        if (c0harLIZJ != null) {
            c0harLIZJ.LIZLLL(c0hat);
        }
    }

    public static void onEventV3Bundle(String str, Bundle bundle) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_event_v3", 1);
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    jSONObject.put(str2, bundle.get(str2));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.log.PushLog", "onEventV3Bundle", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        onEvent(null, "event_v3", str, null, 0L, 0L, jSONObject);
    }

    public static void onEventV3(Context context, String str, JSONObject jSONObject) throws JSONException {
        onEventV3(context, str, jSONObject, false);
    }

    public static void onEvent(Context context, String str, JSONObject... jSONObjectArr) {
        if (jSONObjectArr != null && jSONObjectArr.length > 0) {
            onEvent(context, "event_v1", str, null, 0L, 0L, jSONObjectArr[0]);
        } else {
            onEvent(context, "event_v1", str, null, 0L, 0L, null);
        }
    }

    public static void onEventV3Bundle(Context context, String str, Bundle bundle) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_event_v3", 1);
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    jSONObject.put(str2, bundle.get(str2));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.log.PushLog", "onEventV3Bundle", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        onEvent(context, "event_v3", str, null, 0L, 0L, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2, JSONObject... jSONObjectArr) {
        if (jSONObjectArr != null && jSONObjectArr.length > 0) {
            onEvent(context, "event_v1", str, str2, 0L, 0L, jSONObjectArr[0]);
        } else {
            onEvent(context, "event_v1", str, str2, 0L, 0L, null);
        }
    }

    public static void onEventV3(Context context, String str, JSONObject jSONObject, boolean z) throws JSONException {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("_event_v3", 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mes.log.PushLog", "oev3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onEvent(context, "event_v3", str, null, 0L, 0L, jSONObject, z);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        onEvent(context, str, str2, str3, j, j2, jSONObject, false);
    }

    public static void onEvent(final Context context, final String str, final String str2, final String str3, final long j, final long j2, final JSONObject jSONObject, boolean z) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            if (!z && ToolUtils.LJJIFFI(context)) {
                C0HAB.LIZ().onEvent(context, str, str2, str3, j, j2, jSONObject);
            } else {
                new ThreadPlus() { // from class: X.0HAS
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() {
                        try {
                            C0HAT c0hat = new C0HAT();
                            c0hat.LIZ = str;
                            c0hat.LIZIZ = str2;
                            c0hat.LIZJ = str3;
                            c0hat.LIZLLL = j;
                            c0hat.LJ = j2;
                            JSONObject jSONObject2 = jSONObject;
                            if (jSONObject2 != null) {
                                c0hat.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            }
                            if (C0HZA.LIZ) {
                                C0HZA.LIZIZ("PushLog", O.C("category = ", c0hat.LIZ, " tag = ", c0hat.LIZIZ, " label = ", c0hat.LIZJ, " value = ", Long.valueOf(c0hat.LIZLLL), " ext_value = ", Long.valueOf(j2), " ext_json = ", c0hat.LJFF));
                            }
                            C0HAR c0harLIZJ = C0HAR.LIZJ(context);
                            if (c0harLIZJ != null) {
                                c0harLIZJ.LIZLLL(c0hat);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.mes.log.PushLog$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }.start();
            }
        }
    }
}
