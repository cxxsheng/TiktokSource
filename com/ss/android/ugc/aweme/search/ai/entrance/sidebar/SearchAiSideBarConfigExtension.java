package com.ss.android.ugc.aweme.search.ai.entrance.sidebar;

import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;

/* loaded from: classes12.dex */
public final class SearchAiSideBarConfigExtension implements ISideBarComponentConfigExtension {
    public static volatile SearchAiSideBarConfigExtension LIZ;

    public static SearchAiSideBarConfigExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (SearchAiSideBarConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiSideBarConfigExtension();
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
        return SearchAiSideBarComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension
    public final String[] LIZJ() {
        return new String[]{"ai_search_component"};
    }
}
