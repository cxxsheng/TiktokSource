package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.MiniAppShareContextService;
import java.util.Map;

/* loaded from: classes4.dex */
public class ShareToDailyMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "share";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f084667);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return ((BdpBrandService) BdpManager.getInst().getService(BdpBrandService.class)).getString(R.string.__res_0x7f115988, (Map<String, String>) null);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        if (((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isShareToDailyEnable(1) && AbsShareMenuItem.isShareItemVisible(getAppContext())) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        boolean z;
        dismissMenuDialog();
        ((ShareService) getAppContext().getService(ShareService.class)).setSharePosition("top");
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class);
        String currentWebViewUrl = miniAppStatusService.getCurrentWebViewUrl();
        if (TextUtils.isEmpty(currentWebViewUrl)) {
            currentWebViewUrl = "";
        }
        PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
        if (pageModal != null) {
            z = pageModal.LIZIZ;
        } else {
            z = true;
        }
        InnerEventHelper.mpShareClickEvent(getAppContext(), "share_to_story", "menu", currentWebViewUrl);
        MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) getAppContext().getService(MiniAppShareContextService.class);
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        onShareAppMessageApiInvokeParamBuilderCreate.channel("share_to_story");
        onShareAppMessageApiInvokeParamBuilderCreate.from("menu");
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
        onShareAppMessageApiInvokeParamBuilderCreate.LIZ.put("isDefaultShare", Boolean.valueOf(z));
        miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
    }

    public ShareToDailyMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
