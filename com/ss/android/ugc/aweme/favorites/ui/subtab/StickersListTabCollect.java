package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import X.C433410GsK;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;

/* loaded from: classes33.dex */
public final class StickersListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile StickersListTabCollect LIZ;

    public static StickersListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (StickersListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new StickersListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(6, "道具");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIJZLJL();
        return new C433410GsK();
    }
}
