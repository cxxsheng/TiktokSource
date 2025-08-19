package com.ss.android.ugc.aweme.cjpay.hostimpl.trip;

import X.C2252201Cyl;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class TripSideBarComponentExtension implements ISideBarComponentConfigExtension {
    public static volatile TripSideBarComponentExtension LIZ;

    public static TripSideBarComponentExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (TripSideBarComponentExtension.class) {
                if (LIZ == null) {
                    LIZ = new TripSideBarComponentExtension();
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
        return C2252201Cyl.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"cj_trip_component"};
    }
}
