package com.tt.miniapp.titlemenu;

import android.content.ContextWrapper;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;

/* loaded from: classes4.dex */
public class MenuService extends ContextService<BdpAppContext> {
    public MenuDialog mMenuDialog;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.mMenuDialog = null;
    }

    public MenuDialog getMenuDialog() {
        String corpName;
        MenuDialog menuDialog = this.mMenuDialog;
        if (menuDialog == null || ((ContextWrapper) menuDialog.getContext()).getBaseContext() != getAppContext().getCurrentActivity()) {
            if (getAppContext().getCurrentActivity() == null) {
                return null;
            }
            SuffixMetaEntity orNull = ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).getOrNull(true);
            if (orNull != null && !TextUtils.isEmpty(orNull.getCorpName())) {
                corpName = orNull.getCorpName();
            } else {
                corpName = "";
            }
            if (((ShareService) getAppContext().getService(ShareService.class)).hitMoreMenuShareAbTest()) {
                this.mMenuDialog = new BdpMenuDialogV2(getAppContext(), R.style.__res_0x7f12096d, corpName);
            } else {
                this.mMenuDialog = new MiniAppMenuDialog(getAppContext(), R.style.microapp_i_titlemenudialog, ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).useNewMenuDialog(getAppContext()), corpName);
            }
        }
        return this.mMenuDialog;
    }

    public MenuService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
