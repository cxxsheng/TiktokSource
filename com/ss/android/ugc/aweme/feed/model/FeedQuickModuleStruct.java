package com.ss.android.ugc.aweme.feed.model;

import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes28.dex */
public final class FeedQuickModuleStruct {
    public final CopyOnWriteArraySet<String> avoidBottomBar = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<String> avoidBottomButton = new CopyOnWriteArraySet<>();
    public boolean disableFeedBottomBar;
    public boolean disableFeedBottomButton;

    public final CopyOnWriteArraySet<String> LIZJ() {
        return this.avoidBottomBar;
    }

    public final CopyOnWriteArraySet<String> LIZLLL() {
        return this.avoidBottomButton;
    }

    public final boolean LIZ(String str) {
        if (!this.disableFeedBottomBar) {
            return false;
        }
        return !this.avoidBottomBar.contains(str);
    }

    public final boolean LIZIZ(String str) {
        if (!this.disableFeedBottomButton) {
            return false;
        }
        return !this.avoidBottomButton.contains(str);
    }

    public FeedQuickModuleStruct(boolean z, boolean z2) {
        this.disableFeedBottomBar = z;
        this.disableFeedBottomButton = z2;
    }
}
