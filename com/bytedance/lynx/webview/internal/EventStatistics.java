package com.bytedance.lynx.webview.internal;

import O.O;
import X.C0JYK;
import X.C21701719pk;
import X.C21704119q8;
import X.C21704419qB;
import X.C439990H7a;
import X.InterfaceC21695019of;
import android.os.Build;
import android.os.Process;
import android.os.Trace;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class EventStatistics {
    public static int LIZ;
    public static LinkedList<Map<String, Object>> LIZLLL;
    public static final JSONObject LIZIZ = new JSONObject();
    public static boolean LIZJ = false;
    public static final Set<Integer> LJ = new HashSet<Integer>() { // from class: com.bytedance.lynx.webview.internal.EventStatistics.1
        {
            add(Integer.valueOf(EventType.LOAD_ENSURE_FACTORYPROVIDER_CREATED.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_HOOK_BEFORE_SYSTEM.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_INIT.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_HOOK.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_ENSURE.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_START_IMPL.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_SYNC_PROCESS.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_CREATE_PROVIDER.getEventCode()));
            add(Integer.valueOf(EventType.LOAD_TRACE_EVENT_CALLBACK.getEventCode()));
        }
    };
    public static final Set<Integer> LJFF = new HashSet<Integer>() { // from class: com.bytedance.lynx.webview.internal.EventStatistics.2
        {
            add(Integer.valueOf(EventType.WEBVIEW_TYPE.getEventCode()));
            add(Integer.valueOf(EventType.CRASH_TOO_MANNY.getEventCode()));
            add(Integer.valueOf(EventType.LOADED_SO_VERSION.getEventCode()));
            add(Integer.valueOf(EventType.LOADED_SO_VERSION_EX.getEventCode()));
            add(Integer.valueOf(EventType.SETTINGS_SO_VERSION_EX.getEventCode()));
            add(Integer.valueOf(EventType.LOADED_SDK_VERSION_AND_SO_VERSION.getEventCode()));
        }
    };
    public static InterfaceC21695019of LJI = new InterfaceC21695019of() { // from class: X.19og
        @Override // X.InterfaceC21695019of
        public void onCommonEvent(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        }

        @Override // X.InterfaceC21695019of
        public void onCrucialEvent(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        }
    };
    public static C0JYK LJII = new C0JYK() { // from class: X.0JYL
        @Override // X.C0JYK
        public final void LIZ(String str, Map<String, Object> map, Map<String, Object> map2) {
        }
    };
    public static final ConcurrentHashMap LJIIIIZZ = new ConcurrentHashMap();

    public static void LIZIZ(Map<String, Object> map) {
        int webViewCount;
        TTWebContext.getInstance().getClass();
        map.put("loadso", TTWebContext.LJIIJJI(false));
        map.put("sdk_aar_version", C21704419qB.LIZ);
        map.put("pid", Integer.valueOf(Process.myPid()));
        map.put("processname", C439990H7a.LIZ(TTWebContext.getInstance().LIZ));
        C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
        if (c21701719pk != null) {
            webViewCount = c21701719pk.getWebViewCount();
        } else {
            webViewCount = 0;
        }
        map.put("webview_count", Integer.valueOf(webViewCount));
        map.put("app_start_times", Integer.valueOf(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getInt("start_time", 0)));
        map.put("app_start_times_by_version", Integer.valueOf(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getInt("start_time_by_version", 0)));
        map.put("os_api", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("os_version", Build.VERSION.RELEASE);
        map.put("sdk_scc_version", 24);
        map.put("kernel_scc_version", Integer.valueOf(TTWebContext.getInstance().LJIIJ()));
        map.putAll(LJIIIIZZ);
        try {
            map.put("app_host_abi", TTWebContext.LJII());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.EventStatistics", "addCommonMsg", "java/lang/Throwable", ProfileManager.VERSION);
            map.put("app_host_abi", "empty");
        }
    }

    public static void LIZ(Object obj, String str) {
        LJIIIIZZ.put(str, obj);
    }

    public static void LJFF(final int i, final JSONObject jSONObject) {
        TTWebContext.LJJII(new Runnable() { // from class: X.19oe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Iterator<String> itKeys;
                Trace.beginSection("sendCommonEvent");
                int i2 = i;
                JSONObject jSONObject2 = jSONObject;
                if (((HashSet) EventStatistics.LJ).contains(Integer.valueOf(i2))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Event filtered: [");
                    sb.append(i2);
                    sb.append("] = ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    C21704119q8.LIZLLL(StringBuilderCache.release(sb));
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        EventStatistics.LIZ++;
                        int iMyPid = Process.myPid();
                        HashMap map = new HashMap();
                        EventStatistics.LIZIZ(map);
                        EventStatistics.LIZJ(i2, map);
                        JSONObject jSONObject4 = EventStatistics.LIZIZ;
                        try {
                            JSONObject jSONObject5 = new JSONObject(map);
                            if (jSONObject4 != null && (itKeys = jSONObject4.keys()) != null) {
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    if (!jSONObject5.has(next)) {
                                        jSONObject5.put(next, jSONObject4.opt(next));
                                    }
                                }
                            }
                            jSONObject3 = jSONObject5;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.EventStatistics", "merjob", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject3 = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(iMyPid);
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb2.append(EventStatistics.LIZ);
                        jSONObject3.put("logindex", StringBuilderCache.release(sb2));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.EventStatistics", "sendCommonEventOnHandlerThread", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("sendCommonEvent:");
                        sb3.append(e2.toString());
                        C21695619ol.LIZ(StringBuilderCache.release(sb3));
                    }
                    if (((HashSet) EventStatistics.LJFF).contains(Integer.valueOf(i2))) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("sendImportEvent [");
                        sb4.append(i2);
                        sb4.append("] ");
                        sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        C21704119q8.LIZLLL(StringBuilderCache.release(sb4));
                        EventStatistics.LJI.onCrucialEvent(i2, jSONObject2, jSONObject3);
                    } else {
                        C21704119q8.LIZLLL("sendCommonEvent [" + i2 + "] = " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        EventStatistics.LJI.onCommonEvent(i2, jSONObject2, jSONObject3);
                    }
                }
                Trace.endSection();
            }
        });
    }

    public static void LJ(EventType eventType, Object obj) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(eventType.getEventName(), obj);
            LJFF(eventType.getEventCode(), jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.EventStatistics", "sendCategoryEvent", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(int i, Map<String, Object> map) {
        try {
            if (i == EventType.LOAD_WEBVIEW_CREATEWEBVIEW_TIME.getEventCode()) {
                TTWebContext.getInstance().LJIIIIZZ.set(true);
                long jCurrentTimeMillis = System.currentTimeMillis() - TTWebContext.getInstance().LJIIIZ;
                ((HashMap) map).put("timedelta_of_first_webview", Long.valueOf(jCurrentTimeMillis));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("First webview instance created until: ");
                sb.append(jCurrentTimeMillis);
                C21704119q8.LIZLLL(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.EventStatistics", "addMsgForEvent", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error happened: ");
            sb2.append(th);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
        }
    }

    public static void LJI(final EventType eventType, final String str, final boolean z) {
        TTWebContext.LJJII(new Runnable() { // from class: X.19pT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    EventType eventType2 = eventType;
                    EventType eventType3 = EventType.SO_UPDATE_SUCCESS;
                    if (eventType2 == eventType3) {
                        EventStatistics.LJ(eventType3, str);
                        TTWebContext.getInstance().getSdkSharedPrefs().LJIL(str, false);
                        return;
                    }
                    EventType eventType4 = EventType.SO_UPDATE_FAILED;
                    if (eventType2 == eventType4) {
                        jSONObject.put(eventType4.getEventName(), str);
                        jSONObject.put(EventType.DOWNLOAD_RESULT.getEventName(), C21700119pU.LIZJ());
                        jSONObject.put(EventType.DOWNLOAD_PROCESS.getEventName(), "");
                        jSONObject.put(EventType.DOWNLOAD_FINISH_STATUS.getEventName(), z);
                        EventStatistics.LJFF(eventType4.getEventCode(), jSONObject);
                        return;
                    }
                    EventType eventType5 = EventType.LOAD_RESULT;
                    if (eventType2 == eventType5) {
                        StringBuffer stringBuffer = C21700119pU.LIZ;
                        String string = stringBuffer.toString();
                        stringBuffer.setLength(0);
                        TTWebContext.getInstance().getSdkSharedPrefs().LJIJJ(string);
                        String strLIZLLL = C21700119pU.LIZLLL(string);
                        jSONObject.put(eventType5.getEventName(), strLIZLLL);
                        jSONObject.put(EventType.LOAD_PROCESS.getEventName(), string);
                        jSONObject.put(EventType.DOWNLOAD_FINISH_STATUS.getEventName(), z);
                        jSONObject.put("config_url", TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getString("config_url", null));
                        EventStatistics.LJFF(eventType5.getEventCode(), jSONObject);
                        C21704019q7.LIZLLL(O.C("[Load] Load Result:", strLIZLLL));
                        return;
                    }
                    EventType eventType6 = EventType.SO_UPDATE_NEED;
                    if (eventType2 == eventType6) {
                        TTWebContext.getInstance().getSdkSharedPrefs().LJIL(str, true);
                        jSONObject.put(eventType6.getEventName(), str);
                        jSONObject.put(EventType.DOWNLOAD_RESULT.getEventName(), C21700119pU.LIZJ());
                        jSONObject.put(EventType.DOWNLOAD_PROCESS.getEventName(), "");
                        EventStatistics.LJFF(eventType6.getEventCode(), jSONObject);
                        return;
                    }
                    EventType eventType7 = EventType.DOWNLOAD_RESULT;
                    if (eventType2 == eventType7) {
                        jSONObject.put(eventType7.getEventName(), C21700119pU.LIZJ());
                        jSONObject.put(EventType.DOWNLOAD_PROCESS.getEventName(), "");
                        jSONObject.put(EventType.DOWNLOAD_FINISH_STATUS.getEventName(), z);
                        EventStatistics.LJFF(eventType7.getEventCode(), jSONObject);
                        return;
                    }
                    if (eventType2 != EventType.DOWNLOAD_STATUS_FAILED && eventType2 != EventType.DOWNLOAD_STATUS_END) {
                        if (eventType2 == EventType.DOWNLOAD_STATUS_START || eventType2 == EventType.DOWNLOAD_PROHIBITED_BY_MEMORY_LIMIT) {
                            EventStatistics.LJ(eventType2, str);
                            return;
                        }
                        return;
                    }
                    StringBuffer stringBuffer2 = C21700119pU.LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("download_seg_list", "");
                    EventStatistics.LJFF(eventType.getEventCode(), jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.EventStatistics$5", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    C21695619ol.LIZ(O.C("sendCommonEvent:", e.toString()));
                }
            }
        });
    }

    public static void LIZLLL(String str, Map<String, Object> map, Map<String, Object> map2) {
        if (LIZJ && "ttwebview_scc".equals(str)) {
            if (LIZLLL == null) {
                LIZLLL = new LinkedList<>();
            }
            LIZLLL.add(map);
            if (LIZLLL.size() > 10) {
                LIZLLL.removeFirst();
            }
        }
        LIZIZ(map);
        LJII.LIZ(str, map, map2);
    }
}
