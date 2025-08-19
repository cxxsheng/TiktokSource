package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.MenuHelper;
import com.tt.miniapp.util.ChannelUtil;

/* loaded from: classes4.dex */
public class ProjectModeMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "project_mode";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084679);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return this.applicationContext.getString(R.string.__res_0x7f11598a);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (!ChannelUtil.isLocalTest() && !DebugUtil.debug()) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_engineering_mode_click");
        ((BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class)).startProjectModeSettingsActivity(getAppContext().getCurrentActivity(), getAppContext());
        dismissMenuDialog();
    }

    public ProjectModeMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
