package com.bytedance.bdp.app.miniapp.core;

import android.app.Application;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppLogHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.preload.ChainPreloader;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapphost.AppbrandSupport;
import com.tt.miniapphost.util.DynamicAppAssetsCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class AppCommonInitializer {
    public void initMiniProcess(Application application) throws Exception {
        Intrinsics.checkNotNullParameter(application, "application");
        initAllProcess(application, false);
    }

    public final boolean init(MiniAppInitParam initParam) {
        Intrinsics.checkNotNullParameter(initParam, "initParam");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BdpLogger.i("AppCommonInitializer", "initing...", initParam.a);
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        try {
            String processName = ProcessUtil.getCurProcessName(application);
            if (ProcessUtil.isMainProcess(application)) {
                Intrinsics.checkNotNullExpressionValue(application, "application");
                initMainProcess(application, initParam);
                BdpLogger.i("AppCommonInitializer", "init main process...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), initParam.a);
                return true;
            }
            Intrinsics.checkNotNullExpressionValue(processName, "processName");
            if (StringsKt__StringsKt.contains$default((CharSequence) processName, (CharSequence) ":miniapp", false, 2, (Object) null)) {
                Intrinsics.checkNotNullExpressionValue(application, "application");
                initMiniProcess(application);
                BdpLogger.i("AppCommonInitializer", "init mini process...", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), initParam.a);
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init error: current process is ");
            sb.append(processName);
            sb.append(", not miniapp process or host process");
            BdpLogger.w("AppCommonInitializer", StringBuilderCache.release(sb));
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.co.app68", "in", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("AppCommonInitializer", "init error:", th);
            return false;
        }
    }

    public void initMainProcess(Application application, MiniAppInitParam initParam) throws Exception {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(initParam, "initParam");
        BdpLogger.i("AppCommonInitializer", "initMainProcess");
        initAllProcess(application, true);
        OfflineZipManager.INSTANCE.init(application, "");
        long jLIZ = BdpSdkSettingsOptV1AB.LIZ("upt_app_from_interact_init_on_main");
        BdpInnerSettingsHelper.updateMiniGameSettings("init_main_process", true, false, jLIZ);
        MiniAppSettingsHelper.updateSettings("init_main_process", true, false, jLIZ);
    }

    public void initAllProcess(Application application, boolean z) throws Exception {
        Intrinsics.checkNotNullParameter(application, "application");
        BdpManager.getInst().checkHotfix();
        ((BdpGlobalInitializerService) BdpManager.getInst().getService(BdpGlobalInitializerService.class)).init();
        DebugUtil.debug();
        BdpTrace bdpTrace = BdpTrace.INSTANCE;
        MiniAppLogHelper.INSTANCE.initLogger();
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).initMiniApp(new BdpMiniAppService.InitCompleteListener() { // from class: X.0Iqa
            @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService.InitCompleteListener
            public final void onComplete() {
            }
        });
        UnisusIniter.init(application);
        MiniAppCloudSync.init(application, z, false);
        MiniAppBaseBundleManager.INSTANCE.init(application, z);
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(application);
        LocaleManager.getInst().notifyLangChange(application, ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).getInitLocale());
        JatoController.init();
        BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
        companion.with(application).config(MiniAppSettingsHelper.getSettings("bdp_inner_request_config", "miniapp"));
        companion.setDeviceScore(MiniAppSettingsHelper.getSettings("bdp_device_scores"));
        BdpAppEventReportRules.setEventLogReportConfig(MiniAppSettingsHelper.getSettings("bdp_event_log_report_config"));
        AppbrandSupport.inst().setIsInit();
        if (z) {
            ChainPreloader.preload();
        }
    }
}
