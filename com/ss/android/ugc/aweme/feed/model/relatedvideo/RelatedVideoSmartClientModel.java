package com.ss.android.ugc.aweme.feed.model.relatedvideo;

/* loaded from: classes28.dex */
public final class RelatedVideoSmartClientModel {
    public boolean hasShowedRelatedVideoBottomBar;
    public boolean hasShowedRelatedVideoTitleEntrance;
    public boolean hasShowedRelatedVideoTitleEntranceExpand;

    public final void LIZLLL() {
        this.hasShowedRelatedVideoBottomBar = true;
    }

    public final void LJFF() {
        this.hasShowedRelatedVideoTitleEntranceExpand = true;
    }

    public final boolean LIZ() {
        return this.hasShowedRelatedVideoBottomBar;
    }

    public final boolean LIZIZ() {
        return this.hasShowedRelatedVideoTitleEntrance;
    }

    public final boolean LIZJ() {
        return this.hasShowedRelatedVideoTitleEntranceExpand;
    }

    public final void LJ(boolean z) {
        this.hasShowedRelatedVideoTitleEntrance = z;
    }
}
