package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.CloudGameCollectListFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class CloudGameListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile CloudGameListTabCollect LIZ;

    public static CloudGameListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (CloudGameListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new CloudGameListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(10, "云游戏");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        CloudGameCollectListFragment cloudGameCollectListFragment = new CloudGameCollectListFragment();
        cloudGameCollectListFragment.c = true;
        return cloudGameCollectListFragment;
    }
}
