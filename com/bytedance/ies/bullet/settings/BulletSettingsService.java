package com.bytedance.ies.bullet.settings;

import X.InterfaceC1523220pdF;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.settings.ForestSettingsConfig;
import com.bytedance.ies.bullet.base.storage.LocalStorage;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.settings.BulletSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsNetwork;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.ResourceLoaderSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.SettingsResponse;
import com.bytedance.ies.bullet.settings.data.IBulletSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.LazyConfig;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.RequestService;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletSettingsService extends BaseBulletService implements IBulletSettingsService {
    public BulletSettingsConfig a;
    public final ContextProviderFactory b;
    public InterfaceC1523220pdF c;

    @Override // com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService
    public final BulletSettingsConfig getConfig() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService
    public final void checkUpdate() {
        IndividualManager.obtainManager("Bullet").updateSettings(true);
    }

    @Override // com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService
    public final void setConfig(BulletSettingsConfig bulletSettingsConfig) {
        Intrinsics.checkNotNullParameter(bulletSettingsConfig, "<set-?>");
        this.a = bulletSettingsConfig;
    }

    @Override // com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService
    public <T> T obtainSettings(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            t2 = (T) this.b.provideInstance(clazz);
            Result.m1866constructorimpl(t2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.set1.bul35", "obtset1", "java/lang/Throwable", ProfileManager.VERSION);
            t2 = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(t2);
        }
        if (Result.m1872isFailureimpl(t2)) {
            return null;
        }
        return t2;
    }

    public BulletSettingsService(BulletSettingsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = new ContextProviderFactory();
        IndividualManager.obtainManager("Bullet").init(new LazyConfig() { // from class: X.0qML
            @Override // com.bytedance.news.common.settings.LazyConfig
            public final SettingsConfig create() {
                SettingsConfig.Builder builder = new SettingsConfig.Builder();
                builder.context(BulletEnv.Companion.getInstance().getApplication());
                builder.updateInterval(3600000L);
                builder.requestService(new RequestService(this.LIZ.a) { // from class: X.0qMJ
                    public final BulletSettingsConfig LIZ;
                    public String LIZIZ;

                    @Override // com.bytedance.news.common.settings.api.RequestService
                    public final Response request() {
                        String string;
                        String bodyString;
                        JSONObject jSONObjectOptJSONObject;
                        JSONObject jSONObjectOptJSONObject2;
                        SharedPreferences.Editor editorEdit;
                        SharedPreferences.Editor editorPutString;
                        BulletLogger.INSTANCE.onLog("SettingsRequestServiceImpl:startRequest", LogLevel.I);
                        Application application = BulletEnv.Companion.getInstance().getApplication();
                        StringBuilder sb = new StringBuilder("https://is.snssdk.com/service/settings/v3/");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("?aid=");
                        sb2.append(this.LIZ.getAppInfo().getAppId());
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("&app_version=");
                        sb3.append(this.LIZ.getAppInfo().LIZIZ);
                        sb.append(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("&iid=");
                        sb4.append(this.LIZ.getAppInfo().getInstallId());
                        sb.append(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("&device_id=");
                        sb5.append(this.LIZ.getAppInfo().getDid());
                        sb.append(StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("&channel=");
                        sb6.append(this.LIZ.getAppInfo().getChannel());
                        sb.append(StringBuilderCache.release(sb6));
                        sb.append("&device_platform=android&version_code=9.2.0&caller_name=Bullet");
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("&ctx_infos=");
                        sb7.append(this.LIZIZ);
                        sb.append(StringBuilderCache.release(sb7));
                        if (application != null) {
                            try {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("&resolution=");
                                BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
                                sb8.append(bulletDeviceUtils.getScreenWidth(application));
                                sb8.append('*');
                                sb8.append(bulletDeviceUtils.getScreenHeight(application));
                                sb.append(StringBuilderCache.release(sb8));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.bul.set1.set20", "re", "java/lang/Throwable", ProfileManager.VERSION);
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("exception happens when append resolution, e=");
                                sb9.append(th.getMessage());
                                hybridLogger.e("SettingsRequestServiceImpl", StringBuilderCache.release(sb9), null, null);
                            }
                        }
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("&os_version=");
                        sb10.append(Build.VERSION.SDK_INT);
                        sb.append(StringBuilderCache.release(sb10));
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("&device_type=");
                        sb11.append(BulletDeviceUtils.INSTANCE.getModel());
                        sb.append(StringBuilderCache.release(sb11));
                        Lazy lazy = LocalStorage.LIZ;
                        Lazy lazy2 = LocalStorage.LIZ;
                        SharedPreferences sharedPreferences = (SharedPreferences) lazy2.getValue();
                        if (sharedPreferences == null || (string = sharedPreferences.getString("settings_time", null)) == null) {
                            string = "0";
                        }
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("&settings_time=");
                        sb12.append(string);
                        sb.append(StringBuilderCache.release(sb12));
                        BulletLogger bulletLogger = BulletLogger.INSTANCE;
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("SettingsRequestServiceImpl:startRequest:url = ");
                        sb13.append((Object) sb);
                        bulletLogger.onLog(StringBuilderCache.release(sb13), LogLevel.I);
                        IBulletSettingsNetwork network = this.LIZ.getNetwork();
                        String string2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "urlBuilder.toString()");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("Content-Type", "application/json");
                        linkedHashMap.put("mimeType", "application/json");
                        SettingsResponse settingsResponsePost = network.post(string2, linkedHashMap, new LinkedHashMap());
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append("SettingsRequestServiceImpl:startRequest:result = ");
                        sb14.append(settingsResponsePost.getBodyString());
                        bulletLogger.onLog(StringBuilderCache.release(sb14), LogLevel.I);
                        Response response = new Response();
                        response.success = false;
                        try {
                            if (settingsResponsePost.getStatusCode() >= 200 && (bodyString = settingsResponsePost.getBodyString()) != null) {
                                JSONObject jSONObject = new JSONObject(bodyString);
                                if (Intrinsics.areEqual(jSONObject.optString("message"), "success") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("settings")) != null) {
                                    response.settingsData = new SettingsData(jSONObjectOptJSONObject2, null);
                                    response.vidInfo = jSONObjectOptJSONObject.optJSONObject("vid_info");
                                    String strOptString = jSONObjectOptJSONObject.optString("ctx_infos");
                                    response.ctxInfos = strOptString;
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "response.ctxInfos");
                                    this.LIZIZ = strOptString;
                                    long jOptLong = jSONObjectOptJSONObject.optLong("settings_time");
                                    response.settingsTime = jOptLong;
                                    String value = String.valueOf(jOptLong);
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    SharedPreferences sharedPreferences2 = (SharedPreferences) lazy2.getValue();
                                    if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorPutString = editorEdit.putString("settings_time", value)) != null) {
                                        editorPutString.apply();
                                    }
                                    response.success = true;
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return response;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.bul.set1.set20", "re", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            return response;
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZ = config;
                        this.LIZIZ = "";
                    }
                });
                return builder.build();
            }
        });
        BulletLogger.INSTANCE.onLog("bullet init: ", LogLevel.I);
        IndividualManager.obtainManager("Bullet").registerListener(new SettingsUpdateListener() { // from class: X.0qMF
            @Override // com.bytedance.news.common.settings.SettingsUpdateListener
            public final void onSettingsUpdate(SettingsData settingsData) {
                try {
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bullet onUpdate,appSettings = ");
                    sb.append(settingsData.getAppSettings());
                    sb.append(",userSettings = ");
                    sb.append(settingsData.getUserSettings());
                    bulletLogger.onLog(StringBuilderCache.release(sb), LogLevel.I);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.set1.BulletSettingsService$2", "onSettingsUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                }
                Object objObtain = IndividualManager.obtainManager("Bullet").obtain(IBulletSettings.class);
                Intrinsics.checkNotNullExpressionValue(objObtain, "obtainManager(\"Bullet\").…lletSettings::class.java)");
                IBulletSettings iBulletSettings = (IBulletSettings) objObtain;
                this.LIZ.b.registerHolder(ResourceLoaderSettingsConfig.class, iBulletSettings.getResourceLoaderConfig());
                this.LIZ.b.registerHolder(CommonConfig.class, iBulletSettings.getCommonConfig());
                this.LIZ.b.registerHolder(C1526430piQ.class, iBulletSettings.getWebConfig());
                this.LIZ.b.registerHolder(MonitorSettingsConfig.class, iBulletSettings.getMonitorConfig());
                this.LIZ.b.registerHolder(C1528620plx.class, iBulletSettings.getPineappleConfig());
                this.LIZ.b.registerHolder(C1538180q1N.class, iBulletSettings.getMixConfig());
                this.LIZ.b.registerHolder(C1523160pd9.class, iBulletSettings.getSecuritySettingConfig());
                this.LIZ.b.registerHolder(ForestSettingsConfig.class, iBulletSettings.getForestSettingConfig());
                this.LIZ.b.registerHolder(C1529200pmt.class, iBulletSettings.getAnnieXPredefineConfig());
                this.LIZ.b.registerHolder(C822910W9u.class, iBulletSettings.getArgusSecuritySettingConfig());
                this.LIZ.b.registerHolder(C822880W9r.class, iBulletSettings.getAnnieXPredefineWasmConfig());
                this.LIZ.b.registerHolder(C19854212fR.class, iBulletSettings.getPIAConfig());
                this.LIZ.b.registerHolder(C547800LTr.class, iBulletSettings.getClientAiConfig());
                SccConfig sccSettingsConfig = iBulletSettings.getSccSettingsConfig();
                if (sccSettingsConfig != null) {
                    Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
                    C1517240pTb.LIZ().getClass();
                    C1551260qMT.LIZ(sccSettingsConfig.LJII(), C1551150qMI.LIZLLL);
                }
                InterfaceC1523220pdF interfaceC1523220pdF = this.LIZ.c;
                if (interfaceC1523220pdF != null) {
                    interfaceC1523220pdF.onUpdate();
                }
            }
        }, !this.a.LIZJ);
        if (IConditionCallKt.enableBulletSettingDelay()) {
            IConditionCallKt.delayRunbulletSetting(AFLambdaS329S0000000_31.get$arr$(168));
        } else {
            IndividualManager.obtainManager("Bullet").updateSettings(true);
        }
    }
}
