package com.tt.miniapp.titlemenu.item;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.about.AboutView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;

/* loaded from: classes4.dex */
public final class MiniAppAboutMenuItem extends BaseAboutMenuItem {
    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter
    public void dismissMenuDialog() {
        MenuDialog menuDialog = ((MenuService) this.mAppContext.getService(MenuService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.dismissDirectly();
        }
    }

    @Override // com.tt.miniapp.titlemenu.item.BaseAboutMenuItem, com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        super.onItemClick();
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().navigateToMenuItemView(new AboutView(getAppContext()));
    }

    public MiniAppAboutMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
