package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class NovelListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile NovelListTabCollect LIZ;

    public static NovelListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (NovelListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new NovelListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(11, "书架");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        NovelCollectListFragment novelCollectListFragment = new NovelCollectListFragment();
        novelCollectListFragment.c = true;
        return novelCollectListFragment;
    }
}
