package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class FavoritesListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile FavoritesListTabCollect LIZ;

    public static FavoritesListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (FavoritesListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new FavoritesListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(13, "收藏夹");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        FavoritesListSubFragment favoritesListSubFragment = new FavoritesListSubFragment(true);
        favoritesListSubFragment.c = true;
        return favoritesListSubFragment;
    }
}
