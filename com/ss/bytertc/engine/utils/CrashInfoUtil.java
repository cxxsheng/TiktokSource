package com.ss.bytertc.engine.utils;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class CrashInfoUtil {
    public static volatile Method getAddTagsStaticMethod;
    public static AtomicInteger isApplogOrBDTracker = new AtomicInteger(0);
    public static volatile Method onEventV3StaticMethod;

    public static void getEventMethod() {
        if (onEventV3StaticMethod == null) {
            getMethodFromAppLog();
        }
        if (onEventV3StaticMethod == null) {
            getMethodFromBDTracker();
        }
    }

    public static void getMethodFromAppLog() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.applog.AppLog");
            onEventV3StaticMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class);
            isApplogOrBDTracker.set(1);
            LogUtil.d("CrashInfoUtil", "upload AppLog Success!");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "gmetfappl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload error (AppLog)");
            sb.append(e);
            LogUtil.e("CrashInfoUtil", StringBuilderCache.release(sb));
        }
    }

    public static void getMethodFromBDTracker() {
        try {
            onEventV3StaticMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.applog.AppLog").getMethod("onEventV3", String.class, JSONObject.class);
            isApplogOrBDTracker.set(2);
            LogUtil.d("CrashInfoUtil", "upload BDTracker Success!");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "gmetfbdtra7", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload error (bdtracker)");
            sb.append(e);
            LogUtil.e("CrashInfoUtil", StringBuilderCache.release(sb));
        }
    }

    public static void getMethodFromNpth() {
        try {
            getAddTagsStaticMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.crash.Npth").getMethod("addTags", Map.class);
            LogUtil.d("CrashInfoUtil", "upload Npth Success!");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "getMethodFromNpth", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload error (Npth)");
            sb.append(e);
            LogUtil.e("CrashInfoUtil", StringBuilderCache.release(sb));
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        LogUtil.i("CrashInfoUtil", "addTags");
        getMethodFromNpth();
        if (getAddTagsStaticMethod != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getAddTagsStaticMethod, null, new Object[]{map});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "addTags", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload error ");
                sb.append(e);
                LogUtil.e("CrashInfoUtil", StringBuilderCache.release(sb));
            }
        }
    }

    public static void addTagsReport(String str) {
        LogUtil.d("CrashInfoUtil", "addTagsReport...");
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            }
            addTags(map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "addTagsReport", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("CrashInfoUtil", O.C("addTagsReport catch exception.\n", e.getMessage()));
        }
    }

    public static void onEventV3Report(String str) throws JSONException {
        LogUtil.d("CrashInfoUtil", "onEventV3Report...");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("custom", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject2.put("sdk_version", "1.3.0");
            if (jSONObject.optString("rtc_room_id", "").isEmpty()) {
                jSONObject2.put("sdk_aid", 2255);
            } else {
                jSONObject2.put("sdk_aid", 1304);
            }
            onEventV3("sdk_session_launch", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "onEventV3Report", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("CrashInfoUtil", O.C("onEventV3Report catch exception.\n", e.getMessage()));
        }
    }

    public static void onEventV3(String str, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventV2 monitorName ");
        sb.append(str);
        LogUtil.d("CrashInfoUtil", StringBuilderCache.release(sb));
        getEventMethod();
        if (onEventV3StaticMethod != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(onEventV3StaticMethod, null, new Object[]{str, jSONObject});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.CrashInfoUtil", "oev3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("upload error ");
                sb2.append(e);
                LogUtil.e("CrashInfoUtil", StringBuilderCache.release(sb2));
            }
        }
    }
}
