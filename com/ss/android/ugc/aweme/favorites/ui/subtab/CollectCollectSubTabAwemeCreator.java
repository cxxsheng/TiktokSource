package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class CollectCollectSubTabAwemeCreator implements IProfileCollectSubTabCreator {
    public static volatile CollectCollectSubTabAwemeCreator LIZ;

    public static CollectCollectSubTabAwemeCreator LIZ() {
        if (LIZ == null) {
            synchronized (CollectCollectSubTabAwemeCreator.class) {
                if (LIZ == null) {
                    LIZ = new CollectCollectSubTabAwemeCreator();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("should_refresh_on_init_data", true);
        C19269310Ka c19269310Ka = new C19269310Ka(0, "视频");
        c19269310Ka.LIZLLL = bundle;
        return c19269310Ka;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        CollectTabVideoFragment collectTabVideoFragment = new CollectTabVideoFragment();
        collectTabVideoFragment.w = true;
        return collectTabVideoFragment;
    }
}
