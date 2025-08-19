package com.ss.android.ugc.aweme.miniapp.bdp.service.menu;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.titlemenu.BdpMenuDialogBottomButtonConfig;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapp.titlemenu.BdpMenuService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpCustomMenuServiceImpl implements BdpMenuService {
    public final BdpMenuService a;

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.miniapp.bdp.service.menu.DouyinBdpMenuServiceImpl] */
    public BdpCustomMenuServiceImpl() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new DouyinBdpMenuServiceImpl();
        }
        this.a = (BdpMenuService) callScope.getCallResult().value;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final void menuDialogOnShow(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a.menuDialogOnShow(appContext);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final boolean useNewMenuDialog(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        return this.a.useNewMenuDialog(bdpAppContext);
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final BdpMenuDialogBottomButtonConfig getMenuDialogBottomButtonConfig(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpMenuDialogBottomButtonConfig menuDialogBottomButtonConfig = this.a.getMenuDialogBottomButtonConfig(appContext);
        Intrinsics.checkNotNullExpressionValue(menuDialogBottomButtonConfig, "getMenuDialogBottomButtonConfig(...)");
        return menuDialogBottomButtonConfig;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuService
    public final List<BdpMenuItem<BdpAppContext>> createMenuItems(BdpAppContext appContext, List<BdpMenuItem<BdpAppContext>> list) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<BdpMenuItem<BdpAppContext>> listCreateMenuItems = this.a.createMenuItems(appContext, list);
        Intrinsics.checkNotNullExpressionValue(listCreateMenuItems, "createMenuItems(...)");
        return listCreateMenuItems;
    }
}
