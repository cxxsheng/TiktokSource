package com.ss.android.ugc.aweme.miniapp;

import O.O;
import Y.ARunnableS167S0200000_35;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.KernelInitFlag;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.se.business.aweme.CallbackNotifier;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.ICallHostEvent;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowDesignateAwemeUserCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnProfileCardOpenCallback;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.bytedance.unisus.uniservice.plugin.PluginManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdOpenUtils;
import com.ss.android.ugc.aweme.miniapp.applog.MobClickCombinerIpcServiceImpl;
import com.ss.android.ugc.aweme.miniapp.download.TTDownloaderIpcServiceImpl;
import com.ss.android.ugc.aweme.miniapp.social.FollowAwemeUserCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.social.InvitePanelCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.social.ProfileCardCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppUtils;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil;
import com.ss.android.ugc.aweme.miniapp_api.depend.IABTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.TaskModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerLevel;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerType;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService;
import com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.card.CardCommandHelper;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.tmatest.TmaTestManager;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.BundleManager;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.tt.miniapphost.util.WebViewDataUtil;
import com.tt.option.net.TmaRequest;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MiniAppService implements IMiniAppNewService {
    public Application mApplication;
    public IMobClickCombinerIpcService mMobClickCombinerIpcService;
    public ITTDownloaderIpcService mTTDownloaderIpcService;
    public int maxPreloadCount;

    public static class InstanceHolder {
        public static final MiniAppService LIZ = new MiniAppService();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr) {
    }

    public static MiniAppService inst() {
        return InstanceHolder.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public Class<?> getMiniAppProxyActivityClass() {
        return MainProcessProxyActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public IMobClickCombinerIpcService getMobClickCombinerIpcService() {
        return this.mMobClickCombinerIpcService;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public ITTDownloaderIpcService getTTDownloaderIpcService() {
        return this.mTTDownloaderIpcService;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void initOnMiniProcessStart() {
        initMiniApp(InitType.MINI_APP, "child_process_create");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void reportMicroGameLocalCache() {
        MiniGameServiceDefaultImpl.LJFF().reportMicroGameLocalCache();
    }

    public IABTestDepend getABTestDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getABTestDepend();
    }

    public IBaseLibDepend getBaseLibDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
    }

    public IConstantDepend getConstantDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getConstantDepend();
    }

    public IMonitorDepend getMonitorDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
    }

    public INetWorkDepend getNetWorkDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getNetWorkDepend();
    }

    public IPopToastDepend getPopToastDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getPopToastDepend();
    }

    public IRouterDepend getRouterDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
    }

    public ISettingsDepend getSettingsDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getSettingsDepend();
    }

    public IVideoEditorDepend getVideoEditorDepend() {
        return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getVideoEditorDepend();
    }

    private boolean tempDirClearEnable() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_temp_clean_config");
        if (settingJson == null || settingJson.optInt("enable", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void forceRequestMiniAppCloud() {
        UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.FORCE;
        MiniAppCloudSync miniAppCloudSync = MiniAppCloudSync.INSTANCE;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        MiniAppCloudSync.LJII(requestType, "aweme_local_test", false, -1);
    }

    public MiniAppService() {
        this.mTTDownloaderIpcService = new TTDownloaderIpcServiceImpl();
        this.mMobClickCombinerIpcService = new MobClickCombinerIpcServiceImpl();
        this.maxPreloadCount = -1;
        this.mApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    private int getMaxPreloadCount() {
        int i = this.maxPreloadCount;
        if (i > 0) {
            return i;
        }
        ISettingsDepend settingsDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getSettingsDepend();
        if (settingsDepend != null) {
            this.maxPreloadCount = settingsDepend.getPreloadMiniappConfig().optInt("maxPreloadCount", 10);
        } else {
            this.maxPreloadCount = 10;
        }
        return this.maxPreloadCount;
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.MiniAppService$6, reason: invalid class name */
    /* loaded from: classes43.dex */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] LIZ;
        public static final /* synthetic */ int[] LIZIZ;

        static {
            int[] iArr = new int[CleanTriggerType.values().length];
            LIZIZ = iArr;
            try {
                iArr[CleanTriggerType.MANUAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.MiniAppService$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZIZ[CleanTriggerType.AUTO_CLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.MiniAppService$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            int[] iArr2 = new int[CleanTriggerLevel.values().length];
            LIZ = iArr2;
            try {
                iArr2[CleanTriggerLevel.DEEP_CLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.MiniAppService$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[CleanTriggerLevel.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.MiniAppService$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[CleanTriggerLevel.SENSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.m.MiniAppService$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void initMiniAppCloud(boolean z) {
        MiniAppPreload.mainCloudInitPreload();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void tryMoveMiniAppActivityToFront(String str) {
        HostActivityManager.tryMoveMiniAppActivityTaskToFront(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void updateMicroRecord(String str) {
        MiniAppUtils.updateMicroRecord(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public BdpStartUpParam buildStartUpParam(String str) {
        return new BdpStartUpParam();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean checkMiniAppEnable(Context context) {
        if (BundleManager.getInstance().checkMiniAppDisableState(0) != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public String getJsSdkVersion(Application application) {
        this.mApplication = application;
        return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void tryMoveMiniGameActivityToFront(String str) {
        ((IMiniAppService) ServiceManager.get().getService(IMiniAppService.class)).tryMoveMiniGameActivityToFront(str);
    }

    private int getStorageCleanConfig(String str) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config");
        if (settingJson == null) {
            return 0;
        }
        return settingJson.optInt(str, 0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean handleMicroAppUrl(String str) {
        return ((IMiniAppService) ServiceManager.get().getService(IMiniAppService.class)).handleMicroAppUrl(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean handleMiniAppShortSchema(String str) {
        return ((IMiniAppService) ServiceManager.get().getService(IMiniAppService.class)).handleMiniAppShortSchema(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean handleUrlToMicroApp(String str) {
        return ((IMiniAppService) ServiceManager.get().getService(IMiniAppService.class)).handleUrlToMicroApp(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean hasUsedMiniAppWithinNDays(int i) {
        if (i > 0 && System.currentTimeMillis() - MiniAppLaunchSpUtil.getLastLaunchTime(this.mApplication) >= TimeUnit.DAYS.toMillis(i)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean hasUsedMiniGameWithinNDays(int i) {
        if (i > 0 && System.currentTimeMillis() - MiniAppLaunchSpUtil.getLastGameLaunchTime(this.mApplication) >= TimeUnit.DAYS.toMillis(i)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean isMiniGameSchema(String str) {
        return ((IMiniAppService) ServiceManager.get().getService(IMiniAppService.class)).isMiniGameSchema(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void notifyFollowAwemeState(int i) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
        CallbackNotifier.getInst().notifyFollowAwemeState(BdpApiUtils.hasFollowedAweme(i));
    }

    private void clearUnusedVideoCacheWithinNDays(Context context) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config_ab");
        if (settingJson == null) {
            settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config");
        }
        if (settingJson != null) {
            int iOptInt = settingJson.optInt("auto_clean_video_cache_day", 0);
            boolean zOptBoolean = settingJson.optBoolean("auto_clean_video_cache_force_param", false);
            if (iOptInt <= 0 || MiniAppLaunchSpUtil.hasUsedMiniAppWithinNDays(context, iOptInt)) {
                return;
            }
            MiniAppLocalCacheManager.triggerTempVideoCacheClean(PathUtil.getTempDir(context).getAbsolutePath(), zOptBoolean ? 1 : 0);
            BdpLogger.i("MiniAppService", "#clearUnusedVideoCacheWithinNDays, clear finish");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject findXScreenConfigInSettings(com.bytedance.bdp.bdpbase.schema.SchemaInfo r9) {
        /*
            r8 = this;
            r0 = 0
            com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService r0 = com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(r0)
            com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend r0 = r0.getSettingsDepend()
            r1 = 0
            if (r0 == 0) goto L64
            org.json.JSONObject r7 = r0.getBdpXScreenConfig()
            java.lang.String r0 = "appids"
            org.json.JSONObject r3 = r7.optJSONObject(r0)
            java.lang.String r6 = "scenes"
            java.lang.String r5 = "common"
            if (r3 == 0) goto L6f
            java.lang.String r2 = r9.getAppId()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L6a
            r4 = r1
        L27:
            java.lang.String r3 = r9.getScene()
            if (r4 != 0) goto L65
            r2 = r1
        L2e:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L42
            if (r2 == 0) goto L42
            org.json.JSONObject r0 = r2.optJSONObject(r3)
            if (r0 == 0) goto L42
            org.json.JSONObject r0 = r0.optJSONObject(r5)
            if (r0 != 0) goto L71
        L42:
            if (r4 == 0) goto L6f
            org.json.JSONObject r0 = r4.optJSONObject(r5)
            if (r0 != 0) goto L71
        L4a:
            org.json.JSONObject r3 = r7.optJSONObject(r6)
            if (r3 == 0) goto L71
            java.lang.String r2 = r9.getScene()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L64
            org.json.JSONObject r0 = r3.optJSONObject(r2)
            if (r0 == 0) goto L64
            org.json.JSONObject r1 = r0.optJSONObject(r5)
        L64:
            return r1
        L65:
            org.json.JSONObject r2 = r4.optJSONObject(r6)
            goto L2e
        L6a:
            org.json.JSONObject r4 = r3.optJSONObject(r2)
            goto L27
        L6f:
            r0 = r1
            goto L4a
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.MiniAppService.findXScreenConfigInSettings(com.bytedance.bdp.bdpbase.schema.SchemaInfo):org.json.JSONObject");
    }

    private void finishAllMiniAppAndClearStorage(Context context) {
        BdpLogger.i("MiniAppService", "#finishAllMiniAppAndClearStorage start");
        try {
            ProcessManager.finishAllAppAndKillProcess();
            BdpLogger.i("MiniAppService", "#finishAllMiniAppAndClearStorage, finishAllAppAndKillProcess");
            Iterator<File> it = getDeepCleanFileList(context).iterator();
            while (it.hasNext()) {
                IOUtils.delete(it.next());
            }
            BdpLogger.i("MiniAppService", "#finishAllMiniAppAndClearStorage, end");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.min17", "fin1almiappandclesto2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppService", "#finishAllMiniAppAndClearStorage catch error", e);
        }
        BdpLogger.i("MiniAppService", "#finishAllMiniAppAndClearStorage end");
    }

    private ArrayList<File> getDeepCleanFileList(Context context) {
        ArrayList<File> arrayList = new ArrayList<>();
        File[] fileArrListFiles = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp").listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!file.getName().equals("industrysdk") && !file.getName().equals("basebundle")) {
                    arrayList.add(file);
                }
            }
        }
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "TT"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "bdp"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "TT"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "bdp"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "mgl"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "mgl"));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void remoteMobV3(String str, JSONObject jSONObject) {
        HostProcessBridge.logEvent(str, jSONObject);
    }

    public static /* synthetic */ void lambda$startActivityWithSnapshot$0(Activity activity, Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        ActivityUtil.changeToSilentHideActivityAnimation(activity);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean isMinAppAvailable(Context context, String str) {
        return MiniAppUtils.isMinAppAvailable(context, str);
    }

    private void startActivityWithSnapshot(Activity activity, Intent intent) {
        BdpPool.execute(new ARunnableS167S0200000_35(activity, intent, 3));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void initMiniApp(InitType initType, String str) {
        if (ProcessUtils.isMiniAppProcess() && "child_process_create".equals(str)) {
            MiniAppPreload.childApplicationCreate(str);
        } else {
            MiniAppPreload.outerSdkInitPreload(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void initWebViewSuffix(ContextWrapper contextWrapper, String str) {
        if (Build.VERSION.SDK_INT >= 28 && contextWrapper.getApplicationInfo().targetSdkVersion >= 28) {
            WebViewDataUtil.init(contextWrapper, str);
            WebView.setDataDirectorySuffix(WebViewDataUtil.getSuffix());
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void reportTeaEventOnMiniAppProcess(String str, JSONObject jSONObject) {
        ((ICallHostEvent) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostEvent.class)).sendEventV3Sync(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    private int getStorageCleanConfig(String str, int i) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config");
        if (settingJson != null) {
            return settingJson.optInt(str, i);
        }
        return i;
    }

    public static /* synthetic */ void lambda$startActivityWithSnapshot$1(Activity activity, Intent intent) {
        File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(activity, SnapshotManager.compressSnapshot(SnapshotManager.getSnapshot(activity, true)));
        if (fileSaveSnapshotFile != null) {
            intent.putExtra("snapshot_file_path", fileSaveSnapshotFile.getAbsoluteFile());
        }
        BdpPool.runOnMain(new ARunnableS167S0200000_35(activity, intent, 4));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void getShareInfo(String str, final ShareInfoCallback shareInfoCallback) {
        if (!TextUtils.isEmpty(str)) {
            final String strC = O.C("https://developer.toutiao.com/api/apps/share/decode_token?token=", str);
            IBaseLibDepend baseLibDepend = inst().getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.boltsCall(0L, new CallInBackgroundCallback() { // from class: X.0x6Q
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback
                    public final Object onResult(TaskModel taskModel) {
                        return ShareInfoResp.parse(((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), new TmaRequest(strC, "GET")).getStringBody());
                    }
                }, new ContinueCallback() { // from class: X.0x6P
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback
                    public final Object onResult(TaskModel taskModel) {
                        ShareInfoCallback shareInfoCallback2 = shareInfoCallback;
                        ShareInfoResp shareInfoResp = (ShareInfoResp) taskModel.getResult();
                        if (shareInfoResp.errNo != 0) {
                            if (shareInfoCallback2 != null) {
                                shareInfoCallback2.onError();
                                return null;
                            }
                            return null;
                        }
                        if (shareInfoCallback2 == null) {
                            return null;
                        }
                        shareInfoCallback2.onSuccess(shareInfoResp.data);
                        return null;
                    }
                }, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void preloadAppProcess(int i, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadAppProcess:");
        sb.append(i);
        AppBrandLogger.d("MiniAppService", StringBuilderCache.release(sb));
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.preloadAppProcess(i, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void preloadMiniApp(String str, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniApp:");
        sb.append(str);
        AppBrandLogger.d("MiniAppService", StringBuilderCache.release(sb));
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.preloadMiniApp(str, map);
        }
    }

    public void handleCallback(Bundle bundle, BdpAwemeService.AwemeCameraCallback awemeCameraCallback) {
        if (bundle == null) {
            awemeCameraCallback.onError("ipc callbackData is null", -1);
            return;
        }
        int i = bundle.getInt("result");
        if (i == 1) {
            String string = bundle.getString("filePath");
            if (string == null) {
                awemeCameraCallback.onError("filePath is null", -1);
                return;
            }
            String string2 = bundle.getString("mediaType");
            if (string2 == null) {
                awemeCameraCallback.onError("mediaType is null", -1);
                return;
            } else {
                awemeCameraCallback.onSuccess(string, Boolean.valueOf("image".equals(string2)));
                return;
            }
        }
        if (i == 3) {
            awemeCameraCallback.onCancel();
        } else {
            awemeCameraCallback.onError(bundle.getString("msg", ""), bundle.getInt("code"));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean handleTmaTest(Context context, Uri uri) {
        if ("tmatest".equals(uri.getHost())) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.tt.miniapp.debug.MiniAppDebugHelper");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("prepareForLiveReloadDebug", String.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]), new Object[]{uri.toString()});
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.min17", "htmtes", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("MiniAppService", "debug miniapp error", e);
            }
        }
        return TmaTestManager.INSTANCE.handleTmaTest(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean checkMiniAppShortcutEnable(Context context, String str) {
        SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(str).build();
        if (schemaInfoBuild == null) {
            BdpLogger.i("MiniAppUtils", "schema is null");
        } else {
            JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_SHORTCUT_CONFIG});
            if (settings != null) {
                if (settings.optInt("check_shortcut_open", 1) == 1) {
                    JSONArray jSONArrayOptJSONArray = settings.optJSONArray("white_list");
                    if (jSONArrayOptJSONArray != null) {
                        String appId = schemaInfoBuild.getAppId();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            if (TextUtils.equals(appId, jSONArrayOptJSONArray.optString(i))) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("in white list,not should check api permission, appid: ");
                                sb.append(appId);
                                BdpLogger.i("MiniAppUtils", StringBuilderCache.release(sb));
                            }
                        }
                    }
                }
                BdpLogger.i("MiniAppUtils", "config not should intercept shortcut open");
                return true;
            }
            MiniAppMetaInfo orNull = MiniAppMetaLoader.loadStartUpMeta(context, schemaInfoBuild, TriggerType.preload).getOrNull();
            if (orNull != null) {
                ArrayList<String> arrayListJsonArray2List = JsonUtils.jsonArray2List(JsonUtils.safeToJsonArray(orNull.ttSafeCode()), true);
                if (arrayListJsonArray2List.contains("addShortcut") || arrayListJsonArray2List.contains("buttonAddShortcut")) {
                    return true;
                }
            } else {
                BdpLogger.i("MiniAppUtils", "meta is null");
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean openMiniApp(Context context, String str, ExtraParams extraParams) {
        return openMiniApp(context, str, extraParams, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams) {
        return openMiniApp(context, BdpApiUtils.buildSchema(microAppInfo), extraParams);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void dispatchStaticCommand(String str, String str2, Bundle bundle) {
        AppBrandLogger.i("MiniAppService", "dispatchStaticCommand appId:", str, "eventName:", str2);
        LiveCastController liveCastController = LiveCastController.INSTANCE;
        if (liveCastController.getCommandList().contains(str2)) {
            liveCastController.executeCommand(str, str2, bundle);
        }
        CardCommandHelper cardCommandHelper = CardCommandHelper.INSTANCE;
        if (cardCommandHelper.shouldHandle(str2) && bundle != null) {
            cardCommandHelper.executeMethod(str2, str, bundle, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void followDesignateAwemeUser(Activity activity, String str, final FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 17);
        intent.putExtra("sec_uid", str);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.MiniAppService.3
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback2;
                if (bundle != null && (followDesignateAwemeUserCallback2 = followDesignateAwemeUserCallback) != null) {
                    FollowAwemeUserCallbackProcessor.LIZ.getClass();
                    String string = bundle.getString("result");
                    if (string != null) {
                        int iHashCode = string.hashCode();
                        if (iHashCode != -1867169789) {
                            if (iHashCode == 3135262 && string.equals("fail")) {
                                followDesignateAwemeUserCallback2.onFailure(bundle.getInt("error_code"));
                                return;
                            }
                            return;
                        }
                        if (!string.equals("success")) {
                            return;
                        }
                        followDesignateAwemeUserCallback2.onSuccess();
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10012);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void preloadMiniApp(String str, int i, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniApp:");
        sb.append(str);
        AppBrandLogger.d("MiniAppService", StringBuilderCache.release(sb));
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.preloadMiniApp(str, i, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void cleanMiniAppStorage(Context context, CleanTriggerType cleanTriggerType, CleanTriggerLevel cleanTriggerLevel) {
        int storageCleanConfig;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#cleanMiniAppStorage, type=");
        sb.append(cleanTriggerType);
        sb.append(", level=");
        sb.append(cleanTriggerLevel);
        boolean zOptBoolean = false;
        BdpLogger.i("MiniAppService", StringBuilderCache.release(sb));
        int i2 = AnonymousClass6.LIZIZ[cleanTriggerType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 && ((i = AnonymousClass6.LIZ[cleanTriggerLevel.ordinal()]) == 2 || i == 3)) {
                int storageCleanConfig2 = getStorageCleanConfig("auto_clean_app");
                int storageCleanConfig3 = getStorageCleanConfig("auto_clean_game");
                int storageCleanConfig4 = getStorageCleanConfig("auto_clean_unity_game");
                int storageCleanConfig5 = getStorageCleanConfig("auto_clean_never_startup_app");
                int storageCleanConfig6 = getStorageCleanConfig("auto_clean_never_startup_game");
                int storageCleanConfig7 = getStorageCleanConfig("auto_clean_never_startup_unity_game");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#cleanMiniAppStorage, auto clean, app period=");
                sb2.append(storageCleanConfig2);
                sb2.append(", game period=");
                sb2.append(storageCleanConfig3);
                sb2.append(", unity game period=");
                sb2.append(storageCleanConfig4);
                sb2.append("never startup app period=");
                sb2.append(storageCleanConfig5);
                sb2.append(", never startup game period=");
                sb2.append(storageCleanConfig6);
                sb2.append(", never startup unity game period=");
                sb2.append(storageCleanConfig7);
                BdpLogger.i("MiniAppService", StringBuilderCache.release(sb2));
                MiniAppPkgCleaner.LIZJ(context, storageCleanConfig2, storageCleanConfig3, storageCleanConfig4, storageCleanConfig5, storageCleanConfig6, storageCleanConfig7);
                if (KernelInitFlag.LIZ()) {
                    int storageCleanConfig8 = getStorageCleanConfig("auto_clean_plugin", 14);
                    int storageCleanConfig9 = getStorageCleanConfig("auto_clean_plugin_old", 7);
                    if (storageCleanConfig8 > 0) {
                        PluginManager.cleanUnusedPlugins(storageCleanConfig8 * 86400, storageCleanConfig9 * 86400);
                    }
                }
                clearUnusedVideoCacheWithinNDays(context);
            }
        } else {
            int i3 = AnonymousClass6.LIZ[cleanTriggerLevel.ordinal()];
            if (i3 != 1) {
                if ((i3 == 2 || i3 == 3) && (storageCleanConfig = getStorageCleanConfig("manual_clean")) > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("#cleanMiniAppStorage, manual clean, period=");
                    sb3.append(storageCleanConfig);
                    BdpLogger.i("MiniAppService", StringBuilderCache.release(sb3));
                    MiniAppPkgCleaner.LJ(storageCleanConfig, context);
                    BdpAppKVUtil.getInstance().getProcessSafeSp(context, "bdp_storage_clean").edit().putLong("manual_clean_time", System.currentTimeMillis()).apply();
                    if (KernelInitFlag.LIZ()) {
                        PluginManager.cleanUnusedPlugins(1209600, 604800);
                    }
                }
            } else {
                BdpLogger.i("MiniAppService", "#cleanMiniAppStorage, deep clean");
                finishAllMiniAppAndClearStorage(context);
                if (KernelInitFlag.LIZ()) {
                    PluginManager.deleteAll();
                }
            }
        }
        if (tempDirClearEnable()) {
            BdpLogger.i("MiniAppService", "start clear temp dir");
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config_ab");
            if (settingJson != null || (settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config")) != null) {
                zOptBoolean = settingJson.optBoolean("video_use_default_cache_dir");
            }
            MiniAppLocalCacheManager.tryClearTempDir(context, zOptBoolean);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public long getMiniAppCleanableStorageSize(Context context, CleanTriggerType cleanTriggerType, CleanTriggerLevel cleanTriggerLevel) {
        long cleanableSize;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#getMiniAppCleanableStorageSize, type=");
        sb.append(cleanTriggerType);
        sb.append(", level=");
        sb.append(cleanTriggerLevel);
        BdpLogger.i("MiniAppService", StringBuilderCache.release(sb));
        int i2 = AnonymousClass6.LIZIZ[cleanTriggerType.ordinal()];
        long fileSize = 0;
        if (i2 != 1) {
            if (i2 == 2 && ((i = AnonymousClass6.LIZ[cleanTriggerLevel.ordinal()]) == 2 || i == 3)) {
                int storageCleanConfig = getStorageCleanConfig("auto_clean_app");
                int storageCleanConfig2 = getStorageCleanConfig("auto_clean_game");
                int storageCleanConfig3 = getStorageCleanConfig("auto_clean_unity_game");
                int storageCleanConfig4 = getStorageCleanConfig("auto_clean_never_startup_app");
                int storageCleanConfig5 = getStorageCleanConfig("auto_clean_never_startup_game");
                int storageCleanConfig6 = getStorageCleanConfig("auto_clean_never_startup_unity_game");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#getMiniAppCleanableStorageSize, auto clean, app period=");
                sb2.append(storageCleanConfig);
                sb2.append(", game period=");
                sb2.append(storageCleanConfig2);
                sb2.append(", unity game period=");
                sb2.append(storageCleanConfig3);
                sb2.append("never startup app period=");
                sb2.append(storageCleanConfig4);
                sb2.append(", never startup game period=");
                sb2.append(storageCleanConfig5);
                sb2.append(", never startup unity game period=");
                sb2.append(storageCleanConfig6);
                BdpLogger.i("MiniAppService", StringBuilderCache.release(sb2));
                fileSize = MiniAppPkgCleaner.LJIIIZ(context, storageCleanConfig, storageCleanConfig2, storageCleanConfig3, storageCleanConfig4, storageCleanConfig5, storageCleanConfig6);
                if (KernelInitFlag.LIZ()) {
                    int storageCleanConfig7 = getStorageCleanConfig("auto_clean_plugin", 14);
                    int storageCleanConfig8 = getStorageCleanConfig("auto_clean_plugin_old", 7);
                    if (storageCleanConfig7 > 0) {
                        cleanableSize = PluginManager.getCleanableSize(storageCleanConfig7 * 86400, storageCleanConfig8 * 86400);
                        return fileSize + cleanableSize;
                    }
                }
            }
            return fileSize;
        }
        int i3 = AnonymousClass6.LIZ[cleanTriggerLevel.ordinal()];
        if (i3 != 1) {
            if (i3 != 2 && i3 != 3) {
                return 0L;
            }
            int storageCleanConfig9 = getStorageCleanConfig("manual_clean");
            if (storageCleanConfig9 > 0) {
                fileSize = MiniAppPkgCleaner.LJIIJ(storageCleanConfig9, context);
                if (KernelInitFlag.LIZ()) {
                    cleanableSize = PluginManager.getCleanableSize(1209600, 604800);
                    return fileSize + cleanableSize;
                }
            }
        } else {
            BdpLogger.i("MiniAppService", "#getMiniAppCleanableStorageSize, deep clean");
            Iterator<File> it = getDeepCleanFileList(context).iterator();
            while (it.hasNext()) {
                fileSize += IOUtils.getFileSize(it.next());
            }
        }
        return fileSize;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void openProfileCard(Activity activity, String str, String str2, final OnProfileCardOpenCallback onProfileCardOpenCallback) {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 18);
        intent.putExtra("sec_uid", str);
        intent.putExtra("launch_from", str2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.MiniAppService.4
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                OnProfileCardOpenCallback onProfileCardOpenCallback2;
                if (bundle != null && (onProfileCardOpenCallback2 = onProfileCardOpenCallback) != null) {
                    ProfileCardCallbackProcessor.LIZ.getClass();
                    String string = bundle.getString("result");
                    if (string != null) {
                        int iHashCode = string.hashCode();
                        if (iHashCode != 3529469) {
                            if (iHashCode == 94756344 && string.equals("close")) {
                                onProfileCardOpenCallback2.onClose();
                                return;
                            }
                            return;
                        }
                        if (!string.equals("show")) {
                            return;
                        }
                        onProfileCardOpenCallback2.onShow();
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10011);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, final OnInvitePanelCallback onInvitePanelCallback) {
        if (ProcessUtils.isMainProcess(activity)) {
            onInvitePanelCallback.onShow();
            onInvitePanelCallback.onClose(1);
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 11);
        intent.putExtra("social_game_info", map);
        intent.putExtra("social_panel_config_info", map2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.MiniAppService.2
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                OnInvitePanelCallback onInvitePanelCallback2;
                JSONObject jSONObject;
                if (bundle != null && (onInvitePanelCallback2 = onInvitePanelCallback) != null) {
                    InvitePanelCallbackProcessor.INSTANCE.getClass();
                    String string = bundle.getString("result");
                    if (string == null) {
                        return;
                    }
                    switch (string.hashCode()) {
                        case 3529469:
                            if (string.equals("show")) {
                                onInvitePanelCallback2.onShow();
                                break;
                            }
                            break;
                        case 94756344:
                            if (string.equals("close")) {
                                onInvitePanelCallback2.onClose(bundle.getInt("closeType"));
                                break;
                            }
                            break;
                        case 96784904:
                            if (string.equals("error")) {
                                onInvitePanelCallback2.onError(bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
                                break;
                            }
                            break;
                        case 342056122:
                            if (string.equals("inviteSuccess")) {
                                String string2 = bundle.getString("invite_result");
                                if (!TextUtils.isEmpty(string2)) {
                                    try {
                                        jSONObject = new JSONObject(string2);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.so.inv13", "del3cal1", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                } else {
                                    jSONObject = null;
                                }
                                onInvitePanelCallback2.onInviteSuccess(jSONObject);
                                break;
                            }
                            break;
                        case 1197657543:
                            if (string.equals("inviteFail")) {
                                onInvitePanelCallback2.onInviteFail(bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
                                break;
                            }
                            break;
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10010);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean openMiniApp(final android.content.Context r21, java.lang.String r22, com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams r23, final com.bytedance.bdp.bdpbase.core.BdpAppStatusListener r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.MiniAppService.openMiniApp(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener):boolean");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject) {
        MiniAppAdOpenUtils.LIZIZ(context, str, str2, "embeded_ad", j, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public void openAwemeCameraActivity(Activity activity, String str, HashMap<String, String> map, BdpAwemeService.AwemeCameraRequest awemeCameraRequest, final BdpAwemeService.AwemeCameraCallback awemeCameraCallback) throws JSONException {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("commonParams", map);
        intent.putExtra("request", awemeCameraRequest);
        String string = UUID.randomUUID().toString();
        BdpLogger.i("MiniAppService", "openAwemeCameraInMainProcess, creationId = ", string);
        intent.putExtra("creation_id", string);
        intent.putExtra("shoot_way", "aweme_camera");
        intent.putExtra("micro_app_id", str);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.MiniAppService.5
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                MiniAppService.this.handleCallback(bundle, awemeCameraCallback);
            }
        });
        intent.putExtra("proxy_type", 21);
        intent.putExtra("call_time", System.currentTimeMillis());
        startActivityWithSnapshot(activity, intent);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePutStr(jSONObject, "shoot_way", "mp_record");
        JsonUtils.safePutStr(jSONObject, "creation_id", string);
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService() != null) {
            JsonUtils.safePutAll(jSONObject, JsonUtils.safeToJsonObj(iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService().getShootCommonParams()));
        }
        HostProcessBridge.logEvent("shoot", jSONObject);
    }
}
