package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.livecast.LiveCastEventHelper;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;

/* loaded from: classes4.dex */
public class LiveCastMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    public final MiniAppLiveCastService liveCastService;

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getId() {
        return "live_cast";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    private String getLiveCategory() {
        return this.liveCastService.getLiveCategory();
    }

    private boolean isLiveCasting() {
        return this.liveCastService.isAuthorCasting();
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        return this.liveCastService.isCastEnable();
    }

    private String getBtnType() {
        if (isLiveCasting()) {
            return "cancel_projection";
        }
        return "projection";
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        int i;
        if (isLiveCasting()) {
            i = R.string.__res_0x7f1159f9;
        } else {
            i = R.string.__res_0x7f1159f2;
        }
        return this.applicationContext.getString(i);
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public int getLabelColor() {
        if (isLiveCasting()) {
            return ResUtils.getColor(R.color.__res_0x7f061336);
        }
        return ResUtils.getColor(R.color.__res_0x7f060e1a);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        int i;
        if (isLiveCasting()) {
            i = R.drawable.__res_0x7f08468b;
        } else {
            i = R.drawable.__res_0x7f084785;
        }
        LiveCastEventHelper.INSTANCE.mpLiveProjectionBtnShow(getAppContext(), getLiveCategory(), getBtnType());
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).logLiveCastMenuItemShow(getAppContext().getAppInfo().getAppId(), getAppContext().getAppInfo().getAppName(), isLiveCasting());
        return this.applicationContext.getDrawable(i);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        boolean zIsLiveCasting = isLiveCasting();
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).logLiveCastMenuItemClick(getAppContext().getAppInfo().getAppId(), getAppContext().getAppInfo().getAppName(), zIsLiveCasting);
        if (zIsLiveCasting) {
            this.liveCastService.tryStopCast("more_btn_cancel_projection");
        } else {
            this.liveCastService.tryStartCast();
        }
        LiveCastEventHelper.INSTANCE.mpLiveProjectionBtnClick(getAppContext(), getLiveCategory(), getBtnType());
        dismissMenuDialog();
    }

    public LiveCastMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.liveCastService = (MiniAppLiveCastService) getAppContext().getService(MiniAppLiveCastService.class);
    }
}
