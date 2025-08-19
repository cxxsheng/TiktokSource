package com.bytedance.lynx.webview.glue.sdk111;

import X.C1277800jFP;
import X.C1653410t1E;
import X.C21704119q8;
import X.C21704219q9;
import X.C439990H7a;
import X.InterfaceC21699519pO;
import X.RunnableC21696619ov;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.internal.AppInfo;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.LibraryLoader;
import com.bytedance.lynx.webview.internal.LogExCallback;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.util.flipped.ModifiedFlipped;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.PlayFlowLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public abstract class IGlueToSdk111 {
    public static boolean getAppInfoValid() {
        boolean z = Setting.LJIIIZ;
        return false;
    }

    public static Handler getUIHandler() {
        return TTWebContext.LJIILL;
    }

    public static Context getApplicationContext() {
        return TTWebContext.getInstance().LIZ;
    }

    public static Context getResourcesContext() {
        return getApplicationContext();
    }

    public static String getLoadSoVersionCode() {
        TTWebContext.getInstance().getClass();
        return TTWebContext.LJIIJJI(true);
    }

    public static String getSoDirectory() {
        return TTWebContext.getInstance().LIZIZ.LJIIJ;
    }

    public static Set<String> getTagList() {
        HashSet hashSet;
        synchronized (C1653410t1E.class) {
            hashSet = new HashSet();
            Iterator<Map.Entry<Object, String>> it = C1653410t1E.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getValue());
            }
        }
        return hashSet;
    }

    public static void setHasLoadLibrary() {
        AtomicBoolean atomicBoolean;
        try {
            try {
                atomicBoolean = TTWebContext.LJIILLIIL;
                if (atomicBoolean.compareAndSet(false, true)) {
                    boolean z = Setting.LJIIIZ;
                    TTWebContext.LJJII(new RunnableC21696619ov());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebContext", "setHasLoadLibrary", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("Setting failed to notify native.");
                atomicBoolean = TTWebContext.LJIILLIIL;
            }
            atomicBoolean.set(true);
        } catch (Throwable th) {
            TTWebContext.LJIILLIIL.set(true);
            throw th;
        }
    }

    public static Map<String, String> getAppInfoData() {
        String strSubstring;
        String strValueOf;
        InterfaceC21699519pO interfaceC21699519pOLJ = TTWebContext.LJ();
        if (interfaceC21699519pOLJ == null) {
            return null;
        }
        HashMap map = new HashMap();
        interfaceC21699519pOLJ.getClass();
        AppInfo appInfo = new AppInfo();
        appInfo.setIId(AppLog.getInstallId());
        appInfo.setDeviceId(AppLog.getServerDeviceId());
        appInfo.setUserId(AppLog.getUserId());
        appInfo.setAppId(String.valueOf(AppLog.getAppId()));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        appInfo.setAppName(appContextManager.getAppName());
        appInfo.setChannel(appContextManager.getChannel());
        appInfo.setVersionCode(String.valueOf(appContextManager.getBussinessVersionCode()));
        appInfo.setVersionName(appContextManager.getBussinessVersionName());
        appInfo.setUpdateVersionCode(String.valueOf(appContextManager.getUpdateVersionCode()));
        appInfo.setManifestVersionCode(String.valueOf(appContextManager.getVersionCode()));
        appInfo.setAbVersion(null);
        appInfo.setAbClient(null);
        appInfo.setAbFlag(String.valueOf(0));
        appInfo.setAbFeature(null);
        appInfo.setUUID("");
        HashMap map2 = new HashMap();
        AppLog.getSSIDs(map2);
        String str = (String) map2.get("openudid");
        if (StringUtils.isEmpty(str)) {
            str = "";
        }
        appInfo.setOpenUdid(str);
        appInfo.setSSmix("a");
        appInfo.setRticket(String.valueOf(System.currentTimeMillis()));
        appInfo.setNetAccessType(NetworkUtils.getNetworkAccessType(appContextManager.getApplicationContext()));
        appInfo.setCityName("");
        appInfo.setDeviceType(Build.MODEL);
        appInfo.setDeviceBrand(Build.BRAND);
        appInfo.setDevicePlatform("android");
        appInfo.setAbi(Build.SUPPORTED_ABIS[0]);
        appInfo.setOSApi(String.valueOf(Build.VERSION.SDK_INT));
        try {
            strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttw.ttw8", "gosve", "java/lang/Exception", ProfileManager.VERSION);
            strSubstring = "";
        }
        appInfo.setOSVersion(strSubstring);
        appInfo.setLanguage(Locale.getDefault().getLanguage());
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        int dpi = UIUtils.getDpi(appContextManager2.getApplicationContext());
        if (dpi <= 0) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(dpi);
        }
        appInfo.setDPI(strValueOf);
        String screenResolution = UIUtils.getScreenResolution(appContextManager2.getApplicationContext());
        if (StringUtils.isEmpty(screenResolution)) {
            screenResolution = "";
        }
        appInfo.setResolution(screenResolution);
        appInfo.setStoreIdc("");
        appInfo.setRegion("");
        appInfo.setSysRegion("");
        appInfo.setCarrierRegion("");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] strArr = {"tnc3-bjlgy.zijieapi.com", "tnc3-alisc1.zijieapi.com", "tnc3-aliec2.zijieapi.com"};
        linkedHashMap.put("first", strArr[0]);
        linkedHashMap.put("second", strArr[1]);
        linkedHashMap.put("third", strArr[2]);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("ib.snssdk.com", "ib");
        linkedHashMap2.put("security.snssdk.com", "si");
        linkedHashMap2.put("isub.snssdk.com", "isub");
        linkedHashMap2.put("ichannel.snssdk.com", "ichannel");
        linkedHashMap2.put("log.snssdk.com", "log");
        linkedHashMap2.put("mon.snssdk.com", "mon");
        if (!linkedHashMap2.isEmpty()) {
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (entry != null) {
                    linkedHashMap.put(entry.getValue(), entry.getKey());
                }
            }
        }
        if (!linkedHashMap.isEmpty()) {
            appInfo.setHostFirst((String) linkedHashMap.get("first"));
            appInfo.setHostSecond((String) linkedHashMap.get("second"));
            appInfo.setHostThird((String) linkedHashMap.get("third"));
            appInfo.setDomainBase((String) linkedHashMap.get("ib"));
            appInfo.setDomainChannel((String) linkedHashMap.get("ichannel"));
            appInfo.setDomainLog((String) linkedHashMap.get("log"));
            appInfo.setDomainMon((String) linkedHashMap.get("mon"));
            appInfo.setDomainSec((String) linkedHashMap.get("si"));
            appInfo.setDomainSub((String) linkedHashMap.get("isub"));
        }
        if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            appInfo.setIsMainProcess(ProfileManager.VERSION);
        }
        map.put("IId", appInfo.getIId());
        map.put("UserId", appInfo.getUserId());
        map.put("AppId", appInfo.getAppId());
        map.put("OSApi", appInfo.getOSApi());
        map.put("AbFlag", appInfo.getAbFlag());
        map.put("IId", appInfo.getIId());
        map.put("UserId", appInfo.getUserId());
        map.put("AppId", appInfo.getAppId());
        map.put("OSApi", appInfo.getOSApi());
        map.put("AbFlag", appInfo.getAbFlag());
        map.put("OpenVersion", appInfo.getOpenVersion());
        map.put("DeviceId", appInfo.getDeviceId());
        map.put("NetAccessType", appInfo.getNetAccessType());
        map.put("VersionCode", appInfo.getVersionCode());
        map.put("DeviceType", appInfo.getDeviceType());
        map.put("AppName", appInfo.getAppName());
        map.put("Channel", appInfo.getChannel());
        map.put("CityName", appInfo.getCityName());
        map.put("LiveSdkVersion", appInfo.getLiveSdkVersion());
        map.put("OSVersion", appInfo.getOSVersion());
        map.put("DevicePlatform", appInfo.getDevicePlatform());
        map.put("UUID", appInfo.getUUID());
        map.put("OpenUdid", appInfo.getOpenUdid());
        map.put("Resolution", appInfo.getResolution());
        map.put("AbVersion", appInfo.getAbVersion());
        map.put("AbClient", appInfo.getAbClient());
        map.put("AbFeature", appInfo.getAbFeature());
        map.put("DeviceBrand", appInfo.getDeviceBrand());
        map.put("Language", appInfo.getLanguage());
        map.put("VersionName", appInfo.getVersionName());
        map.put("SSmix", appInfo.getSSmix());
        map.put("UpdateVersionCode", appInfo.getUpdateVersionCode());
        map.put("ManifestVersionCode", appInfo.getManifestVersionCode());
        map.put("DPI", appInfo.getDPI());
        map.put("Rticket", appInfo.getRticket());
        map.put("Abi", appInfo.getAbi());
        map.put("HostFirst", appInfo.getHostFirst());
        map.put("HostSecond", appInfo.getHostSecond());
        map.put("HostThird", appInfo.getHostThird());
        map.put("DomainBase", appInfo.getDomainBase());
        map.put("DomainLog", appInfo.getDomainLog());
        map.put("DomainSub", appInfo.getDomainSub());
        map.put("DomainChannel", appInfo.getDomainChannel());
        map.put("DomainMon", appInfo.getDomainMon());
        map.put("DomainSec", appInfo.getDomainSec());
        map.put("IsMainProcess", appInfo.getIsMainProcess());
        map.put("StoreIdc", appInfo.getStoreIdc());
        map.put("Region", appInfo.getRegion());
        map.put("SysRegion", appInfo.getSysRegion());
        map.put("CarrierRegion", appInfo.getCarrierRegion());
        synchronized (TTWebContext.class) {
        }
        return map;
    }

    public static String getCurProcessName(Context context) {
        if (context == null) {
            return C439990H7a.LIZ(getApplicationContext());
        }
        return C439990H7a.LIZ(context);
    }

    public static void ensureResourcesLoaded(Context context) {
        try {
            Trace.beginSection("ensureResourcesLoaded");
            TTWebContext.getInstance().LIZIZ.getClass();
            LibraryLoader.LJI(context);
        } finally {
            Trace.endSection();
        }
    }

    public static void glueSendAlog(String... strArr) {
        String strLJ = C21704119q8.LJ(strArr);
        if (C21704219q9.LIZIZ()) {
            LogExCallback logExCallback = C21704219q9.LIZIZ;
            if (logExCallback != null) {
                logExCallback.onLogExe("LYNX_TT_WEBVIEW", strLJ);
                return;
            }
            return;
        }
        C21704219q9.LIZ(1, strLJ);
    }

    public static long getLibraryHandleAddress(String str) {
        try {
            long libraryHandleAddress = ModifiedFlipped.getLibraryHandleAddress(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLibraryHandleAddress for ");
            sb.append(str);
            sb.append(" , ptr: ");
            sb.append(libraryHandleAddress);
            C21704119q8.LIZLLL("[interface]", StringBuilderCache.release(sb));
            return libraryHandleAddress;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.glue.sdk111.IGlueToSdk111", "getLibraryHandleAddress", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getLibraryHandleAddress for ");
            sb2.append(str);
            sb2.append(" , error: ");
            sb2.append(e.toString());
            C21704119q8.LIZIZ("[interface]", StringBuilderCache.release(sb2));
            return 0L;
        }
    }

    public static void glueSendCategoryEvent(int i, JSONObject jSONObject) {
        EventStatistics.LJFF(i, jSONObject);
    }

    public static void nativeSendCategoryEvent(int i, JSONObject jSONObject) {
        EventStatistics.LJFF(i, jSONObject);
    }

    public static void addEventExtentionInfo(final String str, final String str2) {
        int i = EventStatistics.LIZ;
        TTWebContext.LJJII(new Runnable() { // from class: X.0Gvw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    EventStatistics.LIZIZ.put(str, str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.EventStatistics$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addEventExtentionInfo error: ");
                    sb.append(e.toString());
                    C21704119q8.LIZIZ(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static boolean getBooleanConfig(String str, boolean z) {
        return Setting.LIZLLL().LIZJ(str, z);
    }

    public static int getIntConfig(String str, int i) {
        return Setting.LIZLLL().LJ(i, str);
    }

    public static String getStringConfig(String str, String str2) {
        return Setting.LIZLLL().LJIIIIZZ(str, str2);
    }

    public static boolean registerPackageLoadedCallback(String str, Runnable runnable) {
        synchronized (TTWebContext.class) {
        }
        return false;
    }

    public static void reportData(String str, Map<String, Object> map, Map<String, Object> map2) {
        EventStatistics.LIZLLL(str, map, map2);
    }

    public static boolean getProcessFeature(String str, int i, boolean z) {
        Setting.LIZLLL().getClass();
        return Setting.LJI(str, i, z);
    }

    public static void onURLRequestCompletedForFlowCount(String str, long j, long j2, long j3, Set<String> set) {
        if (C1277800jFP.LIZ != null) {
            ApmAgent.trafficStats(j2 + j, PlayFlowLancet.getSourceId(str), "ttwebview", null, null, null);
        }
    }
}
