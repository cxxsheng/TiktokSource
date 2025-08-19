package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.MenuHelper;

/* loaded from: classes4.dex */
public abstract class BaseAboutMenuItem extends MenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "about";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084661);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return this.applicationContext.getString(R.string.__res_0x7f1158f7);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        MenuHelper.INSTANCE.mpMenuClickEvent(getAppContext(), "mp_about_btn_click");
        dismissMenuDialog();
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        return ((ShareService) getAppContext().getService(ShareService.class)).hitMoreMenuShareAbTest();
    }

    public BaseAboutMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
