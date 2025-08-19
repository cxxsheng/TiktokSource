package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.MediaPlayletListFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class PlayletListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile PlayletListTabCollect LIZ;

    public static PlayletListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (PlayletListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new PlayletListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(9, "短剧");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        MediaPlayletListFragment mediaPlayletListFragment = new MediaPlayletListFragment();
        mediaPlayletListFragment.c = true;
        return mediaPlayletListFragment;
    }
}
