package com.ss.android.common.lib;

import O.O;
import X.C0H2B;
import X.C20468414wJ;
import X.C215293197g;
import X.C21652919hs;
import X.C21657319ia;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.util.BlockHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskOptAB;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedMobService;
import com.ss.android.ugc.aweme.lancet.AppLogLancet;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class AppLogNewUtils {
    public static void onEventV3(String str, JSONObject jSONObject) {
        com_ss_android_common_lib_AppLogNewUtils_com_ss_android_ugc_aweme_lancet_MobClickLancet_onEventV3(str, jSONObject);
    }

    public static void onEventV3Bundle(String str, Bundle bundle) {
        com_ss_android_common_lib_AppLogNewUtils_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEventV3Bundle(str, bundle);
    }

    public static JSONObject copyJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys == null) {
            return null;
        }
        while (itKeys.hasNext()) {
            linkedList.add(itKeys.next());
        }
        try {
            return new JSONObject(jSONObject, (String[]) linkedList.toArray(new String[0]));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.lib1.AppLogNewUtils", "copyJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void com_ss_android_common_lib_AppLogNewUtils_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEventV3(String str, JSONObject jSONObject) throws JSONException {
        AppLogLancet.handleLaunchLog(str, jSONObject, null);
        com_ss_android_common_lib_AppLogNewUtils__onEventV3$___twin___(str, jSONObject);
    }

    public static void com_ss_android_common_lib_AppLogNewUtils_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEventV3Bundle(String str, Bundle bundle) throws JSONException {
        AppLogLancet.handleLaunchLog(str, null, bundle);
        com_ss_android_common_lib_AppLogNewUtils__onEventV3Bundle$___twin___(str, bundle);
    }

    public static void com_ss_android_common_lib_AppLogNewUtils__onEventV3$___twin___(final String str, JSONObject jSONObject) throws JSONException {
        if (!C21652919hs.LIZ(1, str)) {
            return;
        }
        final JSONObject jSONObjectCopyJson = copyJson(jSONObject);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (AppLog.getSwitchToBdtracker()) {
            if (StringUtils.isEmpty(str)) {
                return;
            }
            if (jSONObjectCopyJson == null) {
                jSONObjectCopyJson = new JSONObject();
            }
            try {
                jSONObjectCopyJson.put("_event_v3", 1);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.lib1.AppLogNewUtils", "com_ss_android_common_lib_AppLogNewUtils__onEventV3$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            AppLog.onEvent((Context) null, "event_v3", str, (String) null, 0L, 0L, jSONObjectCopyJson);
            return;
        }
        final long jLIZ = C20468414wJ.LIZ();
        final int iLIZIZ = C21657319ia.LIZIZ(str);
        if (iLIZIZ > 0) {
            C21657319ia.LIZ.LJIILLIIL(EventStage.COLLECTED, str, String.valueOf(jLIZ), jCurrentTimeMillis, StageEventType.V3_EVENT);
        }
        C0H2B.LJI().LJ(new Runnable() { // from class: X.19hq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (iLIZIZ > 0) {
                    C21657319ia.LIZ.LJIILLIIL(EventStage.PRE_PROCESS_START, str, String.valueOf(jLIZ), jCurrentTimeMillis, StageEventType.V3_EVENT);
                }
                BlockHelper.tryBlock();
                if (!StringUtils.isEmpty(str) && C21652919hs.LIZ(2, str)) {
                    JSONObject jSONObject2 = jSONObjectCopyJson;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    try {
                        jSONObject2.put("_event_v3", 1);
                        jSONObject2.put("event_v3_reserved_field_time_stamp", jCurrentTimeMillis);
                        jSONObject2.put("_applog_sdk_monitor_id", jLIZ);
                        jSONObject2.put("_applog_sdk_event_stained", iLIZIZ);
                        String abSDKVersion = AppLog.getAbSDKVersion();
                        if (!TextUtils.isEmpty(abSDKVersion)) {
                            jSONObject2.put("ab_sdk_version", abSDKVersion);
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.com.lib1.AppLogNewUtils$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    AppLog.onEvent((Context) null, "event_v3", str, (String) null, 0L, 0L, jSONObject2);
                    return;
                }
                if (iLIZIZ > 0) {
                    C21657319ia.LIZ.LJIILLIIL(EventStage.FILTER_EVENT_BLOCKED, str, String.valueOf(jLIZ), jCurrentTimeMillis, StageEventType.V3_EVENT);
                }
            }
        });
    }

    public static void com_ss_android_common_lib_AppLogNewUtils_com_ss_android_ugc_aweme_lancet_MobClickLancet_onEventV3(String str, JSONObject jSONObject) throws JSONException {
        if (ScrollBgTaskOptAB.LIZ() && "pitaya2_task".equals(str)) {
            return;
        }
        if (AppContextManager.INSTANCE.isHotsoon()) {
            ((IHotsoonFeedMobService) ServiceManager.get().getService(IHotsoonFeedMobService.class)).LIZIZ();
        }
        PadMobServiceImpl.LJIIIIZZ().LIZIZ(str, jSONObject);
        com_ss_android_common_lib_AppLogNewUtils_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEventV3(str, jSONObject);
        C215293197g.LIZIZ.LJJIIJ().u0(str, jSONObject);
        CommonFeedServiceImpl.LJJJ().LJ().onEventV3ForFeedMobLancet(str, jSONObject);
    }

    public static void com_ss_android_common_lib_AppLogNewUtils__onEventV3Bundle$___twin___(final String str, final Bundle bundle) throws JSONException {
        if (!C21652919hs.LIZ(1, str)) {
            return;
        }
        if (AppLog.getSwitchToBdtracker()) {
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
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.lib1.AppLogNewUtils", "com_ss_android_common_lib_AppLogNewUtils__onEventV3Bundle$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            AppLog.onEvent((Context) null, "event_v3", str, (String) null, 0L, 0L, jSONObject);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jLIZ = C20468414wJ.LIZ();
        final int iLIZIZ = C21657319ia.LIZIZ(str);
        if (iLIZIZ > 0) {
            C21657319ia.LIZ.LJIILLIIL(EventStage.COLLECTED, str, String.valueOf(jLIZ), jCurrentTimeMillis, StageEventType.V3_EVENT);
        }
        C0H2B.LJI().LJ(new Runnable() { // from class: X.19hr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!StringUtils.isEmpty(str) && C21652919hs.LIZ(2, str)) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("_event_v3", 1);
                        jSONObject2.put("event_v3_reserved_field_time_stamp", jCurrentTimeMillis);
                        jSONObject2.put("_applog_sdk_monitor_id", jLIZ);
                        jSONObject2.put("_applog_sdk_event_stained", iLIZIZ);
                        Bundle bundle2 = bundle;
                        if (bundle2 != null) {
                            for (String str3 : bundle2.keySet()) {
                                jSONObject2.put(str3, bundle.get(str3));
                            }
                        }
                        String abSDKVersion = AppLog.getAbSDKVersion();
                        if (!TextUtils.isEmpty(abSDKVersion)) {
                            jSONObject2.put("ab_sdk_version", abSDKVersion);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.lib1.AppLogNewUtils$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    AppLog.onEvent((Context) null, "event_v3", str, (String) null, 0L, 0L, jSONObject2);
                    return;
                }
                if (iLIZIZ > 0) {
                    C21657319ia.LIZ.LJIILLIIL(EventStage.FILTER_EVENT_BLOCKED, str, String.valueOf(jLIZ), jCurrentTimeMillis, StageEventType.V3_EVENT);
                }
            }
        });
    }

    public static void onInternalEventV3(String str, Bundle bundle, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        String strC = O.C("second_app_", str);
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str5 : bundle.keySet()) {
                            jSONObject2.put(str5, bundle.get(str5));
                        }
                        jSONObject2.put("params_for_special", "second_app");
                        jSONObject2.put("second_appid", str2);
                        jSONObject2.put("second_appname", str3);
                        jSONObject2.put("product_type", str4);
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        CatcherTrace.reportThrowable(th, "c.s.a.com.lib1.AppLogNewUtils", "onInternalEventV3", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        onEventV3(strC, jSONObject);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        onEventV3(strC, jSONObject);
    }

    public static void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strC = O.C("second_app_", str);
        try {
            jSONObject.put("params_for_special", "second_app");
            jSONObject.put("second_appid", str2);
            jSONObject.put("second_appname", str3);
            jSONObject.put("product_type", str4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.lib1.AppLogNewUtils", "onInternalEventV3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        onEventV3(strC, jSONObject);
    }
}
