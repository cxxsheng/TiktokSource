package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.favorites.ui.MediumProfileFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class VideoListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile VideoListTabCollect LIZ;

    public static VideoListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (VideoListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new VideoListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(7, "影视综");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        MediumProfileFragment mediumProfileFragment = new MediumProfileFragment();
        mediumProfileFragment.c = true;
        return mediumProfileFragment;
    }
}
