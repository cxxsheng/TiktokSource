package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MiniAppComponentConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile MiniAppComponentConfigExtension LIZ;

    public static MiniAppComponentConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (MiniAppComponentConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppComponentConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final Class<? extends BaseSideBarCellComponent> LIZIZ() {
        return RecentlyUseAppsComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"recently_apps_component"};
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final Class<? extends BaseSideBarEntranceComponent> LIZ() {
        Class sideBarEntranceClazz = MiniAppPlatformServiceImpl.LIZ().getSideBarEntranceClazz();
        Intrinsics.checkNotNull(sideBarEntranceClazz, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent>");
        return sideBarEntranceClazz;
    }
}
