package com.tt.miniapp.titlemenu.item;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.file.localcache.AppLocalCache;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.util.StorageUtil;

/* loaded from: classes4.dex */
public class ClearCacheMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "clear_cache";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084666);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return this.applicationContext.getString(R.string.__res_0x7f11597a);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (!((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode()) {
            return false;
        }
        return SpUtils.getDebugConsoleStatus(getAppContext().getAppInfo().getAppId());
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        final Dialog loadingDialog;
        Activity currentActivity = this.mAppContext.getCurrentActivity();
        if (currentActivity != null) {
            loadingDialog = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingDialog(currentActivity, this.applicationContext.getString(R.string.__res_0x7f11597b));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
        } else {
            loadingDialog = null;
        }
        BdpPool.postIOQuickly(new Runnable() { // from class: com.tt.miniapp.titlemenu.item.ClearCacheMenuItem.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String str;
                MenuHelper.INSTANCE.mpMenuClickEvent(ClearCacheMenuItem.this.getAppContext(), "mp_cache_clear_click");
                String appId = ClearCacheMenuItem.this.getAppContext().getAppInfo().getAppId();
                if (appId != null) {
                    try {
                        AppLocalCache appLocalCache = new AppLocalCache(ClearCacheMenuItem.this.applicationContext, appId);
                        appLocalCache.getAppPlatformSession().edit().remove(appId).apply();
                        StorageUtil.getOldPlatformSeesionSp(ClearCacheMenuItem.this.applicationContext).edit().remove(appId).apply();
                        appLocalCache.getPermissionConfig().edit().clear().apply();
                        BdpNetworkManager.with(ClearCacheMenuItem.this.applicationContext).clean(appId);
                        IOUtils.clearDir(PathUtil.getAppCookieDir(ClearCacheMenuItem.this.applicationContext, appId));
                        ((MiniAppSubscribeMessageService) ClearCacheMenuItem.this.getAppContext().getService(MiniAppSubscribeMessageService.class)).cleanSubscribeMessageCache();
                        appLocalCache.getCpStorage().clear();
                        IOUtils.clearDir(appLocalCache.getUserDir());
                        IOUtils.clearDir(appLocalCache.getTempDir());
                        str = "success";
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.tit2.it.ClearCacheMenuItem$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("ClearCacheMenuItem", e);
                    }
                } else {
                    str = "fail";
                }
                EcoCoreEvent.Builder builder = EcoCoreEvent.builder("mp_cache_clear_result", ClearCacheMenuItem.this.getAppContext(), null, null);
                builder.kv("result", str);
                builder.flush();
                if (loadingDialog != null) {
                    BdpPool.runOnMainQuickly(new Runnable() { // from class: com.tt.miniapp.titlemenu.item.ClearCacheMenuItem.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            loadingDialog.dismiss();
                        }
                    });
                }
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                if (ProcessUtil.checkProcessExist(hostApplication, hostApplication.getPackageName())) {
                    ClearCacheMenuItem.this.dismissMenuDialog();
                    ((LaunchAppService) ClearCacheMenuItem.this.getAppContext().getService(LaunchAppService.class)).restartApp(false, "clear-cache");
                } else {
                    ProcessUtils.killCurrentMiniAppProcess();
                }
            }
        });
    }

    public ClearCacheMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
