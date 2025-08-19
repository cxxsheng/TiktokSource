package com.bytedance.bdp.app.interactgame.biz.ui.container.menu;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.BdpMenuService;
import com.tt.miniapp.titlemenu.MenuDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractMenuService extends ContextService<BdpAppContext> {
    public InteractMenuDialog a;

    public final boolean dismissDialog() {
        InteractMenuDialog interactMenuDialog = this.a;
        if (interactMenuDialog != null && interactMenuDialog.isShowing()) {
            interactMenuDialog.dismiss();
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        InteractMenuDialog interactMenuDialog = this.a;
        if (interactMenuDialog != null) {
            Intrinsics.checkNotNull(interactMenuDialog);
            if (interactMenuDialog.isShowing()) {
                InteractMenuDialog interactMenuDialog2 = this.a;
                Intrinsics.checkNotNull(interactMenuDialog2);
                interactMenuDialog2.dismiss();
            }
            this.a = null;
        }
    }

    public final MenuDialog getInteractDialog() {
        if (this.a == null) {
            this.a = new InteractMenuDialog(getAppContext(), R.style.microapp_i_titlemenudialog, ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).useNewMenuDialog(getAppContext()));
        }
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractMenuService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }
}
