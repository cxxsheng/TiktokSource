package com.bytedance.ug.sdk.luckydog.api;

import O.O;
import X.AnonymousClass1504;
import X.AnonymousClass1508;
import X.AnonymousClass1523;
import X.C1157350g78;
import X.C1161230gDO;
import X.C1161250gDQ;
import X.C151N;
import X.C151U;
import X.C152H;
import X.C152N;
import X.C20474714xK;
import X.C20476014xX;
import X.C204944151f;
import X.C204945151g;
import X.C204946151h;
import X.C204963151y;
import X.C204968152d;
import X.C2126108Em;
import X.C461510HwY;
import X.C461590Hwg;
import X.C8159030o;
import X.InterfaceC1158190g8U;
import X.InterfaceC20475114xO;
import X.InterfaceC204970152f;
import X.InterfaceC204979152o;
import X.InterfaceC205015153y;
import X.InterfaceC780400Ucd;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.IDogTokenListener;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogSDKInitCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogTabStatusObserver;
import com.bytedance.ug.sdk.luckydog.api.callback.IRedirectSchemaCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IHasActionCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ActionCheckModel;
import com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStage;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.DoActionManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogTabViewUtil;
import com.bytedance.ug.sdk.luckydog.api.util.SchemaUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup;
import com.bytedance.ug.sdk.luckydog.api.window.WindowData;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogSDK {
    public static void onDogPluginReady() {
        LuckyDogSDKApiManager.getInstance().LJII();
    }

    public static void onPrivacyOk() {
        LuckyDogSDKApiManager.getInstance().onPrivacyOk();
    }

    public static void showDebugTool() {
        LuckyDogSDKApiManager.getInstance().showDebugTool();
    }

    public static void stopTimer() {
        stopTimer(null);
    }

    public static Map<String, String> getAccountAllData() {
        LuckyDogSDKApiManager.getInstance().getClass();
        return TokenUnionSDK.getAccountAllData();
    }

    public static boolean getDebugToolStatus() {
        return LuckyDogSDKApiManager.getInstance().getDebugToolStatus();
    }

    public static ILuckyDogCommonSettingsService getSettingsService() {
        LuckyDogSDKApiManager.getInstance().getClass();
        return LuckyDogSDKApiManager.LIZIZ();
    }

    public static List<Class<? extends XBridgeMethod>> getXBridge() {
        LuckyDogSDKApiManager.getInstance().getClass();
        return LuckyDogSDKApiManager.LIZJ();
    }

    public static boolean isSDKApiInited() {
        return LuckyDogSDKApiManager.getInstance().LJIILJJIL.get();
    }

    public static void startTimer() {
        startTimer(null);
    }

    public static void syncTokenToClipboard() {
        LuckyDogSDKApiManager.getInstance().getClass();
        TokenUnionSDK.syncTokenToClipboard();
    }

    public static boolean getABTestShouldShowCrossoverGuide() {
        LuckyDogSDKApiManager.getInstance().getClass();
        if (AnonymousClass1504.LJIIL.LJIIJJI != 0) {
            return true;
        }
        return false;
    }

    public static PendantModel getPendantModel() {
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            return luckyDogTaskImpl.getPendantModel();
        }
        return null;
    }

    public static long getServerTime() {
        if (!LuckyDogSDKApiManager.getInstance().LJIILJJIL.get()) {
            return 0L;
        }
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        if (currentTimeStamp <= 0) {
            return System.currentTimeMillis();
        }
        return currentTimeStamp;
    }

    public static void hideDebugTool() {
        LuckyDogSDKApiManager.getInstance().getClass();
        SharePrefHelper.getInstance().setPref("show_debug_tools", false);
    }

    public static boolean isSDKInited() {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            return luckyDogSDKImpl.isSDKPluginInited();
        }
        return false;
    }

    public static void refreshTabView() {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.refreshTabView();
        }
    }

    public static void removeAllTabStatusObserver() {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.removeAllTabStatusObserver();
        }
    }

    public static void showLowUpdateDialog() {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.showLowUpdateDialog();
        } else {
            luckyDogSDKApiManager.LJIIIZ = true;
        }
    }

    public static void tryShowSDKNotification() {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.tryShowNotification();
        }
    }

    public static Map<String, String> getSDKCommonParams() {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get()) {
            NetworkManager.getInstance().getClass();
            LuckyDogLogger.i("NetworkManager", "getCommonParams called");
            HashMap map = new HashMap();
            NetworkManager.LIZ(map);
            return map;
        }
        return null;
    }

    public static void onAppLaunched() {
        LuckyDogALog.i("AppLaunchStatusManager", "onAppLaunched");
        if (!C152N.LIZIZ) {
            C152N.LIZIZ = true;
            if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                LuckyDogALog.i("AppLaunchStatusManager", "showAppLaunchToastInDebugMode---onAppLaunched");
            }
            Iterator it = ((ArrayList) C152N.LIZ).iterator();
            while (it.hasNext()) {
                InterfaceC204979152o interfaceC204979152o = (InterfaceC204979152o) it.next();
                if (interfaceC204979152o != null) {
                    interfaceC204979152o.LIZ();
                }
            }
        }
    }

    public static void tryShowSDKDialog() {
        LuckyDogSDKApiManager.getInstance().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowDialog() called; isDelayShow = ");
        sb.append(true);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.tryShowDialog(true);
        }
    }

    public static void clearLocalStorage() {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharePrefHelper.getInstance("activity_local.sp").getClass();
        for (SharePrefHelper sharePrefHelper : ((HashMap) SharePrefHelper.LIZJ).values()) {
            if (sharePrefHelper != null && (sharedPreferences2 = sharePrefHelper.LIZ) != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                editorEdit.clear();
                editorEdit.apply();
            }
        }
        C461590Hwg.LIZ();
        for (C461590Hwg c461590Hwg : ((HashMap) C461590Hwg.LIZIZ).values()) {
            if (c461590Hwg != null && (sharedPreferences = c461590Hwg.LIZ) != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.clear();
                editorEdit2.apply();
            }
        }
    }

    public static void ensureSDKInit() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        synchronized (luckyDogSDKApiManager) {
            ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
            if (luckyDogSDKImpl != null && luckyDogSDKImpl.isSDKPluginInited()) {
                LuckyDogALog.i("LuckyDogSDKApiManager", "has init, return");
                return;
            }
            synchronized (luckyDogSDKApiManager) {
                try {
                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.LuckyDogInitializer");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.luc1", "enssdin", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                    return;
                }
                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                if (objNewInstance instanceof InterfaceC780400Ucd) {
                    ((InterfaceC780400Ucd) objNewInstance).initSDK();
                    LuckyDogALog.i("LuckyDogSDKApiManager", "init success");
                    return;
                }
                throw new RuntimeException("com.bytedance.ug.sdk.luckydog.LuckyDogInitializer error");
            }
        }
    }

    public static void onAccountBindUpdate() {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        LuckyDogLogger.i("LuckyDogSDKApiManager", "onAccountBindUpdate is called");
        if (luckyDogSDKApiManager.LJIILJJIL.get()) {
            TokenUnionSDK.onAccountBindUpdate();
            C151U c151u = C151N.LIZ;
            LuckyDogLogger.d("LuckyDogCommonSettingsManager", "account bind update");
            Iterator<AnonymousClass1523> it = C151N.LIZLLL.iterator();
            while (it.hasNext()) {
                AnonymousClass1523 next = it.next();
                if (next instanceof C204968152d) {
                    next.postValue("bind");
                }
            }
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.onAccountBindUpdate();
            }
            Iterator<InterfaceC204970152f> it2 = C20476014xX.LIZ.iterator();
            while (it2.hasNext()) {
                it2.next().onAccountBindUpdate();
            }
        }
    }

    public static LuckyDogTabViewGroup getTabView() {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTabViewUtil luckyDogTabViewUtil = LuckyDogTabViewUtil.getInstance();
        luckyDogTabViewUtil.getClass();
        Application application = LuckyDogSDKApiManager.getInstance().getApplication();
        if (application != null) {
            try {
                if (luckyDogTabViewUtil.LIZ == null) {
                    luckyDogTabViewUtil.LIZ = new JSONObject(SharePrefHelper.getInstance("luckydog_tab_prefs").getPref("tab_cache", ""));
                }
                String strOptString = luckyDogTabViewUtil.LIZ.optString("icon_path", "");
                long jOptLong = luckyDogTabViewUtil.LIZ.optLong("expire_time", 0L);
                if (!TextUtils.isEmpty(strOptString) && System.currentTimeMillis() <= jOptLong && new File(strOptString).exists() && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strOptString)) != null) {
                    LuckyDogTabViewGroup luckyDogTabViewGroup = new LuckyDogTabViewGroup(application);
                    luckyDogTabViewGroup.setTabName(luckyDogTabViewUtil.LIZ.optString("tab_name", ""));
                    luckyDogTabViewGroup.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, luckyDogTabViewUtil.LIZ.optString("icon_size", ""));
                    luckyDogTabViewUtil.LIZIZ.set(true);
                    return luckyDogTabViewGroup;
                }
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogTabViewUtil", "getCacheTabView", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static void tryPreloadSnapshot() {
        Set<String> set;
        boolean z;
        boolean z2;
        C204945151g.LJI();
        C204945151g.LJII();
        List<String> list = C204945151g.LIZJ;
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C204945151g.LJ;
                    if (!concurrentHashMap.containsKey(str)) {
                        Object objLIZIZ = C204945151g.LIZIZ(str);
                        if (objLIZIZ != null) {
                            concurrentHashMap.put(str, objLIZIZ);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryPreloadSnapshot: ");
                        sb.append(str);
                        sb.append(", value is null?: ");
                        if (objLIZIZ == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sb.append(z2);
                        LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        if (C204946151h.LIZIZ() && (set = C204945151g.LJII) != null) {
            for (String str2 : set) {
                if (str2 != null) {
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) C204945151g.LJ;
                    if (!concurrentHashMap2.containsKey(str2)) {
                        Object objLIZIZ2 = C204945151g.LIZIZ(str2);
                        if (objLIZIZ2 != null) {
                            concurrentHashMap2.put(str2, objLIZIZ2);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryPreloadSnapshot from sp cache: ");
                        sb2.append(str2);
                        sb2.append(", value is null?: ");
                        if (objLIZIZ2 == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb2.append(z);
                        LuckyDogALog.i("launch_optimize LuckyDogStaticSettingsCache", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0363 A[Catch: all -> 0x037b, TryCatch #3 {all -> 0x037b, blocks: (B:126:0x0353, B:127:0x035d, B:129:0x0363, B:131:0x0371, B:132:0x0375), top: B:144:0x0353 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onFeedLoadFinish() {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK.onFeedLoadFinish():void");
    }

    public static void backToPage(String str) {
        backToPage(str, 0, "");
    }

    public static void onAccountRefresh(boolean z) {
        LuckyDogSDKApiManager.getInstance().onAccountRefresh(z);
    }

    public static void onBasicModeRefresh(boolean z) {
        LuckyDogSDKApiManager.getInstance().onBasicModeRefresh(z);
    }

    public static void onTeenModeRefresh(boolean z) {
        LuckyDogSDKApiManager.getInstance().onTeenModeRefresh(z);
    }

    public static void register(Application application) {
        register(application, true);
    }

    public static void setEnableContainer(boolean z) {
        LuckyDogSDKApiManager.getInstance().LJIJI = z;
    }

    public static void startTimer(String str) {
        LuckyDogSDKApiManager.getInstance().LJIILL(str);
    }

    public static void updateSettings(JSONObject jSONObject) {
        LuckyDogSDKApiManager.getInstance().LJIIZILJ(jSONObject);
    }

    public static boolean checkNeedInterceptUrl(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        return TokenUnionSDK.checkNeedInterceptUrl(str);
    }

    public static String getActHash(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        return TokenUnionSDK.getActHash(str);
    }

    public static ArrayList<ActivityStageBean> getEntranceAllData(String str) {
        LuckyActivityStageManager.INSTANCE.getClass();
        return LuckyActivityStageManager.LJI(str);
    }

    public static boolean isLuckyDogSchema(String str) {
        return LuckyDogSDKApiManager.getInstance().LJFF(str);
    }

    public static boolean isLuckyProxySchema(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        return SchemaUtils.isProxySchema(str);
    }

    public static void setConsumeDuration(int i) {
        setConsumeDuration(null, i);
    }

    public static String addCommonParams(String str) {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get()) {
            return NetworkManager.getInstance().addCommonParams(str);
        }
        return str;
    }

    public static void addTabStatusObserver(ILuckyDogTabStatusObserver iLuckyDogTabStatusObserver) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.addTabStatusObserver(iLuckyDogTabStatusObserver);
        } else {
            luckyDogSDKApiManager.LJIIIIZZ = iLuckyDogTabStatusObserver;
        }
    }

    public static ILuckyLynxView getLuckyLynxView(Context context) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            return luckyDogSDKImpl.getLuckyLynxView(context);
        }
        return null;
    }

    public static void hidePendant(Activity activity) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (activity != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.hidePendant(activity);
        }
    }

    public static void hidePendantInFrameLayout(FrameLayout frameLayout) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.hidePendantInFrameLayout(frameLayout);
        }
    }

    public static boolean isPageReleasing(String str) {
        InterfaceC1158190g8U interfaceC1158190g8U;
        if (TextUtils.isEmpty(str) || (interfaceC1158190g8U = (InterfaceC1158190g8U) UgServiceMgr.get(InterfaceC1158190g8U.class)) == null) {
            return false;
        }
        return interfaceC1158190g8U.LJJIIJ(str);
    }

    public static void onSyncDataUpdate(WindowData windowData) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.onSyncDataUpdate(windowData);
        }
    }

    public static void putCommonParams(Map<String, String> map) {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get()) {
            NetworkManager.getInstance().getClass();
            NetworkManager.LIZ(map);
        }
    }

    public static void registerServerTimeListener(IServiceTimeListener iServiceTimeListener) {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get()) {
            TimeManager.inst().registerTimeCheckListener(iServiceTimeListener);
        }
    }

    public static void removeShakeListener(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.removeShakeListener(str);
        }
    }

    public static void setAppId(String str) throws NumberFormatException {
        int i;
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (LuckyDogApiConfigManager.LJIJJ <= 0 && !TextUtils.isEmpty(str)) {
            if (str != null) {
                i = Integer.parseInt(str);
            } else {
                i = 0;
            }
            LuckyDogApiConfigManager.LJIJJ = i;
        }
    }

    public static void showPendantInFrameLayout(FrameLayout frameLayout) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendantInFrameLayout(frameLayout, null, -1, pendantStyle);
        }
    }

    public static void stopTaskById(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            luckyDogTaskImpl.stopTaskById(str);
        }
    }

    public static void unregisterServerTimeListener(IServiceTimeListener iServiceTimeListener) {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get()) {
            TimeManager.inst().LJ.remove(iServiceTimeListener);
        }
    }

    public static void addTokenInitListener(final IDogTokenListener iDogTokenListener) {
        boolean z;
        LuckyDogSDKApiManager.getInstance().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTokenInitListener is called; listener == null? ");
        if (iDogTokenListener == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (iDogTokenListener != null) {
            TokenUnionSDK.addTokenInitListener(new ITokenInitListener() { // from class: X.1524
                @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
                public final void onCommonPramsFirstSuccess() {
                    LuckyDogLogger.i("LuckyDogSDKApiManager", "addTokenInitListener onCommonPramsFirstSuccess() 回调");
                    if (iDogTokenListener != null) {
                        LuckyDogLogger.i("LuckyDogSDKApiManager", "addTokenInitListener onCommonPramsFirstSuccess() 执行回调给宿主");
                        iDogTokenListener.onCommonPramsFirstSuccess();
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
                public final void onUpdateCommonPrams() {
                    LuckyDogLogger.i("LuckyDogSDKApiManager", "addTokenInitListener onUpdateCommonPrams()");
                    if (iDogTokenListener != null) {
                        LuckyDogLogger.i("LuckyDogSDKApiManager", "addTokenInitListener onUpdateCommonPrams() 执行回调给宿组");
                        iDogTokenListener.onUpdateCommonPrams();
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
                public final void onTokenSuccess(boolean z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addTokenInitListener onTokenSuccess() isFirst = ");
                    sb2.append(z2);
                    LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb2));
                    if (iDogTokenListener != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("addTokenInitListener onTokenSuccess() 执行回调 isFirst = ");
                        sb3.append(z2);
                        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb3));
                        iDogTokenListener.onTokenSuccess(z2);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener
                public final void onSettingsStatusCallback(boolean z2, JSONObject jSONObject) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addTokenInitListener onSettingsStatusCallback() isEnable = ");
                    sb2.append(z2);
                    LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb2));
                    if (iDogTokenListener != null) {
                        LuckyDogLogger.i("LuckyDogSDKApiManager", "addTokenInitListener onSettingsStatusCallback() 执行回调给宿组");
                        iDogTokenListener.onSettingsStatusCallback(z2, jSONObject);
                    }
                }
            });
        }
    }

    public static void setCrossOverGuideListener(AnonymousClass1508 anonymousClass1508) {
        Object obj;
        LuckyDogSDKApiManager.getInstance().getClass();
        AnonymousClass1504 anonymousClass1504 = AnonymousClass1504.LJIIL;
        anonymousClass1504.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCrossOverGuideListener onCall, listener: ");
        if (anonymousClass1508 != null) {
            obj = anonymousClass1508;
        } else {
            obj = "null";
        }
        sb.append(obj);
        LuckyDogLogger.i("LuckyDogCrossOverGuideMgr", StringBuilderCache.release(sb));
        anonymousClass1504.LIZ = new WeakReference<>(anonymousClass1508);
        C8159030o c8159030o = anonymousClass1504.LIZLLL;
        if (c8159030o != null) {
            anonymousClass1504.LIZ(anonymousClass1508, c8159030o, anonymousClass1504.LJ, anonymousClass1504.LJFF);
        }
    }

    public static void startTaskTimer(String str) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTaskTimer is called, sceneId = ");
        sb.append(str);
        LuckyDogLogger.d("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (luckyDogSDKApiManager.LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.startTaskTimer(str);
            }
        }
    }

    public static void stopTaskTimer(String str) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopTaskTimer is called, sceneId = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (luckyDogSDKApiManager.LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.stopTaskTimer(str);
            }
        }
    }

    public static void stopTimer(String str) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopTimer is called, sceneId = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        luckyDogSDKApiManager.LJFF = false;
        luckyDogSDKApiManager.LJI = 0;
        if (luckyDogSDKApiManager.LJIILJJIL.get()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.stopTimer(str);
            }
        }
    }

    public static void unRegisterNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
        LuckyDogSDKApiManager.getInstance().getClass();
        C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
        c20474714xK.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("端上解注册监听");
        sb.append(interfaceC20475114xO);
        LuckyDogLogger.i("LuckyDogCheckCrossManager", StringBuilderCache.release(sb));
        c20474714xK.LJI.remove(interfaceC20475114xO);
    }

    public static void unRegisterTaskClazz(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.getClass();
        String str2 = ActionTaskManager.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregister taskType：");
        sb.append(str);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        ActionTaskManager.LJJI().remove(str);
    }

    public static void onActivityDegrade(String str) throws JSONException {
        LuckyDogSDKApiManager.getInstance();
        LuckyDogALog.i("LuckyDogSDKApiManager", O.C("onActivityDegrade, degradeReason=", str));
        HashMap map = new HashMap();
        Event event = new Event("luckycatActivityDegrade", System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.man.luc1", "oacdeg", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogALog.i("LuckyDogSDKApiManager", O.C("onActivityDegrade error:", e.getMessage()));
        }
        LuckyDogAppLog.onAppLogEvent("lucky_activity_degrade", jSONObject);
    }

    public static void onDeviceIdUpdate(String str) {
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            luckyDogTaskImpl.onDeviceIdUpdate(str);
        }
        final TokenUnionManager tokenUnionManager = TokenUnionManager.getInstance();
        tokenUnionManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDeviceId() on call; mInit = ");
        sb.append(tokenUnionManager.LIZ);
        C461510HwY.LIZIZ("TokenUnionManager", StringBuilderCache.release(sb));
        if (tokenUnionManager.LIZ && !TextUtils.isEmpty(str)) {
            if (C2126108Em.LIZ()) {
                TokenUnionConfigManager.getInstance().LIZIZ(new Runnable() { // from class: X.0Hwf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        tokenUnionManager.LJI();
                    }
                });
            } else {
                tokenUnionManager.LJI();
            }
        }
        C152H c152h = C204944151f.LIZ;
        LuckyDogLogger.i("LuckyDogResourceManager", "onDeviceIdUpdate call");
        if (C204944151f.LJII && !TextUtils.isEmpty(C204944151f.LJIIIIZZ)) {
            C204944151f.LJII = false;
            C204944151f.LIZIZ(C204944151f.LJIIIIZZ);
        }
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.onDeviceIdUpdate(str);
        }
    }

    public static void showPendant(Activity activity) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogSDKApiManager.LJIILJJIL(activity, null, -1, pendantStyle);
    }

    public static void unregisterActivityStatus(IActivityStatusListener iActivityStatusListener) {
        LuckyActivityStageManager.INSTANCE.getClass();
        if (iActivityStatusListener != null) {
            synchronized (LuckyActivityStageManager.f) {
                Iterator<C204963151y> it = LuckyActivityStageManager.g.iterator();
                while (it.hasNext()) {
                    C204963151y next = it.next();
                    if (Intrinsics.areEqual(iActivityStatusListener, next.LIZ)) {
                        QmiHandler.removeMessages2(LuckyActivityStageManager.d, 1, next);
                        LuckyActivityStageManager.g.remove(next);
                        try {
                            LuckyActivityStageManager luckyActivityStageManager = LuckyActivityStageManager.INSTANCE;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("entry_id", next.LIZIZ.LIZ);
                            luckyActivityStageManager.getClass();
                            LuckyActivityStageManager.LJIJI("entry_register", jSONObject);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sta65.LuckyActivityStageManager", "unregisterActivityStatus", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                LuckyActivityStageManager.f.remove(iActivityStatusListener);
            }
        }
    }

    public static String getDefaultData(String str) {
        boolean z;
        String str2;
        ActivityStageBean activityStageBean;
        ActivityStageBean activityStageBean2;
        LuckyActivityStageManager.INSTANCE.getClass();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LuckyDogLogger.i("LuckyActivityStageManager", "getDefaultData entranceName is null");
        } else {
            if (C204946151h.LIZ() && !LuckyActivityStageManager.i.get()) {
                LuckyDogLogger.i("LuckyActivityStageManager", "enable app launch optimize, try init dynamic settings from local in getDefaultData");
                LuckyActivityStageManager.LJIIJ();
            }
            ArrayList<ActivityStageBean> arrayList = LuckyActivityStageManager.e.get(str);
            if (arrayList != null && !arrayList.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getDefaultData list not empty data = ");
                ArrayList<ActivityStageBean> arrayList2 = LuckyActivityStageManager.e.get(str);
                if (arrayList2 != null && (activityStageBean2 = arrayList2.get(0)) != null) {
                    str2 = activityStageBean2.LJII;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
                ArrayList<ActivityStageBean> arrayList3 = LuckyActivityStageManager.e.get(str);
                if (arrayList3 != null && (activityStageBean = arrayList3.get(0)) != null) {
                    return activityStageBean.LJII;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getDefaultData list empty data =");
                ConcurrentHashMap<String, String> concurrentHashMap = LuckyActivityStageManager.l;
                sb2.append(concurrentHashMap.get(str));
                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                return concurrentHashMap.get(str);
            }
        }
        return null;
    }

    public static Pair<Integer, Long> getDynamicSettingsStatus(String str) {
        Integer first;
        LuckyActivityStageManager.INSTANCE.getClass();
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJJIFFI.get()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "getDynamicSettingsStatus disable");
            return new Pair<>(0, 0L);
        }
        Pair<Integer, Long> pair = new Pair<>(Integer.valueOf(LuckyActivityStageManager.a.get()), Long.valueOf(LuckyActivityStageManager.b.get()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDynamicSettingsStatus entryId = ");
        sb.append(str);
        sb.append(" , default_status = ");
        sb.append(pair.getFirst().intValue());
        sb.append(", default_status = ");
        sb.append(pair.getSecond().longValue());
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            ConcurrentHashMap<String, Pair<Integer, Long>> concurrentHashMap = LuckyActivityStageManager.c;
            synchronized (concurrentHashMap) {
                Pair<Integer, Long> pair2 = concurrentHashMap.get(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getDynamicSettingsStatus entryId = ");
                sb2.append(str);
                sb2.append(" , status = ");
                Long second = null;
                if (pair2 == null) {
                    first = null;
                } else {
                    first = pair2.getFirst();
                }
                sb2.append(first);
                sb2.append(", time = ");
                if (pair2 != null) {
                    second = pair2.getSecond();
                }
                sb2.append(second);
                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                if (pair2 != null) {
                    pair = pair2;
                }
            }
            return pair;
        }
        LuckyDogLogger.i("LuckyActivityStageManager", "getDynamicSettingsStatus entryId is null");
        return pair;
    }

    public static ActivityStageBean getEntranceStartData(String str) {
        boolean z;
        LuckyActivityStageManager.INSTANCE.getClass();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LuckyDogLogger.i("LuckyActivityStageManager", "getEntranceStartData getEntranceStartData is null");
            return null;
        }
        if (C204946151h.LIZ() && !LuckyActivityStageManager.i.get()) {
            LuckyDogLogger.i("LuckyActivityStageManager", "enable app launch optimize, try init dynamic settings from local in getEntranceStartData");
            LuckyActivityStageManager.LJIIJ();
        }
        long jLJIIIIZZ = LuckyActivityStageManager.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEntranceStartData current_time = ");
        sb.append(jLJIIIIZZ);
        sb.append(", entryId = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
        ArrayList<ActivityStageBean> arrayList = LuckyActivityStageManager.e.get(str);
        if (arrayList != null) {
            Iterator<ActivityStageBean> it = arrayList.iterator();
            while (it.hasNext()) {
                ActivityStageBean next = it.next();
                next.LJIIIZ = LuckyActivityStageManager.j.get();
                long j = next.LIZLLL;
                if (j > 0) {
                    long j2 = next.LJ;
                    if (j2 > 0 && jLJIIIIZZ >= j && jLJIIIIZZ < j2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getEntranceStartData current_time = ");
                        sb2.append(jLJIIIIZZ);
                        sb2.append(", data = ");
                        sb2.append(next);
                        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                        return next;
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getEntranceStartData null, timeFailed = ");
        AtomicBoolean atomicBoolean = LuckyActivityStageManager.j;
        sb3.append(atomicBoolean.get());
        LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb3));
        return new ActivityStageBean(str, "", "", 0L, 0L, "", LuckyActivityBlockStage.UNKNOWN, "", 0, atomicBoolean.get());
    }

    public static void registerNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
        String string;
        Object objValueOf;
        LuckyDogSDKApiManager.getInstance().getClass();
        C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
        c20474714xK.getClass();
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (!LuckyDogApiConfigManager.LIZ()) {
            LuckyDogLogger.i("LuckyDogCheckCrossManager", "registerNotifyCheckCrossCallback call, 端上没有接入, 不允许端上注册导量通知查询的listener");
            return;
        }
        if (!c20474714xK.LJI.contains(interfaceC20475114xO)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("端上注册监听");
            sb.append(interfaceC20475114xO);
            LuckyDogLogger.i("LuckyDogCheckCrossManager", StringBuilderCache.release(sb));
            c20474714xK.LJI.add(interfaceC20475114xO);
            if (!c20474714xK.LIZJ.get()) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("通知已准备好 直接通知: lastCheckResult: ");
            ActionCheckModel actionCheckModel = c20474714xK.LJFF;
            if (actionCheckModel != null) {
                string = actionCheckModel.toString();
            } else {
                string = null;
            }
            sb2.append(string);
            sb2.append(", notifyShortcutFlag(1拉新 2拉活):");
            CrossZoneUserType crossZoneUserType = c20474714xK.LJ;
            if (crossZoneUserType != null) {
                objValueOf = Integer.valueOf(crossZoneUserType.getValue());
            } else {
                objValueOf = "null";
            }
            sb2.append(objValueOf);
            LuckyDogLogger.i("LuckyDogCheckCrossManager", StringBuilderCache.release(sb2));
            interfaceC20475114xO.LIZ();
            return;
        }
        LuckyDogLogger.i("LuckyDogCheckCrossManager", "请勿重复注册");
    }

    public static void setConsumeDuration(String str, int i) {
        LuckyDogSDKApiManager.getInstance().LJIIL(str, i);
    }

    public static void executeTask(ActionTaskModel actionTaskModel, ITaskDispatchCallback iTaskDispatchCallback) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.executeTask(actionTaskModel, iTaskDispatchCallback);
    }

    public static void init(Application application, LuckyDogConfig luckyDogConfig) {
        LuckyDogSDKApiManager.getInstance().LIZLLL(application, luckyDogConfig, null);
    }

    public static boolean openSchema(Context context, String str) {
        return LuckyDogSDKApiManager.getInstance().LJIIIIZZ(context, str, null);
    }

    public static void register(Application application, boolean z) {
        LuckyDogSDKApiManager.getInstance().LJIIIZ(application, z);
    }

    public static void registerTaskClazz(String str, Class<? extends BaseActionTaskExecutor> cls) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.registerClazz(str, cls, false);
    }

    public static void stashPopTaskById(String str, ITaskDispatchCallback iTaskDispatchCallback) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.LJJIJIL(str, null, null, iTaskDispatchCallback);
    }

    public static void stashPopTaskByType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.LJJIJIL(null, str, null, iTaskDispatchCallback);
    }

    public static void stashPopTaskByUniqueType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.LJJIJIL(null, null, str, iTaskDispatchCallback);
    }

    public static void stashTask(String str, ActionTaskModel actionTaskModel) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ActionTaskManager.INSTANCE.stashTask(str, actionTaskModel);
    }

    public static void addReleaseIngPageObserve(String str, InterfaceC205015153y interfaceC205015153y) {
        InterfaceC1158190g8U interfaceC1158190g8U;
        if (!TextUtils.isEmpty(str) && interfaceC205015153y != null && (interfaceC1158190g8U = (InterfaceC1158190g8U) UgServiceMgr.get(InterfaceC1158190g8U.class)) != null) {
            interfaceC1158190g8U.LJJIIZ(str, interfaceC205015153y);
        }
    }

    public static void hideTimerTaskPendant(String str, FrameLayout frameLayout) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (str != null && frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.hideTimerTaskPendant(str, frameLayout);
        }
    }

    public static void setUserId(String str, String str2) {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (str != null && str.length() != 0) {
            LuckyDogApiConfigManager.LJIJJLI = str;
        }
        if (str2 != null && str2.length() != 0) {
            LuckyDogApiConfigManager.LJIL = str2;
        }
    }

    public static void showPendant(Activity activity, int i) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogSDKApiManager.LJIILJJIL(activity, null, i, pendantStyle);
    }

    public static void asyncGetRedirectSchema(final String str, final IRedirectSchemaCallback iRedirectSchemaCallback) {
        LuckyDogSDKApiManager.getInstance().getClass();
        if (iRedirectSchemaCallback != null) {
            if (TextUtils.isEmpty(str)) {
                iRedirectSchemaCallback.redirectSchema(str);
                return;
            }
            ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
            if (iLuckyDogContainerService != null) {
                iRedirectSchemaCallback.redirectSchema(iLuckyDogContainerService.getRedirectSchema(str));
            } else {
                UgServiceMgr.addListener(ILuckyDogContainerService.class, new UgServiceListener() { // from class: X.152G
                    @Override // com.bytedance.ug.sdk.service.UgServiceListener
                    public final void serviceChange(Class cls, IUgService iUgService) {
                        IRedirectSchemaCallback iRedirectSchemaCallback2 = iRedirectSchemaCallback;
                        String str2 = str;
                        ILuckyDogContainerService iLuckyDogContainerService2 = (ILuckyDogContainerService) iUgService;
                        if (iLuckyDogContainerService2 != null && iRedirectSchemaCallback2 != null) {
                            iRedirectSchemaCallback2.redirectSchema(iLuckyDogContainerService2.getRedirectSchema(str2));
                        }
                    }
                });
            }
        }
    }

    public static void showPendant(Activity activity, FrameLayout.LayoutParams layoutParams) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogSDKApiManager.LJIILJJIL(activity, layoutParams, -1, pendantStyle);
    }

    public static void registerBridgeV3(WebView webView, Lifecycle lifecycle) {
        LuckyDogSDKApiManager.getInstance().getClass();
        if (webView != null) {
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g1C
                /* JADX WARN: Can't wrap try/catch for region: R(9:(9:8|(1:10)|11|(1:13)(1:15)|14|23|18|21|22)(1:16)|17|11|(0)(0)|14|23|18|21|22) */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
                
                    r4 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.js.br.LuckyDogGetSettingsInfoModule", "handleGetSettingsInfo", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.d("luckydog_js_tag", r4.getMessage());
                 */
                /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
                @com.bytedance.sdk.bridge.annotation.BridgeMethod("luckycatGetSettingsInfo")
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleGetSettingsInfo(@com.bytedance.sdk.bridge.annotation.BridgeParam("activity_id") java.lang.String r9, @com.bytedance.sdk.bridge.annotation.BridgeParam("key") java.lang.String r10, @com.bytedance.sdk.bridge.annotation.BridgeContext com.bytedance.sdk.bridge.model.IBridgeContext r11) throws org.json.JSONException {
                    /*
                        r8 = this;
                        if (r11 == 0) goto L6e
                        r2 = r10
                        boolean r0 = android.text.TextUtils.isEmpty(r2)
                        r4 = 0
                        r7 = 0
                        if (r0 == 0) goto L15
                        java.lang.String r0 = "key_is_null"
                        com.bytedance.sdk.bridge.model.BridgeResult r0 = com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt.getResult(r4, r7, r0)
                        r11.callback(r0)
                        return
                    L15:
                        if (r2 == 0) goto L47
                        java.lang.String r0 = "."
                        java.lang.String[] r3 = new java.lang.String[]{r0}
                        r6 = 6
                        r5 = r4
                        java.util.List r3 = kotlin.text.StringsKt.split$default(r2, r3, r4, r5, r6, r7)
                        if (r3 == 0) goto L48
                        java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r3, r4)
                        java.lang.String r2 = (java.lang.String) r2
                    L2b:
                        r6 = 1
                        if (r3 == 0) goto L45
                        java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r3, r6)
                        java.lang.String r1 = (java.lang.String) r1
                        r0 = 2
                        java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r3, r0)
                        java.lang.String r7 = (java.lang.String) r7
                    L3b:
                        java.lang.Object r1 = X.C1153710g1G.LIZJ(r9, r2, r1, r7)
                        org.json.JSONObject r5 = new org.json.JSONObject
                        r5.<init>()
                        goto L4a
                    L45:
                        r1 = r7
                        goto L3b
                    L47:
                        r3 = r7
                    L48:
                        r2 = r7
                        goto L2b
                    L4a:
                        java.lang.String r0 = "setting"
                        r5.put(r0, r1)     // Catch: org.json.JSONException -> L50
                        goto L65
                    L50:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.ug.sd.luc.api.js.br.LuckyDogGetSettingsInfoModule"
                        java.lang.String r2 = "handleGetSettingsInfo"
                        java.lang.String r1 = "org/json/JSONException"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.String r1 = "luckydog_js_tag"
                        java.lang.String r0 = r4.getMessage()
                        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.d(r1, r0)
                    L65:
                        java.lang.String r0 = ""
                        com.bytedance.sdk.bridge.model.BridgeResult r0 = com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt.getResult(r6, r5, r0)
                        r11.callback(r0)
                    L6e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1153670g1C.handleGetSettingsInfo(java.lang.String, java.lang.String, com.bytedance.sdk.bridge.model.IBridgeContext):void");
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g19
                @BridgeMethod("luckycatGetBatchSettingsInfo")
                public final void handleGetBatchSettingsInfo(@BridgeParam("activity_id") String str, @BridgeParam("keys") JSONArray jSONArray, @BridgeContext IBridgeContext iBridgeContext) {
                    if (iBridgeContext != null) {
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        ArrayList arrayListLIZ = C471690IUy.LIZ(jSONArray);
                        if (arrayListLIZ != null && !arrayListLIZ.isEmpty()) {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, C471690IUy.LIZIZ(str, arrayListLIZ), ""));
                        } else {
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "msg_is_null"));
                        }
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0gEo
                @BridgeMethod("luckycatSyncTokenToClipboard")
                public final void syncTokenToClipboard(@BridgeContext IBridgeContext iBridgeContext) {
                    if (iBridgeContext != null) {
                        TokenUnionSDK.syncTokenToClipboard();
                        iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, null, "success"));
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g7D
                @BridgeMethod("luckycatGetDogCommonParams")
                public final void getDogCommonParams(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                    JSONObject jSONObject;
                    if (iBridgeContext != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            HashMap map = new HashMap();
                            LuckyDogSDK.putCommonParams(map);
                            HashMap map2 = new HashMap();
                            for (Map.Entry entry : map.entrySet()) {
                                map2.put(entry.getKey(), entry.getValue());
                            }
                            if (!map2.containsKey("luckydog_settings_version")) {
                                C151U c151u = C151N.LIZ;
                                map2.put("luckydog_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC)));
                            }
                            if (!map2.containsKey("luckydog_static_settings_version")) {
                                C151U c151u2 = C151N.LIZ;
                                map2.put("luckydog_static_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC)));
                            }
                            if (!map2.containsKey("luckydog_dynamic_settings_version")) {
                                C151U c151u3 = C151N.LIZ;
                                map2.put("luckydog_dynamic_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC)));
                            }
                            if (!map2.containsKey("luckydog_polling_settings_version")) {
                                C151U c151u4 = C151N.LIZ;
                                map2.put("luckydog_polling_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.POLL)));
                            }
                            if (map2.containsKey("static_settings_version")) {
                                map2.remove("static_settings_version");
                            }
                            if (map2.containsKey("dynamic_settings_version")) {
                                map2.remove("dynamic_settings_version");
                            }
                            if (map2.containsKey("polling_settings_version")) {
                                map2.remove("polling_settings_version");
                            }
                            jSONObject2.put("dog_params", GsonProtectorUtils.toJson(new Gson(), map2));
                            try {
                                jSONObject = new JSONObject(map2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.js.br.LuckycatGetDogCommonParamsModule", "getDogCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            jSONObject2.put("dog_params_json", jSONObject);
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(1, jSONObject2, "success"));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.br.LuckycatGetDogCommonParamsModule", "getDogCommonParams", "org/json/JSONException", ProfileManager.VERSION);
                            LuckyDogLogger.e("LuckycatGetDogCommonParamsModule", e.getLocalizedMessage());
                            iBridgeContext.callback(LuckyDogBridgeUtilsKt.getResult(0, null, "fail"));
                        }
                    }
                }
            }, webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new C1161230gDO(), webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new C1161250gDQ(), webView);
            JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new C1157350g78(), webView);
        }
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            luckyDogTaskImpl.registerBridgeV3(webView, lifecycle);
        }
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.registerBridgeV3(webView, lifecycle);
        }
    }

    public static void startTaskTimer(String str, int i) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTaskTimer is called, sceneId = ");
        sb.append(str);
        sb.append(",durationSec = ");
        sb.append(i);
        LuckyDogLogger.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        if (luckyDogSDKApiManager.LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.startTaskTimer(str, i);
            }
        }
    }

    public static void onDeviceStatusChanged(int i, Bundle bundle) throws JSONException {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        float intExtra;
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver2;
        int intExtra2;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        HashMap map = new HashMap();
        map.put("type", "thermal");
        int i2 = bundle.getInt("status");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("compact_thermal_state", Integer.valueOf(Math.min(i2, 2)));
            jSONObject.putOpt("origin_thermal_state", Integer.valueOf(i2));
            Application application = luckyDogSDKApiManager.LIZIZ;
            int i3 = 0;
            if (application == null || (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null) {
                intExtra = -1.0f;
            } else {
                intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("temperature", 0) / 10.0f;
            }
            jSONObject.putOpt("real_thermal", Float.valueOf(intExtra));
            Application application2 = luckyDogSDKApiManager.LIZIZ;
            if (application2 != null && (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application2, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null && ((intExtra2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver2.getIntExtra("status", -1)) == 2 || intExtra2 == 5)) {
                i3 = 1;
            }
            jSONObject.putOpt("charging", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.man.luc1", "odevstacha1", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeviceStatusChanged state json  failed");
            sb.append(e.getMessage());
            LuckyDogLogger.e("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
        }
        map.put("state", jSONObject);
        Event event = new Event("luckycatDeviceStateChanged", System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("luckycatDeviceStateChangedscene: ");
        sb2.append(i);
        sb2.append("event:");
        sb2.append(event.toString());
        LuckyDogLogger.d("LuckyDogSDKApiManager", StringBuilderCache.release(sb2));
    }

    public static void showPendantInFrameLayout(FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendantInFrameLayout(frameLayout, layoutParams, -1, pendantStyle);
        }
    }

    public static void showPendantInFrameLayout(FrameLayout frameLayout, int i) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendantInFrameLayout(frameLayout, null, i, pendantStyle);
        }
    }

    public static void tryPauseDialogQueue(String str, String str2) {
        Object objCreateFailure;
        String queryParameter;
        int i;
        C152H c152h = C204944151f.LIZ;
        if (TextUtils.isEmpty(str)) {
            LuckyDogLogger.i("LuckyDogResourceManager", "needBlockPopupQueue schema is null");
            return;
        }
        if (!SchemaUtils.isProxySchema(str) && !C204944151f.LIZJ(str)) {
            LuckyDogLogger.i("LuckyDogResourceManager", "needBlockPopupQueue schema is not proxy schema");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            LuckyDogLogger.i("LuckyDogResourceManager", "isTinyPopUpSchema schema is null");
        } else {
            try {
                Uri uri = Uri.parse(str);
                if (uri == null || uri.isHierarchical()) {
                    try {
                        if (uri != null) {
                            queryParameter = uri.getQueryParameter("use_queue_args");
                        } else {
                            queryParameter = null;
                        }
                        objCreateFailure = new JSONObject(queryParameter);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "istin2pop1upsc", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    if (((JSONObject) objCreateFailure) != null) {
                        LuckyDogLogger.i("LuckyDogResourceManager", "needBlockPopupQueue isTinyPopUpSchema");
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "istin2pop1upsc", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogALog.e("LuckyDogResourceManager", "isTinyPopUpSchema Exception: " + e.getMessage());
            }
        }
        try {
            Uri uri2 = Uri.parse(str);
            if (uri2 == null) {
                return;
            }
            String queryParameter2 = uri2.getQueryParameter("block_popup_queue");
            String queryParameter3 = uri2.getQueryParameter("block_popup_queue_timeout");
            if (queryParameter2 == null || !Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION)) {
                return;
            }
            if (TextUtils.isEmpty(queryParameter3) || queryParameter3 == null || StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3) == null) {
                i = 10000;
            } else {
                i = Integer.parseInt(queryParameter3);
            }
            C204944151f.LJIIJ.sendEmptyMessageDelayed(1, i);
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            if (str2 == null) {
                str2 = "LuckyDogResourceManager.needBlockPopupQueue";
            }
            luckyDogSDKApiManager.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDialogQueuePaused enterFrom = ");
            sb.append(str2);
            LuckyDogALog.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
            luckyDogSDKApiManager.LJJII.set(true);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "needBlockPopupQueue", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogResourceManager", "needBlockPopupQueue error: " + e2.getMessage());
        }
    }

    public static void initWithCallback(Application application, LuckyDogConfig luckyDogConfig, ILuckyDogSDKInitCallback iLuckyDogSDKInitCallback) {
        LuckyDogSDKApiManager.getInstance().LIZLLL(application, luckyDogConfig, iLuckyDogSDKInitCallback);
    }

    public static void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
        LuckyDogSDKApiManager.getInstance().LJIIIIZZ(context, str, iOpenSchemaCallback);
    }

    public static boolean registerActivityStatus(String str, long j, IActivityStatusListener iActivityStatusListener) {
        LuckyActivityStageManager.INSTANCE.getClass();
        return LuckyActivityStageManager.LJIILLIIL(str, j, iActivityStatusListener);
    }

    public static void showPendant(Activity activity, FrameLayout.LayoutParams layoutParams, int i) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogSDKApiManager.LJIILJJIL(activity, layoutParams, i, pendantStyle);
    }

    public static boolean addShakeListener(String str, int i, IShakeListener iShakeListener) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            return luckyDogSDKImpl.addShakeListener(str, i, iShakeListener);
        }
        return false;
    }

    public static void backToPage(String str, int i, String str2) {
        LuckyDogSDKApiManager.getInstance().getClass();
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.backToPage(str, i, str2);
        }
    }

    public static void openLynxDialog(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        ILuckyCatLynxPopupService iLuckyCatLynxPopupService = (ILuckyCatLynxPopupService) UgServiceMgr.get(ILuckyCatLynxPopupService.class);
        if (iLuckyCatLynxPopupService != null) {
            if (luckyDogSDKApiManager.LJIJI && SchemaUtils.isLuckyDogContainerSchema(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openLynxDialog: ");
                sb.append(str);
                LuckyDogALog.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
                iLuckyCatLynxPopupService.showPopup(fragmentActivity, str, iLynxPopupCallback, true);
                return;
            }
            return;
        }
        LuckyDogALog.i("LuckyDogSDKApiManager", "luckyCatLynxPopupService is null");
    }

    public static void showPendantInFrameLayout(FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        PendantStyle pendantStyle = PendantStyle.NORMAL;
        luckyDogSDKApiManager.getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendantInFrameLayout(frameLayout, layoutParams, i, pendantStyle);
        }
    }

    public static ActivityStageBean getEntranceDataWitId(String str, String str2, String str3) {
        LuckyActivityStageManager.INSTANCE.getClass();
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (C204946151h.LIZ() && !LuckyActivityStageManager.i.get()) {
                LuckyDogLogger.i("LuckyActivityStageManager", "enable app launch optimize, try init dynamic settings from local in getEntranceDataWitId");
                LuckyActivityStageManager.LJIIJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEntranceDataWitId, entryId = ");
            sb.append(str);
            sb.append(", resourceId = ");
            sb.append(str2);
            sb.append(", cycleId = ");
            sb.append(str3);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
            synchronized (LuckyActivityStageManager.e) {
                ArrayList<ActivityStageBean> arrayList = LuckyActivityStageManager.e.get(str);
                if (arrayList != null) {
                    Iterator<ActivityStageBean> it = arrayList.iterator();
                    while (it.hasNext()) {
                        ActivityStageBean next = it.next();
                        if (Intrinsics.areEqual(next.LIZIZ, str2) && Intrinsics.areEqual(next.LIZJ, str3)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getEntranceDataWitId, data = ");
                            sb2.append(next);
                            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                            return next;
                        }
                    }
                }
                LuckyDogLogger.i("LuckyActivityStageManager", "getEntranceDataWitId null");
                return null;
            }
        }
        LuckyDogLogger.i("LuckyActivityStageManager", "getEntranceDataWitId entryId is null");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        r3 = r1.LJI;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage isActivityBlock(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager r0 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager.INSTANCE
            r0.getClass()
            if (r5 == 0) goto L78
            int r0 = r5.length()
            if (r0 == 0) goto L78
            if (r6 == 0) goto L78
            int r0 = r6.length()
            if (r0 == 0) goto L78
            com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage r3 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage.UNKNOWN
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean>> r4 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager.e
            monitor-enter(r4)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean>> r0 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager.e     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L75
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L46
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L75
        L28:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L46
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L75
            com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean r1 = (com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean) r1     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L75
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L28
            java.lang.String r0 = r1.LIZJ     // Catch: java.lang.Throwable -> L75
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L28
            com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage r3 = r1.LJI     // Catch: java.lang.Throwable -> L75
        L46:
            monitor-exit(r4)
            java.lang.String r2 = "LuckyActivityStageManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isActivityBlock, entryId = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", resourceId = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", cycleId = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", BK = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            return r3
        L75:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L78:
            java.lang.String r1 = "LuckyActivityStageManager"
            java.lang.String r0 = "isActivityBlock params is null"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage r3 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage.UNKNOWN
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK.isActivityBlock(java.lang.String, java.lang.String, java.lang.String):com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage");
    }

    public static LuckyActivityStage getActivityStage(String str, String str2, String str3) {
        ArrayList<ActivityStageBean> arrayList;
        LuckyActivityStage luckyActivityStage;
        LuckyActivityStageManager.INSTANCE.getClass();
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (C204946151h.LIZ() && !LuckyActivityStageManager.i.get()) {
                LuckyDogLogger.i("LuckyActivityStageManager", "enable app launch optimize, try init dynamic settings from local in getActivityStage");
                LuckyActivityStageManager.LJIIJ();
            }
            long jLJIIIIZZ = LuckyActivityStageManager.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getActivityStage, entryId = ");
            sb.append(str);
            sb.append(", resourceId = ");
            sb.append(str2);
            sb.append(", cycleId = ");
            sb.append(str3);
            sb.append(", ct = ");
            sb.append(jLJIIIIZZ);
            LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb));
            synchronized (LuckyActivityStageManager.e) {
                Set<String> setKeySet = LuckyActivityStageManager.e.keySet();
                Intrinsics.checkExpressionValueIsNotNull(setKeySet, "mSettingsStageMap.keys");
                for (String str4 : setKeySet) {
                    if (Intrinsics.areEqual(str4, str) && (arrayList = LuckyActivityStageManager.e.get(str4)) != null) {
                        Iterator<ActivityStageBean> it = arrayList.iterator();
                        while (it.hasNext()) {
                            ActivityStageBean next = it.next();
                            next.LJIIIZ = LuckyActivityStageManager.j.get();
                            if (Intrinsics.areEqual(next.LIZIZ, str2) && Intrinsics.areEqual(str3, next.LIZJ)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getActivityStage, rid = ");
                                sb2.append(str4);
                                sb2.append(", ct = ");
                                sb2.append(jLJIIIIZZ);
                                sb2.append(", st = ");
                                sb2.append(next.LIZLLL);
                                sb2.append(", et = ");
                                sb2.append(next.LJ);
                                LuckyDogLogger.i("LuckyActivityStageManager", StringBuilderCache.release(sb2));
                                if (next.LIZLLL > jLJIIIIZZ) {
                                    luckyActivityStage = LuckyActivityStage.NOT_STARTED;
                                } else if (next.LJ > jLJIIIIZZ) {
                                    luckyActivityStage = LuckyActivityStage.UNDERWAY;
                                } else {
                                    luckyActivityStage = LuckyActivityStage.FINISHED;
                                }
                                return luckyActivityStage;
                            }
                        }
                    }
                }
                if (LuckyActivityStageManager.j.get()) {
                    LuckyDogLogger.i("LuckyActivityStageManager", "getActivityStage, time failed");
                    return null;
                }
                LuckyDogLogger.i("LuckyActivityStageManager", "getActivityStage, unknown");
                return LuckyActivityStage.UNKNOWN;
            }
        }
        LuckyDogLogger.i("LuckyActivityStageManager", "getActivityStage params is null");
        return LuckyActivityStage.UNKNOWN;
    }

    public static void showTimerTaskPendant(String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (str != null && frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showTimerTaskPendant(str, frameLayout, layoutParams, i);
        }
    }

    public static void showTimerTaskPendantRobust(String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (str != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showTimerTaskPendantRobust(str, frameLayout, layoutParams, i);
        }
    }

    public static void checkIsCrossZoneUser(long j, CrossZoneUserType crossZoneUserType, boolean z, IHasActionCallback iHasActionCallback) {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        luckyDogSDKApiManager.getClass();
        LuckyDogLogger.i("LuckyDogSDKApiManager", "checkIsCrossZoneUser is called");
        if (luckyDogSDKApiManager.LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            LuckyDogTaskManager.INSTANCE.getClass();
            ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
            if (luckyDogTaskImpl != null) {
                luckyDogTaskImpl.checkIsCrossZoneUser(j, crossZoneUserType, z, iHasActionCallback);
            }
        }
    }

    public static void showPendantInFrameLayout(FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendantInFrameLayout(frameLayout, layoutParams, i, pendantStyle);
        }
    }

    public static void showPendant(Activity activity, FrameLayout.LayoutParams layoutParams, int i, PendantStyle pendantStyle) {
        LuckyDogSDKApiManager.getInstance().getClass();
        LuckyDogSDKApiManager.LJIILJJIL(activity, layoutParams, i, pendantStyle);
    }

    public static void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            DoActionManager.getInstance().doActionWithToken(str, str2, str3, jSONObject, iDoActionRequestCallback);
        } else {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "doActionWithToken, checkForbidden return false");
            iDoActionRequestCallback.onFailed(-1, "mode error");
        }
    }

    public static void doActionWithToken(String str, String str2, String str3, String str4, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
        if (LuckyDogSDKApiManager.getInstance().LJIILJJIL.get() && !LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            DoActionManager.getInstance().LIZ(str, str2, str3, str4, jSONObject, iDoActionRequestCallback);
        } else {
            LuckyDogLogger.i("LuckyDogSDKApiManager", "doActionWithToken, checkForbidden return false");
            iDoActionRequestCallback.onFailed(-1, "mode error");
        }
    }
}
