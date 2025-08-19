package com.ss.android.ugc.aweme.profile.orderCenter;

import X.C0GBL;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class OrderCenterSideBarConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile OrderCenterSideBarConfigExtension LIZ;

    public static OrderCenterSideBarConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (OrderCenterSideBarConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new OrderCenterSideBarConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final Class<? extends BaseSideBarEntranceComponent> LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final Class<? extends BaseSideBarCellComponent> LIZIZ() {
        return C0GBL.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"order_center_component"};
    }
}
