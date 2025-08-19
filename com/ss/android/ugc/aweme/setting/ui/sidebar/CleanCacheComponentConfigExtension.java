package com.ss.android.ugc.aweme.setting.ui.sidebar;

import X.C2252171Cyi;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class CleanCacheComponentConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile CleanCacheComponentConfigExtension LIZ;

    public static CleanCacheComponentConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (CleanCacheComponentConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new CleanCacheComponentConfigExtension();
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
        return C2252171Cyi.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"clean_cache_component"};
    }
}
