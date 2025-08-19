package com.minigame.merge.miniapp.titlemenu;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import java.util.List;

/* loaded from: classes4.dex */
public interface BdpMenuService extends IBdpService {
    List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle, List<BdpMenuItem> list);

    List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle, List<BdpMenuItem> list, Boolean bool);
}
