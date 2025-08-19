package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import com.bytedance.aweme.open.commonbasic.IModuleService;
import com.bytedance.bdp.app.miniapp.anniex.AnnieRendererModule;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.business.MiniAppModule;
import com.bytedance.bdp.app.miniapp.lynx.module.RenderBulletModule;
import com.bytedance.bdp.app.miniapp.reader.module.ReaderModule;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.commerce.adcommerce.module.AdCommerceModule;
import com.tt.miniapp.MiniAppBusinessMiscModule;
import com.tt.miniapphost.ad.module.AdModule;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ModuleServiceImpl implements IModuleService {
    @Override // com.bytedance.aweme.open.commonbasic.IModuleService
    public List<AppBaseModule> getExpandAppBaseModuleList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AdModule());
        arrayList.add(new AdCommerceModule());
        arrayList.add(new MiniAppBusinessMiscModule());
        arrayList.add(new RenderBulletModule());
        arrayList.add(new AnnieRendererModule());
        arrayList.add(new ReaderModule());
        return arrayList;
    }

    @Override // com.bytedance.aweme.open.commonbasic.IModuleService
    public List<AppBaseModule> getMiniAppExpandModuleList() {
        ArrayList arrayList = new ArrayList();
        AppBaseModule miniAppExtensionModule = ((BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class)).getMiniAppExtensionModule();
        if (miniAppExtensionModule != null) {
            arrayList.add(miniAppExtensionModule);
        }
        arrayList.add(new MiniAppModule());
        return arrayList;
    }
}
