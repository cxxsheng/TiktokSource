package com.tt.miniapp.titlemenu.item;

import X.C489320J0t;
import android.graphics.drawable.Drawable;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.handler.ui.im.JoinGroupType;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.MiniAppViewService;

/* loaded from: classes4.dex */
public class JoinFansGroupMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "join_fans_group";
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuItemAdapter, com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public String getLabel() {
        return ResUtils.getString(R.string.__res_0x7f1159ce);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public Drawable getIcon() {
        return this.applicationContext.getDrawable(R.drawable.__res_0x7f08466f);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class);
        PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
        if (pageModal != null && !pageModal.LJ) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onItemClick() {
        dismissMenuDialog();
        BaseRenderView currentPageRenderer = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getCurrentPageRenderer();
        if (currentPageRenderer != null && currentPageRenderer.getRenderType() == RenderType.ANNIE) {
            BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
            if (bdpAnnieContainerService != null) {
                BdpAppContext appContext = getAppContext();
                C489320J0t c489320J0t = new C489320J0t();
                c489320J0t.LIZ.put("type", JoinGroupType.FANS.getType());
                bdpAnnieContainerService.sendMsgToLynxTmaCore(appContext, "onJoinGroup", new BdpCpApiInvokeParam(c489320J0t.LIZ).toJson().toJson());
                return;
            }
            return;
        }
        IApiRuntime apiRuntime = ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) getAppContext().getService(JsRuntimeService.class);
        C489320J0t c489320J0t2 = new C489320J0t();
        c489320J0t2.LIZ.put("type", JoinGroupType.FANS.getType());
        jsRuntimeService.handleApiInvoke(ApiInvokeInfo.Builder.create(apiRuntime, "onJoinGroup", new BdpCpApiInvokeParam(c489320J0t2.LIZ)).build());
    }

    public JoinFansGroupMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
