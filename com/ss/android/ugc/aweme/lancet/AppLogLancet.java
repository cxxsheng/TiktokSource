package com.ss.android.ugc.aweme.lancet;

import X.C0I8S;
import X.C1237220iBx;
import X.C1257250iiG;
import X.C1257280iiJ;
import X.C1275380jBV;
import X.C19944712u2;
import X.C209900kg;
import X.C21658919iq;
import X.C21686319nG;
import X.C769002sf;
import X.C8316036p;
import X.InterfaceC21649519hK;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.service.INetTransDetectService;
import com.bytedance.timon.network.trans.detect.service.NetTransDetectServiceImpl;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.GetServerDidOptAB;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskOptAB;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.AppLogInterceptorV1AB;
import com.ss.android.ugc.aweme.experiment.LogInterceptor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import me.ele.lancet.base.Origin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class AppLogLancet {
    public static final Set<String> V1_SET;
    public static final Set<String> V3_SET;
    public static volatile boolean hadInit;
    public static INetTransDetectService iNetTransDetectService;
    public static ConcurrentHashSet<String> sHasReported;
    public static volatile Thread sMainThread;
    public static String sServerDid;

    public static boolean isMainThread() {
        if (sMainThread == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    /* loaded from: classes37.dex */
    public static final class WrappedMiscLogRunnable implements Runnable {
        public static InterfaceC21649519hK sAppLogApi;
        public CallbackRunnable _d_p;
        public final Context context;
        public final String log_type;
        public final JSONObject obj;

        @Override // java.lang.Runnable
        public void run() throws NoSuchFieldException, SecurityException {
            if (sAppLogApi == null) {
                try {
                    Field declaredField = AppLog.class.getDeclaredField("sAppLogApi");
                    declaredField.setAccessible(true);
                    sAppLogApi = (InterfaceC21649519hK) declaredField.get(null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.app80", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            InterfaceC21649519hK interfaceC21649519hK = sAppLogApi;
            if (interfaceC21649519hK != null) {
                interfaceC21649519hK.LJJIJLIJ(this.log_type, this.obj);
            }
        }

        public WrappedMiscLogRunnable(Context context, String str, JSONObject jSONObject) {
            this.context = context;
            this.log_type = str;
            this.obj = jSONObject;
        }
    }

    public static String getDeviceId() {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        if (TextUtils.isEmpty(sServerDid) || !GetServerDidOptAB.LIZ()) {
            sServerDid = (String) Origin.call();
        }
        return sServerDid;
    }

    public static String getDid() {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        if (TextUtils.isEmpty(sServerDid) || !GetServerDidOptAB.LIZ()) {
            sServerDid = (String) Origin.call();
        }
        return sServerDid;
    }

    public static String getInstallId() {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("install_id", "");
        }
        return (String) Origin.call();
    }

    public static String getServerDeviceId() {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        return (String) Origin.call();
    }

    static {
        INetTransDetectService iNetTransDetectServiceLIZJ;
        HashSet hashSet = new HashSet();
        V1_SET = hashSet;
        HashSet hashSet2 = new HashSet();
        V3_SET = hashSet2;
        sServerDid = "";
        hashSet.add("video_play");
        hashSet.add("play_time");
        hashSet.add("like");
        hashSet.add("follow");
        hashSet.add(UGCMonitor.EVENT_COMMENT);
        hashSet.add("share_video");
        hashSet.add("head");
        hashSet.add("name");
        hashSet.add("slide_left");
        hashSet.add("challenge_click");
        hashSet.add("song_cover");
        hashSet.add("shoot");
        hashSet2.add("video_play");
        hashSet2.add("video_play_finish");
        hashSet2.add("play_time");
        hashSet2.add("like");
        hashSet2.add("follow");
        hashSet2.add("post_comment");
        hashSet2.add("share_video");
        hashSet2.add("enter_personal_detail");
        hashSet2.add("enter_tag_detail");
        hashSet2.add("enter_challenge_detail");
        hashSet2.add("shoot");
        hashSet2.add("enter_music_detail");
        hadInit = false;
        sMainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        sHasReported = new ConcurrentHashSet<>();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetTransDetectService.class, false);
        if (serviceFromMap != null) {
            iNetTransDetectServiceLIZJ = (INetTransDetectService) serviceFromMap;
        } else {
            iNetTransDetectServiceLIZJ = NetTransDetectServiceImpl.LIZJ();
        }
        iNetTransDetectService = iNetTransDetectServiceLIZJ;
    }

    public static boolean hasReported(String str) {
        ConcurrentHashSet<String> concurrentHashSet = sHasReported;
        if (concurrentHashSet != null && concurrentHashSet.contains(str)) {
            return true;
        }
        sHasReported.add(str);
        return false;
    }

    public static void getSSIDs(Map<String, String> map) {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0);
            String string = sharedPreferences.getString("device_id", "");
            if (!TextUtils.isEmpty(string)) {
                map.put("device_id", string);
            }
            String string2 = sharedPreferences.getString("install_id", "");
            if (!TextUtils.isEmpty(string2)) {
                map.put("install_id", string2);
            }
            String string3 = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZIZ(), 0).getString("openudid", null);
            if (!TextUtils.isEmpty(string3)) {
                map.put("openudid", string3);
            }
        }
        Origin.callVoid();
    }

    public void getSSIDs2(Map<String, String> map) {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0);
            String string = sharedPreferences.getString("device_id", "");
            if (!TextUtils.isEmpty(string)) {
                map.put("device_id", string);
            }
            String string2 = sharedPreferences.getString("install_id", "");
            if (!TextUtils.isEmpty(string2)) {
                map.put("install_id", string2);
            }
            String string3 = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZIZ(), 0).getString("openudid", null);
            if (!TextUtils.isEmpty(string3)) {
                map.put("openudid", string3);
            }
        }
        Origin.callVoid();
    }

    public static void init(Context context, C21658919iq c21658919iq) {
        Origin.callVoid();
        hadInit = true;
    }

    public static void onEventV3(String str, JSONObject jSONObject) {
        handleLaunchLog(str, jSONObject, null);
        Origin.callVoid();
    }

    public static void onEventV3Bundle(String str, Bundle bundle) {
        handleLaunchLog(str, null, bundle);
        Origin.callVoid();
    }

    public static boolean shouldInterceptAndReport(String str, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (jSONObject == null) {
            return false;
        }
        if (isMainThread()) {
            if (C1257280iiJ.LIZIZ == null) {
                z2 = false;
            } else {
                z2 = C1257280iiJ.LIZIZ.LIZ;
            }
            if (C1257250iiG.LIZIZ != null) {
                z3 = C1257250iiG.LIZIZ.LIZ;
            }
            return shouldInterceptAndReportInner(str, jSONObject, z2, z3);
        }
        if (C1257280iiJ.LIZIZ == null) {
            z = false;
        } else {
            z = C1257280iiJ.LIZIZ.LIZIZ;
        }
        if (C1257250iiG.LIZIZ != null) {
            z3 = C1257250iiG.LIZIZ.LIZIZ;
        }
        return shouldInterceptAndReportInner(str, jSONObject, z, z3);
    }

    public static void init(Context context, boolean z, boolean z2) {
        Origin.callVoid();
        hadInit = true;
    }

    public static void recordMiscLog(Context context, String str, JSONObject jSONObject) {
        if (ScrollBgTaskOptAB.LIZ() && C209900kg.LIZ && C21686319nG.LIZJ().LIZJ) {
            C21686319nG.LIZJ().LIZIZ(new WrappedMiscLogRunnable(context, str, jSONObject));
        } else {
            Origin.callVoid();
        }
    }

    public static int getJSONObjectLength(JSONObject jSONObject, int i, int i2) throws JSONException {
        Object obj;
        Object obj2;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                obj = jSONObject.get(itKeys.next());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.app76", "getJSONObjectLength", "org/json/JSONException", ProfileManager.VERSION);
                obj = null;
            }
            if ((obj instanceof String) && (i = i + ((String) obj).length()) > i2) {
                return i;
            }
            if (obj instanceof JSONObject) {
                i = getJSONObjectLength((JSONObject) obj, i, i2);
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    try {
                        obj2 = jSONArray.get(i3);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.app76", "getJSONObjectLength", "org/json/JSONException", ProfileManager.VERSION);
                        obj2 = null;
                    }
                    if ((obj2 instanceof JSONObject) && (i = getJSONObjectLength((JSONObject) obj2, i, i2)) > i2) {
                        return i;
                    }
                    if ((obj2 instanceof String) && (i = i + ((String) obj2).length()) > i2) {
                        return i;
                    }
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void handleLaunchLog(java.lang.String r6, org.json.JSONObject r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.AppLogLancet.handleLaunchLog(java.lang.String, org.json.JSONObject, android.os.Bundle):void");
    }

    public static boolean shouldInterceptAndReportInner(String str, JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
        int jSONObjectLength;
        int i;
        int iLIZ;
        int iLIZ2 = -1;
        if (z) {
            if (hasReported(str)) {
                return false;
            }
            if (C1257280iiJ.LIZIZ == null) {
                i = -1;
            } else {
                i = C1257280iiJ.LIZIZ.LIZJ;
            }
            int i2 = i * 1024;
            if (C1257250iiG.LIZIZ != null && C1257250iiG.LIZIZ.LIZJ != null && C1257250iiG.LIZIZ.LIZJ.containsKey(str)) {
                iLIZ = C1257250iiG.LIZ(str) * 1024;
                if (iLIZ > 0) {
                    iLIZ2 = getJSONObjectLength(jSONObject, 0, iLIZ);
                }
            } else if (i2 > 0) {
                iLIZ2 = getJSONObjectLength(jSONObject, 0, i2);
                iLIZ = -1;
            } else {
                iLIZ = -1;
            }
            if (iLIZ2 > i2) {
                Throwable th = new Throwable("AppLogLargeObjectOpt");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Large AppLog JSONObject detected. Tag: ");
                sb.append(str);
                sb.append(", Threshold:");
                sb.append(i2);
                sb.append(", Size >= ");
                sb.append(iLIZ2);
                Ensure.ensureNotReachHereWithLogType("AppLogLargeObjectOpt", th, StringBuilderCache.release(sb));
            }
            iLIZ2 = iLIZ;
        }
        if (!z2 || C1257250iiG.LIZIZ == null || C1257250iiG.LIZIZ.LIZJ == null || !C1257250iiG.LIZIZ.LIZJ.containsKey(str) || ((iLIZ2 < 0 && (iLIZ2 = C1257250iiG.LIZ(str) * 1024) < 0) || (jSONObjectLength = getJSONObjectLength(jSONObject, 0, iLIZ2)) < 0 || jSONObjectLength <= iLIZ2)) {
            return false;
        }
        return true;
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        IAwemeHotsoonService iAwemeHotsoonService;
        if (str2 != null && jSONObject != null) {
            iNetTransDetectService.LIZ(str2, jSONObject);
        }
        if ("event_v1".equalsIgnoreCase(str) && str2 != null) {
            if (V1_SET.contains(str2)) {
                return;
            }
            try {
                if (AppLogInterceptorV1AB.LIZ(str2)) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptor v1. Name：");
                sb.append(str2);
                Ensure.ensureNotReachHere(th, StringBuilderCache.release(sb));
            }
        }
        if ("event_v3".equalsIgnoreCase(str) && jSONObject != null && jSONObject.has("_staging_flag")) {
            jSONObject.remove("_staging_flag");
        }
        ServiceManager.get().getService(LocalTestApi.class);
        C19944712u2.onAppLogEvent(str2, jSONObject, str);
        try {
            SmartClientManager.INSTANCE.onAppLogEvent(str2, jSONObject);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Applog_onEvent_unexpected_error. Name：");
            sb2.append(str2);
            Ensure.ensureNotReachHere(th2, StringBuilderCache.release(sb2));
        }
        TimingManagerServiceImpl.LJI().LIZJ(str2, jSONObject);
        C769002sf.LIZIZ.onAppLogEvent(str2, jSONObject);
        try {
            SearchBcmServiceDelegate.LIZJ().LIZ(str2, jSONObject);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Applog_onEvent_unexpected_error. Name：");
            sb3.append(str2);
            Ensure.ensureNotReachHere(th3, StringBuilderCache.release(sb3));
        }
        if (AppContextManager.INSTANCE.isLegou()) {
            try {
                ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
                if (iLegouBizServiceLJJIJLIJ != null) {
                    iLegouBizServiceLJJIJLIJ.LJIIJJI(str2);
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("legou Applog_onEvent_unexpected_error. Name：");
                sb4.append(str2);
                Ensure.ensureNotReachHere(th4, StringBuilderCache.release(sb4));
            }
        }
        try {
            RouteMonitor.LJJJJLL().LJ(str2, jSONObject);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Applog_RouteMonitorgitp_onEventReport_unexpected_error. Name：");
            sb5.append(str2);
            Ensure.ensureNotReachHere(th5, StringBuilderCache.release(sb5));
        }
        if (AppContextManager.INSTANCE.isHotsoon() && (iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)) != null) {
            try {
                iAwemeHotsoonService.onAppEvent(str2, jSONObject);
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (AppContextManager.INSTANCE.isJingXuan()) {
            try {
                IAwemeJingxuanService iAwemeJingxuanService = (IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class);
                if (iAwemeJingxuanService != null) {
                    iAwemeJingxuanService.onEvent(str2, jSONObject);
                }
            } catch (Throwable th7) {
                CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            C8316036p.LIZ.onEvent(str2, jSONObject);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("sequence_applog_onEvent_unexpected_error. Name：");
            sb6.append(str2);
            Ensure.ensureNotReachHere(th8, StringBuilderCache.release(sb6));
        }
        try {
            SecurityServiceImpl.LJIIIIZZ().LIZJ();
            C1237220iBx.LIZ.LIZJ(str2, jSONObject);
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.la.app76", "oe", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (LogInterceptor.LIZ(str2, jSONObject) || shouldInterceptAndReport(str2, jSONObject) || MobClickHelper.needDropEventBySamplingAfter(str2)) {
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (btmSDK.delayEventHook() && btmSDK.onEventHook(context, str, str2, str3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z), jSONObject, true)) {
            return;
        }
        try {
            if (C1275380jBV.LIZ) {
                ((IMobVisualService) ServiceManager.get().getService(IMobVisualService.class)).copyExtJsonAndRemoveStackTrace(jSONObject);
            }
            Origin.callVoid();
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.app76", "oe", "java/lang/Error", ProfileManager.VERSION);
            if (e instanceof StackOverflowError) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Applog_onEvent_unexpected_error. Name：");
                sb7.append(str2);
                Ensure.ensureNotReachHere(e, StringBuilderCache.release(sb7));
                return;
            }
            throw e;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.app76", "oe", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("Origin_onEvent_Exception. Name：");
            sb8.append(str2);
            Ensure.ensureNotReachHere(e2, StringBuilderCache.release(sb8));
        }
    }
}
