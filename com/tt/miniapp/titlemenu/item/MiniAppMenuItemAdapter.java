package com.tt.miniapp.titlemenu.item;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;

/* loaded from: classes4.dex */
public abstract class MiniAppMenuItemAdapter<T extends BdpAppContext> extends MenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
    public void dismissMenuDialog() {
        MenuDialog menuDialog = ((MenuService) this.mAppContext.getService(MenuService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.dismissDirectly();
        }
    }

    public MiniAppMenuItemAdapter(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
