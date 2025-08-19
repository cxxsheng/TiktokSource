package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog;
import com.tt.miniapp.titlemenu.MenuHelper;

/* loaded from: classes4.dex */
public class SeeProfileMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "see_profile";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f08467c);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        if (((SwitchManager) getAppContext().getService(SwitchManager.class)).isPerformanceSwitchOn()) {
            return this.applicationContext.getString(R.string.__res_0x7f115980);
        }
        return this.applicationContext.getString(R.string.__res_0x7f115ab2);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo.isLocalTest() && !appInfo.isAudit()) {
            return true;
        }
        if (((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() && SpUtils.getDebugConsoleStatus(getAppContext().getAppInfo().getAppId())) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_performance_data_show_click");
        if (!((SwitchManager) getAppContext().getService(SwitchManager.class)).isPerformanceSwitchOn()) {
            ((MiniAppPerformanceDialog) getAppContext().getService(MiniAppPerformanceDialog.class)).showPerformanceDialog(getAppContext().getCurrentActivity(), new MiniAppPerformanceDialog.IDismissCallback() { // from class: com.tt.miniapp.titlemenu.item.SeeProfileMenuItem.1
                @Override // com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.IDismissCallback
                public void onDismiss() {
                    MenuHelper.INSTANCE.mpMenuClickEvent(SeeProfileMenuItem.this.getAppContext(), "mp_performance_data_close_click");
                }
            });
        } else {
            ((MiniAppPerformanceDialog) getAppContext().getService(MiniAppPerformanceDialog.class)).dismissDialog();
        }
        dismissMenuDialog();
    }

    public SeeProfileMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
