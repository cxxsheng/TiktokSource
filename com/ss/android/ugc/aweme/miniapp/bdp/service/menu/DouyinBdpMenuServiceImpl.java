package com.ss.android.ugc.aweme.miniapp.bdp.service.menu;

import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.tt.miniapp.titlemenu.BdpMenuDialogBottomButtonConfig;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapp.titlemenu.BdpMenuService;
import com.tt.miniapp.titlemenu.item.BaseRestartMenuItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DouyinBdpMenuServiceImpl implements BdpMenuService {
    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final BdpMenuDialogBottomButtonConfig getMenuDialogBottomButtonConfig(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new BdpMenuDialogBottomButtonConfig.Builder().build();
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final boolean useNewMenuDialog(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        String scene = bdpAppContext.getAppInfo().getScene();
        if (!BdpCustomMenuServiceImplKt.LIZ(scene) || !Intrinsics.areEqual(scene, MicroConstants.Scene.LIVE_ANCHOR_POINT)) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final void menuDialogOnShow(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (BdpCustomMenuServiceImplKt.LIZ(appContext.getAppInfo().getScene())) {
            MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            miniAppEventBridge.dispatchEventAsync(appId, "on_click_more", null);
        }
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final List<BdpMenuItem<BdpAppContext>> createMenuItems(BdpAppContext appContext, List<BdpMenuItem<BdpAppContext>> list) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ArrayList arrayList = new ArrayList();
        String scene = appContext.getAppInfo().getScene();
        if (!BdpCustomMenuServiceImplKt.LIZ(scene)) {
            arrayList.add(new PaiDouyinMenuItem(appContext));
        }
        if (!Intrinsics.areEqual(scene, MicroConstants.Scene.LIVE_ANCHOR_POINT)) {
            if (list != null) {
                arrayList.addAll(list);
            }
        } else if (list != null) {
            for (Object obj : list) {
                if (!(obj instanceof BaseRestartMenuItem)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
