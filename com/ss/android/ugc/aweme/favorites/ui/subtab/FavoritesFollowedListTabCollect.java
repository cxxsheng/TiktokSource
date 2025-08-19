package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class FavoritesFollowedListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile FavoritesFollowedListTabCollect LIZ;

    public static FavoritesFollowedListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (FavoritesFollowedListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new FavoritesFollowedListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(16, "关注收藏夹");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        FavoritesFollowedListSubFragment favoritesFollowedListSubFragment = new FavoritesFollowedListSubFragment();
        favoritesFollowedListSubFragment.c = true;
        return favoritesFollowedListSubFragment;
    }
}
