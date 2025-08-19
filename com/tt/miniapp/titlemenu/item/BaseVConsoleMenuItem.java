package com.tt.miniapp.titlemenu.item;

import android.app.Application;
import android.graphics.drawable.Drawable;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapp.util.ProcessUtils;

/* loaded from: classes4.dex */
public abstract class BaseVConsoleMenuItem extends MenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "v_consonle";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084680);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        if (((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn()) {
            return ResUtils.getString(R.string.__res_0x7f11597f);
        }
        return ResUtils.getString(R.string.__res_0x7f115a48);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (!getAppContext().getAppInfo().isLocalTest()) {
            if (((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() && SpUtils.getDebugConsoleStatus(getAppContext().getAppInfo().getAppId())) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        SwitchManager switchManager = (SwitchManager) getAppContext().getService(SwitchManager.class);
        if (switchManager.isVConsoleSwitchOn()) {
            MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_debug_close_click");
            switchManager.setVConsoleSwitchOn(false);
        } else {
            MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_debug_open_click");
            switchManager.setVConsoleSwitchOn(true);
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (ProcessUtil.checkProcessExist(hostApplication, hostApplication.getPackageName())) {
            dismissMenuDialog();
            ((LaunchAppService) getAppContext().getService(LaunchAppService.class)).restartApp(false, "v-console");
        } else {
            ProcessUtils.killCurrentMiniAppProcess();
        }
    }

    public BaseVConsoleMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
