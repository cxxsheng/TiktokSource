package com.minigame.merge.miniapp.titlemenu;

import X.C491400J8t;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.titlemenu.more.AbsDialog;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* loaded from: classes4.dex */
public class MenuDialogService extends ContextService<BdpAppContext> {
    public AbsMoreMenuDialog a;
    public boolean b;

    public void clearMenuDialog() {
        this.a = null;
    }

    public void notifyActivityChanged() {
        this.b = true;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public AbsDialog getMenuDialog() {
        getInstance(null, null, true);
        AbsMoreMenuDialog absMoreMenuDialog = this.a;
        if (absMoreMenuDialog != null) {
            absMoreMenuDialog.setShowBackHome(false);
        }
        return this.a;
    }

    public MenuDialogService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public AbsDialog getMenuDialog(boolean z) {
        getInstance(null, null, z);
        AbsMoreMenuDialog absMoreMenuDialog = this.a;
        if (absMoreMenuDialog != null) {
            absMoreMenuDialog.setShowBackHome(false);
        }
        return this.a;
    }

    public AbsDialog getMenuDialog(List<BdpMenuItem<?>> list, String str) {
        getInstance(list, str, true);
        this.a.setShowBackHome(false);
        return this.a;
    }

    public void getInstance(List<BdpMenuItem<?>> list, String str, boolean z) {
        AbsMoreMenuDialog moreMenuV1Dialog;
        if (getAppContext().getCurrentActivity() == null) {
            return;
        }
        AbsMoreMenuDialog absMoreMenuDialog = this.a;
        if (absMoreMenuDialog == null || this.b || absMoreMenuDialog.getShowAllBtn() != z) {
            synchronized (MenuDialogService.class) {
                AbsMoreMenuDialog absMoreMenuDialog2 = this.a;
                if (absMoreMenuDialog2 == null || this.b || absMoreMenuDialog2.getShowAllBtn() != z) {
                    if (C491400J8t.LIZLLL()) {
                        moreMenuV1Dialog = new MoreMenuV2Dialog(getAppContext(), list, str, R.style.mgl_i_dialog_menu, z);
                    } else {
                        moreMenuV1Dialog = new MoreMenuV1Dialog(getAppContext(), list, str, R.style.mgl_i_dialog_menu, z);
                    }
                    this.a = moreMenuV1Dialog;
                    this.b = false;
                }
            }
        }
    }
}
