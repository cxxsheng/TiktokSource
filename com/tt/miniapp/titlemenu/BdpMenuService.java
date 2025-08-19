package com.tt.miniapp.titlemenu;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;

/* loaded from: classes4.dex */
public interface BdpMenuService extends IBdpService {

    public static class MenuItemName {
    }

    List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, List<BdpMenuItem> list);

    BdpMenuDialogBottomButtonConfig getMenuDialogBottomButtonConfig(BdpAppContext bdpAppContext);

    void menuDialogOnShow(BdpAppContext bdpAppContext);

    boolean useNewMenuDialog(BdpAppContext bdpAppContext);
}
