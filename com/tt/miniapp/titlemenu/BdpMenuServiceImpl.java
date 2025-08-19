package com.tt.miniapp.titlemenu;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.titlemenu.BdpMenuDialogBottomButtonConfig;
import java.util.List;

/* loaded from: classes4.dex */
public class BdpMenuServiceImpl implements BdpMenuService {
    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, List<BdpMenuItem> list) {
        return list;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public void menuDialogOnShow(BdpAppContext bdpAppContext) {
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public boolean useNewMenuDialog(BdpAppContext bdpAppContext) {
        return false;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public BdpMenuDialogBottomButtonConfig getMenuDialogBottomButtonConfig(BdpAppContext bdpAppContext) {
        return new BdpMenuDialogBottomButtonConfig.Builder().build();
    }
}
