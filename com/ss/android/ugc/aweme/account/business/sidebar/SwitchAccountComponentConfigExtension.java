package com.ss.android.ugc.aweme.account.business.sidebar;

import X.C852120XOd;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class SwitchAccountComponentConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile SwitchAccountComponentConfigExtension LIZ;

    public static SwitchAccountComponentConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (SwitchAccountComponentConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new SwitchAccountComponentConfigExtension();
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
        return C852120XOd.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"switch_account_component"};
    }
}
