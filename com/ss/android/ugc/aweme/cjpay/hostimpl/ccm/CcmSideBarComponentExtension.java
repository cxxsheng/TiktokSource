package com.ss.android.ugc.aweme.cjpay.hostimpl.ccm;

import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class CcmSideBarComponentExtension implements ISideBarComponentConfigExtension {
    public static volatile CcmSideBarComponentExtension LIZ;

    public static CcmSideBarComponentExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (CcmSideBarComponentExtension.class) {
                if (LIZ == null) {
                    LIZ = new CcmSideBarComponentExtension();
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
        return ProfileSideBarCcmComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"passenger_code_component"};
    }
}
