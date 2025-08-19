package com.tt.miniapp.titlemenu.item;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.share.MiniAppShareContextService;

/* loaded from: classes4.dex */
public class ShareMenuItem extends AbsShareMenuItem {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "share";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return ResUtils.getString(R.string.__res_0x7f115aba);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f08467d);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        boolean z;
        dismissMenuDialog();
        ((ShareService) getAppContext().getService(ShareService.class)).setSharePosition("top");
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl();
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
        InnerEventHelper.mpShareClickEvent(getAppContext(), "", "menu", currentWebViewUrl);
        MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) getAppContext().getService(MiniAppShareContextService.class);
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        onShareAppMessageApiInvokeParamBuilderCreate.channel("");
        onShareAppMessageApiInvokeParamBuilderCreate.from("menu");
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
        onShareAppMessageApiInvokeParamBuilderCreate.LIZ.put("isDefaultShare", Boolean.valueOf(z));
        miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
    }

    public ShareMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
