package com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg;

import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class SideBarCustomerCellComponentConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile SideBarCustomerCellComponentConfigExtension LIZ;

    public static SideBarCustomerCellComponentConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (SideBarCustomerCellComponentConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new SideBarCustomerCellComponentConfigExtension();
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
        return SideBarCustomerCellComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"customer_service_component"};
    }
}
