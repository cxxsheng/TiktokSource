package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class MusicListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile MusicListTabCollect LIZ;

    public static MusicListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (MusicListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new MusicListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(5, "音乐");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        MusicCollectListFragment musicCollectListFragment = new MusicCollectListFragment();
        musicCollectListFragment.c = true;
        return musicCollectListFragment;
    }
}
