package com.ss.android.ugc.aweme.feed.model;

import X.C0Z3F;
import X.C16EO;
import java.util.List;

/* loaded from: classes36.dex */
public final class FriendVideoMorePresenter extends C0Z3F<FriendVideoMoreModel, Aweme> {
    @Override // X.C0Z3F
    public final List<Aweme> getAwemeList() {
        return ((FriendVideoMoreModel) this.mModel).getAwemeList();
    }

    @Override // X.C0Z3F
    public final List<Aweme> getItems() {
        return ((FriendVideoMoreModel) this.mModel).getAwemeList();
    }

    @Override // X.C0Z3F
    public final String LJJJLZIJ(Aweme aweme) {
        return C16EO.LIZIZ(aweme);
    }
}
