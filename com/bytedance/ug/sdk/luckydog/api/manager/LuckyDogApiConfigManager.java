package com.bytedance.ug.sdk.luckydog.api.manager;

import X.AnonymousClass1517;
import X.C1159320gAJ;
import X.InterfaceC1153250g0W;
import X.InterfaceC1159350gAM;
import X.InterfaceC1160300gBt;
import X.InterfaceC1161840gEN;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IBindDouyinCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILoginCallback;
import com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyABTestKeyConfigure;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogActionExecutorConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogPendantConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogTagHeaderConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogPrecisionFuseConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ShareInfo;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.model.AppInfo;
import com.bytedance.ug.sdk.luckydog.api.model.MonitorEvent;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import com.bytedance.ug.sdk.luckydog.api.util.ImmersedStatusBarHelper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.api.util.UrlUtils;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyDogApiConfigManager {
    public static volatile Application LIZ;
    public static Context LIZIZ;
    public static LuckyDogConfig LIZJ;
    public static ILuckyDogTagHeaderConfig LIZLLL;
    public static ILuckyDogAccountConfig LJ;
    public static ILuckyDogAppConfig LJFF;
    public static AppExtraConfig LJI;
    public static ILuckyDogClipboardConfig LJII;
    public static ILuckyDogEventConfig LJIIIIZZ;
    public static ILuckyDogNetworkConfig LJIIIZ;
    public static ILuckyDogPendantConfig LJIIJ;
    public static AnonymousClass1517 LJIIJJI;
    public static ILuckyABTestKeyConfigure LJIIL;
    public static ILuckyShareConfig LJIILIIL;
    public static ILuckyDogActionExecutorConfig LJIILJJIL;
    public static InterfaceC1153250g0W LJIILL;
    public static boolean LJIILLIIL;
    public static boolean LJIIZILJ;
    public static ILuckyDogPrecisionFuseConfig LJIJ;
    public static InterfaceC1161840gEN LJIJI;
    public static int LJIJJ;
    public static int LJJ;
    public static final LuckyDogApiConfigManager INSTANCE = new LuckyDogApiConfigManager();
    public static String LJIJJLI = "";
    public static String LJIL = "";

    public final AppExtraConfig getAppExtraConfig() {
        return LJI;
    }

    public final boolean isDebug() {
        return LJIILLIIL;
    }

    public static boolean LIZ() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.isEnableCrossZoneCheck();
        }
        return false;
    }

    public final boolean enableContainer() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.enableContainer();
        }
        return false;
    }

    public final boolean enableDogSchemaInterceptor() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.enableDogSchemaInterceptor();
        }
        return false;
    }

    public final int getAppId() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.getAppId();
        }
        return LJIJJ;
    }

    public final AppInfo getAppInfo() {
        AppInfo appInfo;
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null && (appInfo = appExtraConfig.getAppInfo()) != null) {
            return appInfo;
        }
        return null;
    }

    public final List<String> getClipBoardText() {
        ILuckyDogClipboardConfig iLuckyDogClipboardConfig = LJII;
        if (iLuckyDogClipboardConfig != null) {
            return iLuckyDogClipboardConfig.getClipBoardText();
        }
        return null;
    }

    public final String getDeviceId() {
        String deviceId;
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null && (deviceId = iLuckyDogAppConfig.getDeviceId()) != null) {
            return deviceId;
        }
        return "";
    }

    public final Integer getGeckoEnvType() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return Integer.valueOf(appExtraConfig.getGeckoEnvType());
        }
        return null;
    }

    public final String getGeckoPpeEvn() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.getGeckoPpeEvn();
        }
        return null;
    }

    public final String getMonitorHost() {
        String monitorHost;
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null && (monitorHost = appExtraConfig.getMonitorHost()) != null) {
            return monitorHost;
        }
        return "";
    }

    public final String getPpeEvn() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.getPpeEvn();
        }
        return null;
    }

    public final int getUpdateVersionCode() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.getUpdateVersionCode();
        }
        return 0;
    }

    public final boolean isAutoDownloadAppInMarket() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.isAutoDownloadInMarket();
        }
        return false;
    }

    public final boolean isBasicMode() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.isBasicMode();
        }
        return false;
    }

    public final boolean isFeedTabSelected() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.isFeedTabSelected();
        }
        return false;
    }

    public final boolean isForbidGlobalShake() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.isForbidGlobalShake();
        }
        return false;
    }

    public final boolean isForbidTabView() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.isForbidTabView();
        }
        return false;
    }

    public final boolean isForbidden() {
        if (!isTeenMode() && !isBasicMode()) {
            return false;
        }
        return true;
    }

    public final boolean isLogin() {
        ILuckyDogAccountConfig iLuckyDogAccountConfig = LJ;
        if (iLuckyDogAccountConfig != null) {
            return iLuckyDogAccountConfig.isLogin();
        }
        return false;
    }

    public final boolean isLynxLoaded() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.isLynxLoaded();
        }
        return false;
    }

    public final boolean isOverSea() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.isOverSea();
        }
        return false;
    }

    public final boolean isPendantInflateFromApplication() {
        AppExtraConfig appExtraConfig = LJI;
        if (appExtraConfig != null) {
            return appExtraConfig.isPendantInflateFromApplication();
        }
        return false;
    }

    public final boolean isTaskTabSelected() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.isTaskTabSelected();
        }
        return false;
    }

    public final boolean isTeenMode() {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.isTeenMode();
        }
        return false;
    }

    public final Application getApplication() {
        Application application = LIZ;
        if (application == null) {
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            return luckyDogSDKApiManager.getApplication();
        }
        return application;
    }

    public final String getDeviceUniqueId() {
        InterfaceC1160300gBt interfaceC1160300gBt;
        InterfaceC1159350gAM interfaceC1159350gAM;
        String strLIZ;
        LuckyDogConfig luckyDogConfig = LIZJ;
        if (luckyDogConfig == null || (interfaceC1160300gBt = luckyDogConfig.LJIILJJIL) == null || (interfaceC1159350gAM = ((C1159320gAJ) interfaceC1160300gBt).LIZ) == null || (strLIZ = interfaceC1159350gAM.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public final String getSecUid() {
        String secUid;
        String secUid2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config secUserId = ");
        ILuckyDogAccountConfig iLuckyDogAccountConfig = LJ;
        if (iLuckyDogAccountConfig != null) {
            secUid = iLuckyDogAccountConfig.getSecUid();
        } else {
            secUid = null;
        }
        sb.append(secUid);
        sb.append(", mSecUserId = ");
        sb.append(LJIL);
        LuckyDogLogger.i("LuckyDogApiConfigManager", StringBuilderCache.release(sb));
        ILuckyDogAccountConfig iLuckyDogAccountConfig2 = LJ;
        if (iLuckyDogAccountConfig2 != null && (secUid2 = iLuckyDogAccountConfig2.getSecUid()) != null) {
            return secUid2;
        }
        return LJIL;
    }

    public final String getUserId() {
        String userId;
        String userId2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config userId = ");
        ILuckyDogAccountConfig iLuckyDogAccountConfig = LJ;
        if (iLuckyDogAccountConfig != null) {
            userId = iLuckyDogAccountConfig.getUserId();
        } else {
            userId = null;
        }
        sb.append(userId);
        sb.append(", mUserId = ");
        sb.append(LJIJJLI);
        LuckyDogLogger.i("LuckyDogApiConfigManager", StringBuilderCache.release(sb));
        ILuckyDogAccountConfig iLuckyDogAccountConfig2 = LJ;
        if (iLuckyDogAccountConfig2 != null && (userId2 = iLuckyDogAccountConfig2.getUserId()) != null) {
            return userId2;
        }
        return LJIJJLI;
    }

    public final Context getAppContext() {
        Context application = LIZIZ;
        if (application == null) {
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            application = luckyDogSDKApiManager.getApplication();
        }
        if (application == null) {
            application = null;
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return (Application) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.man.LuckyDogApiConfigManager", "getContext", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return application;
    }

    public final String getTaskAwardUrl() {
        String strRelease;
        if (LJIIIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            ILuckyDogNetworkConfig iLuckyDogNetworkConfig = LJIIIZ;
            if (iLuckyDogNetworkConfig == null) {
                Intrinsics.throwNpe();
            }
            String host = iLuckyDogNetworkConfig.getHost();
            host.toString();
            sb.append(host);
            sb.append("/");
            ILuckyDogNetworkConfig iLuckyDogNetworkConfig2 = LJIIIZ;
            if (iLuckyDogNetworkConfig2 == null) {
                Intrinsics.throwNpe();
            }
            sb.append(iLuckyDogNetworkConfig2.getUrlPrefix());
            sb.append("/");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getUrlRequestVersion:");
            sb2.append("v1");
            LuckyDogLogger.d("LuckyDogApiConfigManager", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getUrlRequestVersion:");
            sb3.append("v1");
            LuckyDogALog.i("LuckyDogApiConfigManager", StringBuilderCache.release(sb3));
            sb.append("v1");
            sb.append("/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        return Intrinsics.stringPlus(UrlUtils.replaceBoeHost(strRelease), "task/done/");
    }

    public final void bindDouyin(IBindDouyinCallback iBindDouyinCallback) {
        ILuckyDogAccountConfig iLuckyDogAccountConfig = LJ;
        if (iLuckyDogAccountConfig != null) {
            iLuckyDogAccountConfig.bindDouyin(iBindDouyinCallback);
        }
    }

    public final void execute(Runnable runnable) {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            iLuckyDogAppConfig.execute(runnable);
        }
    }

    public final void onMonitorEvent(MonitorEvent monitorEvent) {
        ILuckyDogEventConfig iLuckyDogEventConfig = LJIIIIZZ;
        if (iLuckyDogEventConfig != null) {
            iLuckyDogEventConfig.onMonitorEvent(monitorEvent);
        }
    }

    public final boolean isMainActivity(Activity activity) {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.isMainActivity(activity);
        }
        return false;
    }

    public final void saveImageToAlbum(String str, String str2) {
        ILuckyShareConfig iLuckyShareConfig = LJIILIIL;
        if (iLuckyShareConfig != null) {
            iLuckyShareConfig.saveImageToAlbum(str, str2);
        }
    }

    public final AbsLuckyDogPendantView getPendantView(Context context, PendantModel pendantModel) {
        AbsLuckyDogPendantView absLuckyDogPendantViewLIZLLL;
        ILuckyDogPendantConfig iLuckyDogPendantConfig = LJIIJ;
        if (iLuckyDogPendantConfig != null && (absLuckyDogPendantViewLIZLLL = iLuckyDogPendantConfig.LIZLLL()) != null) {
            return absLuckyDogPendantViewLIZLLL;
        }
        return null;
    }

    public final void onSecurityEvent(final int i, final String str) {
        execute(new Runnable() { // from class: X.0g9m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ILuckyDogEventConfig iLuckyDogEventConfig = LuckyDogApiConfigManager.LJIIIIZZ;
                    if (iLuckyDogEventConfig != null) {
                        iLuckyDogEventConfig.onSecurityEvent(i, str);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckyDogApiConfigManager$onSecurityEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyDogApiConfigManager", th.getLocalizedMessage());
                }
            }
        });
    }

    public final boolean openHostSchema(Context context, String str) {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.openSchema(context, str);
        }
        return false;
    }

    public final boolean saveShareTokenContent(Context context, String str) {
        ILuckyShareConfig iLuckyShareConfig = LJIILIIL;
        if (iLuckyShareConfig != null) {
            return iLuckyShareConfig.saveShareTokenContent(context, str);
        }
        return false;
    }

    public final boolean share(Activity activity, ShareInfo shareInfo) {
        ILuckyShareConfig iLuckyShareConfig = LJIILIIL;
        if (iLuckyShareConfig != null) {
            return iLuckyShareConfig.share(activity, shareInfo);
        }
        return false;
    }

    public final void putCommonParams(Map<String, String> map, boolean z) {
        String str;
        if (map == null) {
            return;
        }
        ILuckyDogNetworkConfig iLuckyDogNetworkConfig = LJIIIZ;
        if (iLuckyDogNetworkConfig != null) {
            iLuckyDogNetworkConfig.putCommonParams(map, z);
        }
        if (!map.containsKey("device_id") || TextUtils.isEmpty(map.get("device_id"))) {
            map.put("device_id", getDeviceId());
        }
        map.put("luckydog_api_verison", LuckyDogUtils.getLuckyDogApiVersionName());
        map.put("luckydog_sdk_verison", LuckyDogUtils.getLuckyDogSdkVersionName());
        map.put("luckycat_version_name", LuckyDogUtils.getLuckyDogSdkVersionName());
        if (isTeenMode()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_teen_mode", str);
        int statusBarHeight = LJJ;
        if (statusBarHeight <= 0) {
            statusBarHeight = ImmersedStatusBarHelper.getStatusBarHeight(LIZIZ, false);
            LJJ = statusBarHeight;
        }
        map.put("status_bar_height", String.valueOf(statusBarHeight));
        if (!map.containsKey("aid") || TextUtils.isEmpty(map.get("aid"))) {
            map.put("aid", String.valueOf(getAppId()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String addCommonParams(java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager.addCommonParams(java.lang.String, boolean):java.lang.String");
    }

    public final void openHostSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            iLuckyDogAppConfig.openSchema(context, str, iOpenSchemaCallback);
        }
    }

    public final void saveBitmapToAlbum(Bitmap bitmap, String str, ISaveBitmapCallBack iSaveBitmapCallBack) {
        ILuckyShareConfig iLuckyShareConfig = LJIILIIL;
        if (iLuckyShareConfig != null) {
            iLuckyShareConfig.saveBitmapToAlbum(bitmap, str, iSaveBitmapCallBack);
        }
    }

    public final boolean openLynxPageWithInitData(Context context, String str, JSONObject jSONObject) {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            return iLuckyDogAppConfig.openLynxPageWithInitData(context, str, jSONObject);
        }
        return false;
    }

    public final void onALogEvent(int i, String str, String str2) {
        ILuckyDogEventConfig iLuckyDogEventConfig = LJIIIIZZ;
        if (iLuckyDogEventConfig != null) {
            iLuckyDogEventConfig.onALogEvent(i, str, str2, null);
        } else {
            LIZIZ(i, str, str2, null);
        }
    }

    public final void goToTaskTab(Activity activity, String str, String str2, String str3) {
        ILuckyDogAppConfig iLuckyDogAppConfig = LJFF;
        if (iLuckyDogAppConfig != null) {
            iLuckyDogAppConfig.goToTaskTab(activity, str, str2, str3);
        }
    }

    public final void login(Activity activity, String str, String str2, ILoginCallback iLoginCallback) {
        ILuckyDogAccountConfig iLuckyDogAccountConfig = LJ;
        if (iLuckyDogAccountConfig != null) {
            iLuckyDogAccountConfig.login(activity, str, str2, iLoginCallback);
        }
    }

    public final void onALogEvent(int i, String str, String str2, Throwable th) {
        ILuckyDogEventConfig iLuckyDogEventConfig = LJIIIIZZ;
        if (iLuckyDogEventConfig != null) {
            iLuckyDogEventConfig.onALogEvent(i, str, str2, th);
        } else {
            LIZIZ(i, str, str2, th);
        }
    }

    public static void LIZIZ(int i, String str, String str2, Throwable th) {
        try {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                ALog.i(str, str2);
                                return;
                            } else {
                                ALog.e(str, str2, th);
                                return;
                            }
                        }
                        ALog.w(str, str2, th);
                        return;
                    }
                    ALog.i(str, str2);
                    return;
                }
                ALog.d(str, str2);
                return;
            }
            ALog.v(str, str2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.man.LuckyDogApiConfigManager", "onDefaultALog", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
