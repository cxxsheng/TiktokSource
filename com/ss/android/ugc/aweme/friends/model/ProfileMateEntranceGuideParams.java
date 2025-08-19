package com.ss.android.ugc.aweme.friends.model;

import android.view.View;

/* loaded from: classes33.dex */
public final class ProfileMateEntranceGuideParams {
    public View followAnchor;
    public View friendAnchor;
    public Boolean isShowGuide;

    public ProfileMateEntranceGuideParams() {
        this(0);
    }

    public final View LIZ() {
        return this.followAnchor;
    }

    public final View LIZIZ() {
        return this.friendAnchor;
    }

    public final Boolean LIZJ() {
        return this.isShowGuide;
    }

    public final void LIZLLL(View view) {
        this.followAnchor = view;
    }

    public final void LJ(View view) {
        this.friendAnchor = view;
    }

    public final void LJFF(Boolean bool) {
        this.isShowGuide = bool;
    }

    public ProfileMateEntranceGuideParams(int i) {
        this.friendAnchor = null;
        this.followAnchor = null;
        this.isShowGuide = null;
    }
}
