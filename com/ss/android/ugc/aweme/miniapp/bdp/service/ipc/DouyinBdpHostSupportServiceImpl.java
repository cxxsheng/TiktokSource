package com.ss.android.ugc.aweme.miniapp.bdp.service.ipc;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.ALambdaS128S1000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DouyinBdpHostSupportServiceImpl extends BdpCustomHostSupportServiceImpl {
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl, com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void sendAuthorLiveCastingPageChanged(String str, String str2) {
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        if (str == null) {
            str = "";
        }
        Bundle bundle = new Bundle();
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("current_page", str2);
        miniAppEventBridge.dispatchEventAsync(str, "on_update_screen_page", bundle);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logLiveCastMenuItemClick(String str, String str2, boolean z) {
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        if (str == null) {
            str = "";
        }
        Bundle bundle = new Bundle();
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("app_name", str2);
        bundle.putBoolean("cancel", z);
        miniAppEventBridge.dispatchEventAsync(str, "on_live_cast_button_click", bundle);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logLiveCastMenuItemShow(String str, String str2, boolean z) {
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        if (str == null) {
            str = "";
        }
        Bundle bundle = new Bundle();
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("app_name", str2);
        bundle.putBoolean("cancel", z);
        miniAppEventBridge.dispatchEventAsync(str, "on_live_cast_button_show", bundle);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void logLiveCastDialogAction(String str, String action, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        if (str == null) {
            str = "";
        }
        Bundle bundle = new Bundle();
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("app_name", str2);
        bundle.putString("dialog_action", action);
        bundle.putBoolean("never_ask", z);
        miniAppEventBridge.dispatchEventAsync(str, "on_live_cast_dialog_action", bundle);
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public final void notifyLifecycle(String str, String str2, String str3, int i, Bundle extraParam) {
        IMonitorDepend monitorDepend;
        String str4;
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && hostApplication != null) {
            String str5 = "";
            if (TextUtils.equals("onResume", str2)) {
                MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
                if (str != null) {
                    str5 = str;
                }
                miniAppEventBridge.dispatchEventAsync(str5, "on_mini_app_resume", null);
                BdpPool.executeQuickly(new ALambdaS128S1000000_35(str, 1));
                IMonitorDepend monitorDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
                if (monitorDepend2 != null) {
                    monitorDepend2.onResume(hostApplication, str3, i);
                }
                ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).resumeFeedPlayer();
                return;
            }
            if (TextUtils.equals("onPause", str2)) {
                IMonitorDepend monitorDepend3 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
                if (monitorDepend3 != null) {
                    monitorDepend3.onPause(hostApplication, str3, i);
                }
                ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).pauseFeedPlayer();
                return;
            }
            if (TextUtils.equals("onStop", str2)) {
                MiniAppEventBridge miniAppEventBridge2 = MiniAppEventBridge.INSTANCE;
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                Bundle bundle = new Bundle();
                String string = extraParam.getString("exit_reason");
                if (string != null) {
                    str5 = string;
                }
                bundle.putString("exit_reason", str5);
                miniAppEventBridge2.dispatchEventAsync(str4, "on_mini_app_stop", bundle);
                BdpPool.executeQuickly(new ALambdaS128S1000000_35(str, 2));
                IMonitorDepend monitorDepend4 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
                if (monitorDepend4 == null) {
                    return;
                }
                monitorDepend4.onPause(hostApplication, str3, i);
                return;
            }
            if (!TextUtils.equals("onCreate", str2) || (monitorDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend()) == null) {
                return;
            }
            monitorDepend.onActivityCreate(str3);
        }
    }
}
