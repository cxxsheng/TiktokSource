package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.container.BaseContainerActivity;

/* loaded from: classes4.dex */
public abstract class BaseRestartMenuItem extends MenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "restart";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f08467b);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return this.applicationContext.getString(R.string.__res_0x7f115a9e);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (!(getAppContext().getCurrentActivity() instanceof BaseContainerActivity)) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        EcoCoreEvent.builder("mp_restart_miniapp", getAppContext(), null, null).flush();
        dismissMenuDialog();
        ((LaunchAppService) getAppContext().getService(LaunchAppService.class)).restartApp(false, "restart menu item");
    }

    public BaseRestartMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
