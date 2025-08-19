package com.tt.miniapp.titlemenu.item;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;

/* loaded from: classes4.dex */
public final class MiniAppVConsoleMenuItem extends BaseVConsoleMenuItem {
    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
    public void dismissMenuDialog() {
        MenuDialog menuDialog = ((MenuService) getAppContext().getService(MenuService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.dismissDirectly();
        }
    }

    public MiniAppVConsoleMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
