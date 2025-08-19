package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C10PQ;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class ComicListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile ComicListTabCollect LIZ;

    public static ComicListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (ComicListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new ComicListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(17, "漫画");
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        C10PQ c10pq = new C10PQ();
        c10pq.c = true;
        return c10pq;
    }
}
