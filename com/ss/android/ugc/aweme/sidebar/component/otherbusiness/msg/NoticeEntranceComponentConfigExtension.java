package com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg;

import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class NoticeEntranceComponentConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile NoticeEntranceComponentConfigExtension LIZ;

    public static NoticeEntranceComponentConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (NoticeEntranceComponentConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new NoticeEntranceComponentConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final Class<? extends BaseSideBarEntranceComponent> LIZ() {
        return NoticeEntranceComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final Class<? extends BaseSideBarCellComponent> LIZIZ() {
        return SideBarNotificationCellComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"notification_module_component"};
    }
}
