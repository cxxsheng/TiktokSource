package com.bytedance.aweme.smart_client_api;

import X.C13E3;
import X.C13WL;
import Y.ACallableS17S1100000_27;
import Y.ACallableS6S2000000_27;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.aweme.smart_client_api.IArtSorterService;
import com.bytedance.aweme.smart_client_api.IHostSettingsCallback;
import com.bytedance.aweme.smart_client_api.SmartClientDeviceConfig;
import com.bytedance.aweme.smart_client_api.SmartClientLiteModeConfig;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam;
import com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.aweme.smart_client_api.storage.CleanType;
import com.bytedance.aweme.smart_client_api.utils.IHostUidCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.PitayaProxy;
import com.bytedance.pitaya.api.bean.PTYCleanStrategy;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartClientManager {
    public static JSONObject curJSON;
    public static JsonObject curJson;
    public static volatile boolean isInitSmartClient;
    public static ISmartClientService mService;
    public static final SmartClientManager INSTANCE = new SmartClientManager();
    public static final Map<Integer, String> errorMsgMapping = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "成功"), TuplesKt.to(1, "端智能开关没打开"), TuplesKt.to(2, "端智能插件未初始化"), TuplesKt.to(3, "端智能插件初始化失败"), TuplesKt.to(4, "此渠道不支持扫码调试"));
    public static final C13WL mDefaultService = new ISmartClientService() { // from class: X.13WL
        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final boolean notifyPitayaDeviceStatus(int i) {
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : notifyPitayaDeviceStatus");
            return false;
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final JSONObject queryBusinessInfo(String businessName) {
            Intrinsics.checkNotNullParameter(businessName, "businessName");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : queryBusinessInfo");
            return null;
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final int setDebugWebSocketUrl(String socketUrl) {
            Intrinsics.checkNotNullParameter(socketUrl, "socketUrl");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : setDebugWebSocketUrl");
            return 3;
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void unregisterAttributeProvider(String businessKey) {
            Intrinsics.checkNotNullParameter(businessKey, "businessKey");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : unregisterAttributeProvider");
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void appLogEvent(String str, JSONObject jSONObject) {
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : appLogEvent");
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void registerAttributeProvider(String businessKey, Function1<? super String, String> provider) {
            Intrinsics.checkNotNullParameter(businessKey, "businessKey");
            Intrinsics.checkNotNullParameter(provider, "provider");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : registerAttributeProvider");
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void setAppLogTaskCallback(String businessName, SmartClientTaskResultCallback appLogTaskCallback) {
            Intrinsics.checkNotNullParameter(businessName, "businessName");
            Intrinsics.checkNotNullParameter(appLogTaskCallback, "appLogTaskCallback");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : setAppLogTaskCallback");
        }

        @Override // com.bytedance.aweme.smart_client_api.IArtSorterService
        public final IArtSorterService.ArtSorterConfig registerArtSorterConfig(String aid, String serviceName, IArtSorterService.ArtServiceType serviceType) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
            Intrinsics.checkNotNullParameter(serviceType, "serviceType");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : registerArtSorterConfig");
            return null;
        }

        @Override // com.bytedance.aweme.smart_client_api.IArtSorterService
        public final void runArtSorter(IArtSorterService.ArtSorterConfig config, Object data, JSONObject jSONObject, PTYTaskResultCallback resultCallback) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : runArtSorter");
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void runPackageByBusinessName(String businessName, String str, SmartClientPackageExtraParam extParam, SmartClientTaskResultCallback resultCallback) {
            Intrinsics.checkNotNullParameter(businessName, "businessName");
            Intrinsics.checkNotNullParameter(extParam, "extParam");
            Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : runPackageByBusinessName");
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void appLogEvent(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : appLogEvent");
        }

        @Override // com.bytedance.aweme.smart_client_api.ISmartClientService
        public final void init(SmartClientDeviceConfig config, Application application, int i, boolean z, SmartClientLiteModeConfig smartClientLiteModeConfig, IHostUidCallback uidCallback, IHostSettingsCallback settingsCallback, PTYSetupCallback setupCallback) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(uidCallback, "uidCallback");
            Intrinsics.checkNotNullParameter(settingsCallback, "settingsCallback");
            Intrinsics.checkNotNullParameter(setupCallback, "setupCallback");
            SmartClientLog.INSTANCE.i("SmartClientManager", "mDefaultService : init");
        }
    };

    public final boolean getInitSmartClient() {
        return isInitSmartClient;
    }

    private final String getDeviceName() {
        String str = Build.DEVICE;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".0");
        return StringBuilderCache.release(sb);
    }

    private final ISmartClientService getService() {
        ISmartClientService iSmartClientService = mService;
        if (iSmartClientService != null) {
            Intrinsics.checkNotNull(iSmartClientService, "null cannot be cast to non-null type com.bytedance.aweme.smart_client_api.ISmartClientService");
            return iSmartClientService;
        }
        initService();
        if (mService != null) {
            SmartClientLog.INSTANCE.i("SmartClientManager", "getService: mService != null ");
            ISmartClientService iSmartClientService2 = mService;
            Intrinsics.checkNotNull(iSmartClientService2, "null cannot be cast to non-null type com.bytedance.aweme.smart_client_api.ISmartClientService");
            return iSmartClientService2;
        }
        SmartClientLog.INSTANCE.e("SmartClientManager", "getService: mService == null  mDefaultService ");
        return mDefaultService;
    }

    private final void initService() {
        ISmartClientService iSmartClientService;
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.aweme.smart_client_plugin.SmartClientPlugin").getConstructor(new Class[0]);
            Intrinsics.checkNotNullExpressionValue(constructor, "getConstructor(...)");
            Object objNewInstance = constructor.newInstance(new Object[0]);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            if (objNewInstance instanceof ISmartClientService) {
                SmartClientLog.INSTANCE.i("SmartClientManager", "initService: obj is ISmartClientService ");
                iSmartClientService = (ISmartClientService) objNewInstance;
            } else {
                SmartClientLog.INSTANCE.e("SmartClientManager", "initService: obj not is ISmartClientService ");
                iSmartClientService = null;
            }
            mService = iSmartClientService;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.aw.sma1.SmartClientManager", "inser", "java/lang/Throwable", ProfileManager.VERSION);
            SmartClientLog.INSTANCE.e("SmartClientManager", "initService: catch ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final String getSmartClientErrorMsgByCode(int i) {
        String str = errorMsgMapping.get(Integer.valueOf(i));
        if (str == null) {
            return "Unrecognized error code.";
        }
        return str;
    }

    @Deprecated(message = "该方法已经废弃", replaceWith = @ReplaceWith(expression = "PitayaCoreFactory.getCore().removeMessageHandler()", imports = {"方法参数参考文档https://bytedance.feishu.cn/wiki/wikcnvu4RpLQGOA0IXOeBXZlzIa"}))
    public final void unregisterAttributeProvider(String businessKey) {
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.i("SmartClientManager", "unregisterAttributeProvider : isOpenSmartClient = false");
        } else {
            getService().unregisterAttributeProvider(businessKey);
        }
    }

    public final boolean notifyPitayaDeviceStatus(int i) {
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "notifyPitayaDeviceStatus : isOpenSmartClient = false");
            return false;
        }
        if (!isInitSmartClient) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "notifyPitayaDeviceStatus : isInitSmartClient = false");
            return false;
        }
        return getService().notifyPitayaDeviceStatus(i);
    }

    public final int setDebugWebSocketUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "setDebugWebSocketUrl : isOpenSmartClient = false");
            return 1;
        }
        if (!isInitSmartClient) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "setDebugWebSocketUrl : isInitSmartClient = false");
            return 2;
        }
        return getService().setDebugWebSocketUrl(url);
    }

    @Deprecated(message = "该方法已经废弃", replaceWith = @ReplaceWith(expression = "PitayaCoreFactory.getCore().queryPackage()", imports = {"方法参数参考文档https://bytedance.feishu.cn/wiki/wikcnvu4RpLQGOA0IXOeBXZlzIa"}))
    public final JSONObject queryBusinessInfo(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "queryBusinessInfo : isOpenSmartClient = false");
            return null;
        }
        if (!isInitSmartClient) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "queryBusinessInfo : isInitSmartClient = false");
            return null;
        }
        JSONObject jSONObjectQueryBusinessInfo = getService().queryBusinessInfo(businessName);
        SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryBusinessInfo :businessName = ");
        sb.append(businessName);
        sb.append(" , queryBusinessInfo = ");
        sb.append(jSONObjectQueryBusinessInfo);
        smartClientLog.i("SmartClientManager", StringBuilderCache.release(sb));
        return jSONObjectQueryBusinessInfo;
    }

    public final void cleanStorage(CleanType type, final C13E3 callback) {
        PTYCleanStrategy pTYCleanStrategy;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(appContextManager.getAppId()));
        Context applicationContext = appContextManager.getApplicationContext();
        if (type == CleanType.NORMAL_CLEAN) {
            pTYCleanStrategy = PTYCleanStrategy.Low;
        } else {
            pTYCleanStrategy = PTYCleanStrategy.Critical;
        }
        core.cleanStorage(applicationContext, pTYCleanStrategy, new PTYNormalCallback() { // from class: com.bytedance.aweme.smart_client_api.SmartClientManager.cleanStorage.1
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cleanStorage:");
                sb.append(z);
                sb.append(", ");
                sb.append(pTYError);
                smartClientLog.i("SmartClientManager", StringBuilderCache.release(sb));
                C13E3 c13e3 = callback;
                String.valueOf(pTYError);
                c13e3.LIZ(z);
            }
        });
    }

    public final void onAppLogEvent(String str, JSONObject jSONObject) {
        if (!isInitSmartClient) {
            if (str != null) {
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    Task.callInBackground(new ACallableS17S1100000_27(jSONObject, str, 0));
                    return;
                } else {
                    PitayaProxy.onAppLogEvent(str, jSONObject);
                    return;
                }
            }
            return;
        }
        getService().appLogEvent(str, jSONObject);
    }

    @Deprecated(message = "该方法已经废弃", replaceWith = @ReplaceWith(expression = "PitayaCoreFactory.getCore().registerMessageHandler()", imports = {"方法参数参考文档https://bytedance.feishu.cn/wiki/wikcnvu4RpLQGOA0IXOeBXZlzIa"}))
    public final void registerAttributeProvider(String businessKey, Function1<? super String, String> provider) {
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "registerAttributeProvider : isOpenSmartClient = false");
        } else {
            getService().registerAttributeProvider(businessKey, provider);
        }
    }

    public final IArtSorterService.ArtSorterConfig registerArtSorterConfig(String aid, String serviceName, IArtSorterService.ArtServiceType serviceType) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "registerArtSorterConfig : isOpenSmartClient = false");
            return null;
        }
        return getService().registerArtSorterConfig(aid, serviceName, serviceType);
    }

    public final void runArtSorter(IArtSorterService.ArtSorterConfig config, Object data, JSONObject jSONObject, PTYTaskResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "runArtSorter : isOpenSmartClient = false");
            return;
        }
        if (!isInitSmartClient) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "runArtSorter : isInitSmartClient = false");
        }
        getService().runArtSorter(config, data, jSONObject, resultCallback);
    }

    @Deprecated(message = "该方法已经废弃", replaceWith = @ReplaceWith(expression = "PitayaCoreFactory.getCore().runTask()", imports = {"方法参数参考文档https://bytedance.feishu.cn/wiki/wikcnvu4RpLQGOA0IXOeBXZlzIa"}))
    public final void runPackageByBusinessName(String businessName, String str, SmartClientPackageExtraParam extParam, SmartClientTaskResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(extParam, "extParam");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "runPackageByBusinessName : isOpenSmartClient = false");
        } else if (!isInitSmartClient) {
            SmartClientLog.INSTANCE.w("SmartClientManager", "runPackageByBusinessName : isInitSmartClient = false");
        } else {
            getService().runPackageByBusinessName(businessName, str, extParam, resultCallback);
        }
    }

    public final void initSmartClientSDK(Application application, String appVersion, String channel, String deviceId, IHostUidCallback uidCallback, SmartClientLiteModeConfig smartClientLiteModeConfig) {
        PTYCleanStrategy pTYCleanStrategy;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(uidCallback, "uidCallback");
        String osVersion = getOsVersion();
        String deviceName = getDeviceName();
        boolean zIsDeepCleanDowngrade = FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade();
        boolean zUltraLowAvailStorage = FileCacheManagerServiceImpl.LJIIJ().ultraLowAvailStorage();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String strValueOf = String.valueOf(appContextManager.getAppId());
        String appName = appContextManager.getAppName();
        if (zIsDeepCleanDowngrade) {
            pTYCleanStrategy = PTYCleanStrategy.Critical;
        } else if (zUltraLowAvailStorage) {
            pTYCleanStrategy = PTYCleanStrategy.Low;
        } else {
            pTYCleanStrategy = PTYCleanStrategy.Normal;
        }
        SmartClientDeviceConfig smartClientDeviceConfig = new SmartClientDeviceConfig(strValueOf, appName, osVersion, deviceName, appVersion, channel, deviceId, pTYCleanStrategy);
        SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initSmartClientSDK: configosVersion = ");
        sb.append(osVersion);
        sb.append(" , deviceName =  ");
        sb.append(deviceName);
        sb.append(" , appVersion = ");
        sb.append(appVersion);
        sb.append(" , channel = ");
        sb.append(channel);
        smartClientLog.i("SmartClientManager", StringBuilderCache.release(sb));
        getService().init(smartClientDeviceConfig, application, 4, true, smartClientLiteModeConfig, uidCallback, new IHostSettingsCallback() { // from class: X.13WM
            @Override // com.bytedance.aweme.smart_client_api.IHostSettingsCallback
            public final JSONObject getSettings(String key) throws JSONException {
                Intrinsics.checkNotNullParameter(key, "key");
                if (Intrinsics.areEqual(key, "pitaya_general_settings")) {
                    JsonObject jsonObjectLIZ = C1137100faT.LIZ().LIZ();
                    if (SmartClientExperiment.INSTANCE.isOpenSmartClientSettingsJSONOpt()) {
                        if (Intrinsics.areEqual(jsonObjectLIZ, SmartClientManager.curJson)) {
                            return SmartClientManager.curJSON;
                        }
                        SmartClientManager.curJson = jsonObjectLIZ;
                        JSONObject jSONObjectPut = new JSONObject().put(MiPushMessage.KEY_CONTENT, FastJSONObject.LIZIZ(jsonObjectLIZ));
                        SmartClientManager.curJSON = jSONObjectPut;
                        return jSONObjectPut;
                    }
                    return new JSONObject().put(MiPushMessage.KEY_CONTENT, FastJSONObject.LIZIZ(jsonObjectLIZ));
                }
                return null;
            }
        }, new PTYSetupCallback() { // from class: com.bytedance.aweme.smart_client_api.SmartClientManager.initSmartClientSDK.2
            @Override // com.bytedance.pitaya.api.PTYSetupCallback
            public void onResult(boolean z, PTYError pTYError) {
                SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                SmartClientManager.isInitSmartClient = true;
            }
        });
        smartClientLog.i("SmartClientManager", "initSmartClientSDK: init()");
    }

    public final void onAppLogEvent(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
        if (!isInitSmartClient) {
            if (str2 != null) {
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    Task.callInBackground(new ACallableS6S2000000_27(str2, str4, 0));
                    return;
                } else {
                    PitayaProxy.onAppLogEvent(str2, str4);
                    return;
                }
            }
            return;
        }
        getService().appLogEvent(str, str2, str3, j, j2, z, str4);
    }
}
