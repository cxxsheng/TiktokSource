package com.ss.android.ugc.aweme.common;

import X.C032N;
import X.C03B7;
import X.C03BC;
import X.C0H2B;
import X.C1067440dm7;
import X.C1068810doK;
import X.C19818512Zg;
import X.C234800oh;
import Y.ARunnableS165S0000000_42;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.lib.AppLogNewUtils;
import com.ss.android.ugc.aweme.lancet.refact.MobClickDebugInvoker;
import com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class MobClickHelper {
    public static ExecutorService mExecutorService;
    public static boolean sEnableSamplingOpt;
    public static Looper sMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    public static boolean sEnableMainThreadSampling = false;
    public static boolean sEnableAfterOnEvent = false;
    public static boolean sEnableBeforeOnEvent = false;
    public static List<String> sEventWhiteList = new ArrayList();

    public static void onEvent(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, Long.parseLong(str3), j, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void flush() {
        C0H2B.LJI().LJ(new ARunnableS165S0000000_42(0));
    }

    public static ExecutorService getExecutorService() {
        if (mExecutorService == null) {
            synchronized (MobClickHelper.class) {
                if (mExecutorService == null) {
                    ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
                    builderNewBuilder.LIZIZ = "EventUpload";
                    mExecutorService = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
                }
            }
        }
        return mExecutorService;
    }

    public static void setApplogDropEventBySamplingByMainThreadOpt(boolean z) {
        sEnableMainThreadSampling = z;
    }

    public static void setApplogDropEventBySamplingOpt(boolean z) {
        sEnableSamplingOpt = z;
    }

    public static void setEventWhiteList(String[] strArr) {
        sEventWhiteList = Arrays.asList(strArr);
    }

    public static boolean needDropEventBySampling(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return AppLog.isHitStickySamplingDrop(str);
    }

    public static boolean needDropEventBySamplingBefore(String str) {
        if (sEnableBeforeOnEvent && needDropEventBySamplingV1(str)) {
            return true;
        }
        return false;
    }

    public static boolean needDropEventBySamplingAfter(String str) {
        if (sEnableAfterOnEvent && needDropEventBySamplingV1(str) && !sEventWhiteList.contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean needDropEventBySamplingV1(String str) {
        if ((Looper.myLooper() == sMainLooper && !sEnableMainThreadSampling) || TextUtils.isEmpty(str)) {
            return false;
        }
        return AppLog.isHitStickySamplingDrop(str);
    }

    public static void updateSamplingStrategy(int i) {
        boolean z;
        boolean z2 = sEnableSamplingOpt;
        boolean z3 = false;
        if (z2 && i == 1) {
            z = true;
        } else {
            z = false;
        }
        sEnableAfterOnEvent = z;
        if (z2 && i == 2) {
            z3 = true;
        }
        sEnableBeforeOnEvent = z3;
    }

    public static void onEventV3(String str) {
        if (MobClickInvoker.createIMobClickInvokerbyMonsterPlugin(false).invokeAndInterceptOnEventV3(str)) {
            return;
        }
        try {
            AppLogNewUtils.onEventV3(str, new JSONObject());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3 empty");
        }
    }

    public static String getLogInfoFromMap(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder("{");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append(", ");
            }
            sb.append("}");
            return sb.toString();
        }
        return "";
    }

    public static void onEvent(MobClick mobClick) {
        if (!TextUtils.isEmpty(mobClick.getExtValueStr())) {
            onEvent(mobClick.getCategory(), mobClick.getEventName(), mobClick.getLabelName(), mobClick.getValue(), Long.parseLong(mobClick.getExtValueStr()), mobClick.getExtJson());
        } else {
            onEvent(mobClick.getCategory(), mobClick.getEventName(), mobClick.getLabelName(), mobClick.getValue(), mobClick.getExtValueLong(), mobClick.getExtJson());
        }
        mobClick.recycle();
    }

    public static void miscLog(String str, JSONObject jSONObject) {
        try {
            AppLog.recordMiscLog(AppContextManager.INSTANCE.getApplicationContext(), str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "mis4l", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEventV3Json(String str, JSONObject jSONObject) {
        try {
            AppLogNewUtils.onEventV3(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3j", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3Json");
        }
    }

    public static void onEventV3(String str, Bundle bundle) {
        if (MobClickInvoker.createIMobClickInvokerbyMonsterPlugin(false).invokeAndInterceptOnEventV3(str, bundle)) {
            return;
        }
        try {
            AppLogNewUtils.onEventV3Bundle(str, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3 bundle");
        }
    }

    public static void onEventV3(String str, JSONObject jSONObject) {
        if (MobClickInvoker.createIMobClickInvokerbyMonsterPlugin(false).invokeAndInterceptOnEventV3(str, jSONObject)) {
            return;
        }
        MobClickDebugInvoker.createIMobClickDebugInvokerbyMonsterPlugin(false).invokeDebugOnEvent(str, jSONObject);
        try {
            AppLogNewUtils.onEventV3(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3 json");
        }
    }

    public static void onEventV3(String str, Map<String, String> map) {
        if (MobClickInvoker.createIMobClickInvokerbyMonsterPlugin(false).invokeAndInterceptOnEventV3(str, map)) {
            return;
        }
        MobClickDebugInvoker.createIMobClickDebugInvokerbyMonsterPlugin(false).invokeDebugOnEvent(str, map);
        try {
            C19818512Zg.LIZ(str, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3 map");
        }
    }

    public static void onEventV3WithTrackSources(String str, JSONObject jSONObject, List<String> list) throws JSONException {
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C032N(list));
            onEventV3WithContext(str, jSONObject, arrayList);
            return;
        }
        onEventV3(str, jSONObject);
    }

    public static void onEventV3WithTrackSources(String str, Map<String, String> map, List<String> list) {
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C032N(list));
            onEventV3WithContext(str, map, arrayList);
            return;
        }
        onEventV3(str, map);
    }

    public static void onEventV3WithContext(String str, JSONObject jSONObject, List<ITrackContext> list) throws JSONException {
        if (list != null && list.size() != 0 && jSONObject != null) {
            try {
                C03B7 c03b7LIZ = C03BC.LIZ(str, null, list);
                if (c03b7LIZ != null) {
                    Map<String, Object> mapLIZJ = C1067440dm7.LIZJ(c03b7LIZ, new ArrayList());
                    if (C234800oh.LIZ()) {
                        for (Map.Entry entry : ((LinkedHashMap) mapLIZJ).entrySet()) {
                            jSONObject.put((String) entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    } else {
                        boolean zLIZJ = C1068810doK.LIZJ(mapLIZJ);
                        for (Map.Entry entry2 : ((LinkedHashMap) mapLIZJ).entrySet()) {
                            if (!jSONObject.has((String) entry2.getKey()) || C1068810doK.LIZIZ((String) entry2.getKey()) || zLIZJ) {
                                jSONObject.put((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                            if (TextUtils.isEmpty(jSONObject.get((String) entry2.getKey()).toString()) && C1068810doK.LIZ((String) entry2.getKey())) {
                                jSONObject.put((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                        }
                    }
                }
                onEventV3(str, jSONObject);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3wcon5", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3 trackNode");
                return;
            }
        }
        onEventV3(str, jSONObject);
    }

    public static void onEventV3WithContext(String str, Map<String, String> map, List<ITrackContext> list) {
        if (list != null && list.size() != 0) {
            try {
                C03B7 c03b7LIZ = C03BC.LIZ(str, null, list);
                if (c03b7LIZ != null) {
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    Map<String, Object> mapLIZJ = C1067440dm7.LIZJ(c03b7LIZ, new ArrayList());
                    if (C234800oh.LIZ()) {
                        for (Map.Entry entry : ((LinkedHashMap) mapLIZJ).entrySet()) {
                            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    } else {
                        boolean zLIZJ = C1068810doK.LIZJ(mapLIZJ);
                        for (Map.Entry entry2 : ((LinkedHashMap) mapLIZJ).entrySet()) {
                            if (!map.containsKey(entry2.getKey()) || C1068810doK.LIZIZ((String) entry2.getKey()) || zLIZJ) {
                                map.put((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                            if (TextUtils.isEmpty(map.get(entry2.getKey())) && C1068810doK.LIZ((String) entry2.getKey())) {
                                map.put((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                        }
                    }
                }
                onEventV3(str, map);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oev3wcon5", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "MobClickHelper.onEventV3 trackNode");
                return;
            }
        }
        onEventV3(str, map);
    }

    public static void onEvent(Context context, String str, String str2, String str3, String str4) {
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, Long.parseLong(str3), Long.parseLong(str4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j) {
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, Long.parseLong(str3), j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2) {
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, j, j2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onEvent(Context context, String str, String str2, String str3, String str4, long j) {
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, str3, Long.parseLong(str4), j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onEvent(Context context, String str, String str2, String str3, String str4, JSONObject jSONObject) {
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, Long.parseLong(str3), Long.parseLong(str4), jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onEvent(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
        if (MobClickInvoker.createIMobClickInvokerbyMonsterPlugin(false).invokeAndInterceptOnEvent(str, str2, str3, str4, j, jSONObject)) {
            return;
        }
        try {
            C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, str3, Long.parseLong(str4), j, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob1", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
