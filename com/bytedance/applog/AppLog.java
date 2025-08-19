package com.bytedance.applog;

import X.AbstractC21666219k1;
import X.C0I8S;
import X.C0I9R;
import X.C0I9V;
import X.C0IC3;
import X.C21658919iq;
import X.C21659119is;
import X.C21661919jK;
import X.C21664919jo;
import X.C21667519kE;
import X.InterfaceC1152100fyf;
import X.InterfaceC21418218l7;
import X.InterfaceC21659719iy;
import X.InterfaceC21664419jj;
import X.InterfaceC21664519jk;
import X.InterfaceC21665219jr;
import X.InterfaceC21672819l5;
import X.InterfaceC21673319lA;
import X.InterfaceC21673619lD;
import X.InterfaceC21673719lE;
import X.InterfaceC21674019lH;
import X.InterfaceC21674119lI;
import X.InterfaceC444260HNl;
import X.InterfaceC466510IBa;
import X.InterfaceC466660IBp;
import X.InterfaceC466680IBr;
import android.accounts.Account;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.bdinstall.Level;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.ab.GetServerDidOptAB;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.AppLogLancet;
import com.ss.android.ugc.aweme.lancet.DeviceRegisterManagerLancet;
import java.net.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class AppLog {
    public static final InterfaceC21665219jr gAppLogInstance = newInstance();
    public static volatile boolean gAppLogInstanceInitialized = false;

    public static String getDid() {
        return com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_getDid();
    }

    public static String getIid() {
        return com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_getIid();
    }

    public static void init(Context context, C21658919iq c21658919iq) {
        com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_init(context, c21658919iq);
    }

    public static InterfaceC21665219jr getInstance() {
        return gAppLogInstance;
    }

    public static void clearAndSetEnv() {
        gAppLogInstance.LJLIL();
    }

    public static String com_bytedance_applog_AppLog__getDid$___twin___() {
        return gAppLogInstance.getDid();
    }

    public static String com_bytedance_applog_AppLog__getIid$___twin___() {
        return gAppLogInstance.LLIIIJ();
    }

    public static void disableInsertCache() {
        gAppLogInstance.LJLI();
    }

    public static void flush() {
        gAppLogInstance.flush();
    }

    public static void flushAsync() {
        gAppLogInstance.LLD();
    }

    public static String getAbSdkVersion() {
        return gAppLogInstance.getAbSdkVersion();
    }

    public static boolean getAdjustTerminate() {
        return gAppLogInstance.LJJZZIII();
    }

    public static String getAid() {
        return gAppLogInstance.getAid();
    }

    public static String getAppId() {
        return gAppLogInstance.getAppId();
    }

    public static IBDAccountCallback getBDAccountCallback() {
        return gAppLogInstance.LJJIZ();
    }

    public static InterfaceC466660IBp getBDInstallApi() {
        return gAppLogInstance.LLFFF();
    }

    public static String getClientUdid() {
        return gAppLogInstance.LJJJLL();
    }

    public static InterfaceC1152100fyf getCommonParams() {
        return gAppLogInstance.getCommonParams();
    }

    public static Context getContext() {
        return gAppLogInstance.getContext();
    }

    public static Integer getDisablePersonalization() {
        return gAppLogInstance.LJJLIIJ();
    }

    public static boolean getEnableEventUserId() {
        return gAppLogInstance.LJJLIIIJILLIZJL();
    }

    public static boolean getEncryptAndCompress() {
        return gAppLogInstance.LLJI();
    }

    public static AbstractC21666219k1 getEventFilterByClient() {
        return gAppLogInstance.LJJJJLL();
    }

    public static JSONObject getHeader() {
        return gAppLogInstance.getHeader();
    }

    public static InterfaceC21418218l7 getHeaderCustomCallback() {
        return gAppLogInstance.LJLLLL();
    }

    public static int getHttpMonitorPort() {
        return gAppLogInstance.LJIJ();
    }

    public static C21658919iq getInitConfig() {
        return gAppLogInstance.getInitConfig();
    }

    public static C0IC3 getLogCompressor() {
        return gAppLogInstance.LJIIZILJ();
    }

    public static InterfaceC444260HNl getNetClient() {
        return gAppLogInstance.getNetClient();
    }

    public static String getOpenUdid() {
        return gAppLogInstance.getOpenUdid();
    }

    public static Map<String, String> getRequestHeader() {
        return gAppLogInstance.LJI();
    }

    public static C21661919jK getSamplingFilter() {
        return gAppLogInstance.LJZ();
    }

    public static String getSessionId() {
        return gAppLogInstance.getSessionId();
    }

    public static String getSsid() {
        return gAppLogInstance.getSsid();
    }

    public static String getUserID() {
        return gAppLogInstance.getUserID();
    }

    public static String getUserUniqueID() {
        return gAppLogInstance.LJLLL();
    }

    public static boolean hasStarted() {
        return gAppLogInstance.LLIIL();
    }

    public static void initGroupPriority() {
        gAppLogInstance.LJJIIZ();
    }

    public static boolean isEnableBgSessionTask() {
        return gAppLogInstance.LJJJJZI();
    }

    public static boolean isEnableEventInTouristMode() {
        return gAppLogInstance.LLILIL();
    }

    public static boolean isEnableEventPriority() {
        return gAppLogInstance.LLIZ();
    }

    public static boolean isGroupPriorityEnabled() {
        return gAppLogInstance.LJJLIIIJLLLLLLLZ();
    }

    public static boolean isNewUser() {
        return gAppLogInstance.isNewUser();
    }

    public static boolean isNewUserModeAvailable() {
        return gAppLogInstance.LJJJJIZL();
    }

    public static boolean isTouristMode() {
        return gAppLogInstance.LJIIJ();
    }

    public static boolean manualActivate() {
        return gAppLogInstance.LLIFFJFJJ();
    }

    public static InterfaceC21665219jr newInstance() {
        return new C21664919jo();
    }

    public static void onActivityPause() {
        gAppLogInstance.onActivityPause();
    }

    public static void onBgSessionTaskPause() {
        gAppLogInstance.LLIIIZ();
    }

    public static void onBgSessionTaskResume() {
        gAppLogInstance.LJLL();
    }

    public static void removeAllDataObserver() {
        gAppLogInstance.LLIIIL();
    }

    public static void start() {
        gAppLogInstance.start();
    }

    public static void stop() {
        gAppLogInstance.stop();
    }

    public static String com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_getIid() {
        Application application;
        if (!DeviceRegisterManagerLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("install_id", "");
        }
        return com_bytedance_applog_AppLog__getIid$___twin___();
    }

    public static String com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_getDid() {
        Application application;
        if (!AppLogLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        if (TextUtils.isEmpty(AppLogLancet.sServerDid) || !GetServerDidOptAB.LIZ()) {
            AppLogLancet.sServerDid = com_bytedance_applog_AppLog__getDid$___twin___();
        }
        return AppLogLancet.sServerDid;
    }

    public static void addDataObserver(IDataObserver iDataObserver) {
        gAppLogInstance.LJJLIIIJJIZ(iDataObserver);
    }

    public static void addEventObserver(InterfaceC21673319lA interfaceC21673319lA) {
        gAppLogInstance.LJJZ(interfaceC21673319lA);
    }

    public static void addLaunchObserver(ILaunchObserver iLaunchObserver) {
        gAppLogInstance.LLILLL(iLaunchObserver);
    }

    public static void addLogReportMonitor(InterfaceC21664519jk interfaceC21664519jk) {
        gAppLogInstance.LJZL(interfaceC21664519jk);
    }

    public static void addSessionHook(InterfaceC21672819l5 interfaceC21672819l5) {
        gAppLogInstance.LLIIIILZ(interfaceC21672819l5);
    }

    public static void allowHeaderKey(String str) {
        gAppLogInstance.LJLIIIL(str);
    }

    public static void blockHeaderKey(String str) {
        gAppLogInstance.LJJJJZ(str);
    }

    public static void clearWhenSwitchChildMode(boolean z) {
        gAppLogInstance.LJ(z);
    }

    public static void forceTimeoutReportSync(long j) {
        gAppLogInstance.LJLLJ(j);
    }

    public static void getSsidGroup(Map<String, String> map) {
        gAppLogInstance.LLILLIZIL(map);
    }

    public static boolean isNewUserMode(Context context) {
        return gAppLogInstance.LIZLLL();
    }

    public static C0I9V newUserMode(Context context) {
        gAppLogInstance.LJIJI();
        return null;
    }

    public static void onEventV3(String str) {
        gAppLogInstance.onEventV3(str);
    }

    public static void onPause(Context context) {
        gAppLogInstance.LIZJ(context);
    }

    public static void onResume(Context context) {
        gAppLogInstance.LIZ(context);
    }

    public static void registerAbSdkVersionCallback(InterfaceC21659719iy interfaceC21659719iy) {
        gAppLogInstance.LJJJJL(interfaceC21659719iy);
    }

    public static void registerBgSessionTaskCallback(InterfaceC21673619lD interfaceC21673619lD) {
        gAppLogInstance.LJJJI();
    }

    public static void registerHeaderCustomCallback(InterfaceC21418218l7 interfaceC21418218l7) {
        gAppLogInstance.LLFZ(interfaceC21418218l7);
    }

    public static void removeDataObserver(IDataObserver iDataObserver) {
        gAppLogInstance.LJJLL(iDataObserver);
    }

    public static void removeEventObserver(InterfaceC21673319lA interfaceC21673319lA) {
        gAppLogInstance.LJLIIL(interfaceC21673319lA);
    }

    public static void removeHeaderInfo(String str) {
        gAppLogInstance.LJLJL(str);
    }

    public static void removeLaunchObserver(ILaunchObserver iLaunchObserver) {
        gAppLogInstance.LLFF(iLaunchObserver);
    }

    public static void removeSessionHook(InterfaceC21672819l5 interfaceC21672819l5) {
        gAppLogInstance.LJJLIIIJLJLI(interfaceC21672819l5);
    }

    public static void setAccount(Account account) {
        gAppLogInstance.LIZIZ(account);
    }

    public static void setAdjustTerminate(boolean z) {
        gAppLogInstance.LJJIIJ(z);
    }

    public static void setAppTrack(JSONObject jSONObject) {
        gAppLogInstance.LJII(jSONObject);
    }

    public static void setAutoStartGroupPriority(boolean z) {
        gAppLogInstance.LJJIII(z);
    }

    public static void setBDAccountCallback(IBDAccountCallback iBDAccountCallback) {
        gAppLogInstance.LJIJJ(iBDAccountCallback);
    }

    public static void setBDInstallEventTrackEnabled(boolean z) {
        gAppLogInstance.LJJJLZIJ(z);
    }

    public static void setBatchProcessEventCount(int i) {
        gAppLogInstance.LLIIII(i);
    }

    public static void setBatchProcessInterval(int i) {
        gAppLogInstance.LLILLJJLI(i);
    }

    public static void setBgSessionReportOnPause(boolean z) {
        gAppLogInstance.LLILZLL(z);
    }

    public static void setBgSessionTaskEnabled(boolean z) {
        gAppLogInstance.LJJLIIIJ(z);
    }

    public static void setBgSessionTaskNavigatorCallback(InterfaceC21673719lE interfaceC21673719lE) {
        gAppLogInstance.LJJJJLI();
    }

    public static void setCommonParamsEnabled(boolean z) {
        gAppLogInstance.LJIIJJI(z);
    }

    public static void setCustomHeaderControlEnabled(boolean z) {
        gAppLogInstance.LJJ(z);
    }

    public static void setDataIsolateCallback(InterfaceC21674119lI interfaceC21674119lI) {
        gAppLogInstance.LJLILLLLZI();
    }

    public static void setDataIsolateEnabled(boolean z) {
        gAppLogInstance.LLIZLLLIL(z);
    }

    public static void setDataIsolateKey(DataIsolateKey dataIsolateKey) {
        gAppLogInstance.LLILL(dataIsolateKey);
    }

    public static void setDefaultHttpClientProxy(Proxy proxy) {
        gAppLogInstance.LJJIL(proxy);
    }

    public static void setDevToolsEnable(boolean z) {
        C21667519kE.LIZ = Boolean.valueOf(z);
    }

    public static void setDisablePersonalization(int i) {
        gAppLogInstance.LJIILL(i);
    }

    public static void setEnableEventInTouristMode(boolean z) {
        gAppLogInstance.LJIIIZ(z);
    }

    public static void setEnableEventPriority(boolean z) {
        gAppLogInstance.LJJJZ(z);
    }

    public static void setEnableEventUserId(boolean z) {
        gAppLogInstance.LJIILJJIL(z);
    }

    public static void setEncryptAndCompress(boolean z) {
        gAppLogInstance.LLILZIL(z);
    }

    public static void setEventForwardEnabled(boolean z) {
        gAppLogInstance.LJJZZI(z);
    }

    public static void setEventHandler(InterfaceC21674019lH interfaceC21674019lH) {
        gAppLogInstance.LJJJJJL();
    }

    public static void setEventParamControlEnabled(boolean z) {
        gAppLogInstance.LJIILLIIL(z);
    }

    public static void setEventSamplingEnable(boolean z) {
        gAppLogInstance.LJJIIJZLJL(z);
    }

    public static void setExternalAbVersion(String str) {
        gAppLogInstance.LJJJJI(str);
    }

    public static void setExtraParams(InterfaceC466680IBr interfaceC466680IBr) {
        gAppLogInstance.LLIIJI(interfaceC466680IBr);
    }

    public static void setFlushAsyncDefault(boolean z) {
        gAppLogInstance.LJJLIIIJL(z);
    }

    public static void setFlushThresholdEnable(boolean z) {
        gAppLogInstance.LJJLIIIIJ(z);
    }

    public static void setGroupPriorityEnable(boolean z) {
        gAppLogInstance.LJFF(z);
    }

    public static void setHeaderInfo(HashMap<String, Object> map) {
        gAppLogInstance.LJLJJLL(map);
    }

    public static void setHttpMonitorPort(int i) {
        gAppLogInstance.LJJIIZI(i);
    }

    public static void setInsertByTransactionEnabled(boolean z) {
        gAppLogInstance.LJLZ(z);
    }

    public static void setInsertEventOptEnabled(boolean z) {
        gAppLogInstance.LLFII(z);
    }

    public static void setLogCompressor(C0IC3 c0ic3) {
        gAppLogInstance.LLIIZ(c0ic3);
    }

    public static void setLogger(C0I9R c0i9r) {
        gAppLogInstance.LJLJLLL(c0i9r);
    }

    public static void setMaxCacheEventNum(int i) {
        gAppLogInstance.LL(i);
    }

    public static void setMaxRequestOnceReport(int i) {
        gAppLogInstance.LJLJJI(i);
    }

    public static void setMigrateOldAppLogDataEnabled(boolean z) {
        gAppLogInstance.LLIILII(z);
    }

    public static void setNavigatorCallback(InterfaceC21673719lE interfaceC21673719lE) {
        gAppLogInstance.LJJJJJ();
    }

    public static void setNewMonitorEnabled(boolean z) {
        gAppLogInstance.LJJIFFI(z);
    }

    public static void setNewMonitorInDebugMode(boolean z) {
        gAppLogInstance.LJJIJIIJIL(z);
    }

    public static void setPackLaunchByDesc(boolean z) {
        gAppLogInstance.LJJL(z);
    }

    public static void setPageId(String str) {
        gAppLogInstance.LJIIIIZZ(str);
    }

    public static void setPageInfoEnabled(boolean z) {
        gAppLogInstance.LLIIJLIL(z);
    }

    public static void setPageName(String str) {
        gAppLogInstance.setPageName(str);
    }

    public static void setReportDropStrategy(InterfaceC21664419jj interfaceC21664419jj) {
        gAppLogInstance.LLIL(interfaceC21664419jj);
    }

    public static void setServerFilterByNative(boolean z) {
        gAppLogInstance.LJIIL(z);
    }

    public static void setServerFilterSaveToKeva(boolean z) {
        gAppLogInstance.LJJJLIIL(z);
    }

    public static void setTeaEventSamplingEnable(boolean z) {
        gAppLogInstance.LJJI(z);
    }

    public static void setTerminateImmediately(boolean z) {
        gAppLogInstance.LJJJIL(z);
    }

    public static void setTouchPoint(String str) {
        gAppLogInstance.LJLLI(str);
    }

    public static void setTouristMode(boolean z) {
        gAppLogInstance.LJJIJ(z);
    }

    public static void setTrackResumeEvent(boolean z) {
        gAppLogInstance.LJJLJLI(z);
    }

    public static void setUriRuntime(C21659119is c21659119is) {
        gAppLogInstance.LLIILZL(c21659119is);
    }

    public static void setUserAgent(String str) {
        gAppLogInstance.LLI(str);
    }

    public static void setUserID(long j) {
        gAppLogInstance.LJJLIIIJJI(j);
    }

    public static void setUserUniqueID(String str) {
        gAppLogInstance.LJJIJIL(str);
    }

    public static boolean isEventHitSamplingDrop(String str) {
        return gAppLogInstance.LJLLILLLL(str);
    }

    public static boolean isEventHitStickySamplingDrop(String str) {
        return gAppLogInstance.LJLLILLLL(str);
    }

    public static void onEvent(String str) {
        gAppLogInstance.onEvent(str);
    }

    public static void addRegisterCustomHeader(Context context, JSONObject jSONObject) {
        gAppLogInstance.LJIILIIL(context, jSONObject);
    }

    public static void com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_init(Context context, C21658919iq c21658919iq) {
        com_bytedance_applog_AppLog__init$___twin___(context, c21658919iq);
        AppLogLancet.hadInit = true;
    }

    public static void com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_init(Context context, C21658919iq c21658919iq) {
        com_bytedance_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_init(context, c21658919iq);
        DeviceRegisterManagerLancet.hadInit = true;
    }

    public static boolean isEventHitSamplingDrop(String str, JSONObject jSONObject) {
        return gAppLogInstance.LJJLJ(str, jSONObject);
    }

    public static boolean isEventHitStickySamplingDrop(String str, JSONObject jSONObject) {
        return gAppLogInstance.LJJLJ(str, jSONObject);
    }

    public static void onActivityResumed(Activity activity, int i) {
        gAppLogInstance.onActivityResumed(activity);
    }

    public static void onMiscEvent(String str, JSONObject jSONObject) {
        gAppLogInstance.onMiscEvent(str, jSONObject);
    }

    public static void resetAndReInstall(long j, InterfaceC466510IBa interfaceC466510IBa) {
        gAppLogInstance.LJLJI(j, interfaceC466510IBa);
    }

    public static void setAppLanguageAndRegion(String str, String str2) {
        gAppLogInstance.LJIL(str, str2);
    }

    public static void setEventFilterByClient(List<String> list, boolean z) {
        gAppLogInstance.LJJII(list, z);
    }

    public static void setEventForwardHttpHeader(String str, String str2) {
        gAppLogInstance.LJJIJIIJI(str, str2);
    }

    public static void setEventSenderEnable(boolean z, String str) {
        gAppLogInstance.LJJLI(z, str);
    }

    public static void setNewUserMode(Context context, boolean z) {
        gAppLogInstance.LJJJ(z);
    }

    public static void addEventObserver(int i, InterfaceC21673319lA interfaceC21673319lA) {
        gAppLogInstance.LLJ(i, interfaceC21673319lA);
    }

    public static void onActivityResumed(String str, int i) {
        gAppLogInstance.LJJIJLIJ(str, i);
    }

    public static void onEventV3(String str, JSONObject jSONObject) {
        gAppLogInstance.onEventV3(str, jSONObject);
    }

    public static void setHeaderInfo(String str, Object obj) {
        gAppLogInstance.LJJJJ(str, obj);
    }

    public static void onEventV3(String str, Bundle bundle) {
        gAppLogInstance.LJIJJLI(str, bundle);
    }

    public static void com_bytedance_applog_AppLog__init$___twin___(Context context, C21658919iq c21658919iq) {
        synchronized (AppLog.class) {
            if (gAppLogInstanceInitialized) {
                return;
            }
            gAppLogInstanceInitialized = true;
            if (TextUtils.isEmpty(c21658919iq.LJJI) && !TextUtils.isEmpty("applog_stats")) {
                c21658919iq.LJJI = "applog_stats";
            }
            gAppLogInstance.LLF(context, c21658919iq);
        }
    }

    public static void onEvent(String str, String str2) {
        gAppLogInstance.onEvent(str, str2);
    }

    public static void enableInsertCache(HashSet<String> hashSet, int i, int i2) {
        gAppLogInstance.LJL(hashSet, i, i2);
    }

    public static <T> T getHeaderValue(String str, T t2, Class<T> cls) {
        return (T) gAppLogInstance.LJLJJL(str, t2, cls);
    }

    public static void setExpectedBatchInterval(String str, String str2, int i) {
        gAppLogInstance.LJJLIL(str, str2, i);
    }

    public static String addNetCommonParams(Context context, String str, boolean z, Level level) {
        return gAppLogInstance.LJLLLLLL(context, str, z, level);
    }

    public static void putCommonParams(Context context, Map<String, String> map, boolean z, Level level) {
        gAppLogInstance.LLII(context, map, z, level);
    }

    public static void resetDidWhenSwitchChildMode(Context context, boolean z, long j, InterfaceC466510IBa interfaceC466510IBa) {
        gAppLogInstance.LLILZ(z, j, interfaceC466510IBa);
    }

    public static String addNetCommonParams(Context context, StringBuilder sb, boolean z, Level level) {
        return gAppLogInstance.LJLJLJ(context, sb, z, level);
    }

    public static void onEvent(String str, String str2, String str3, long j, long j2) {
        gAppLogInstance.onEvent(str, str2, str3, j, j2);
    }

    public static void onInternalEventV3(String str, Bundle bundle, String str2, String str3, String str4) {
        gAppLogInstance.LLILII(str, bundle, str2, str3, str4);
    }

    public static void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4) {
        gAppLogInstance.onInternalEventV3(str, jSONObject, str2, str3, str4);
    }

    public static void onEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        gAppLogInstance.onEvent(str, str2, str3, j, j2, jSONObject);
    }
}
