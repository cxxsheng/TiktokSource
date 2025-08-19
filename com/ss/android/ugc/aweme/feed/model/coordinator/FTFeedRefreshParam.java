package com.ss.android.ugc.aweme.feed.model.coordinator;

import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedRefreshParam {
    public final FamiliarFeedStashType defaultStashType;
    public final int firstRefreshTrigger;
    public final String pushParams;
    public final boolean resetPreload;
    public final boolean triggeredByNav;

    public final FamiliarFeedStashType LIZ() {
        return this.defaultStashType;
    }

    public final int LIZIZ() {
        return this.firstRefreshTrigger;
    }

    public final String LIZJ() {
        return this.pushParams;
    }

    public final boolean LIZLLL() {
        return this.resetPreload;
    }

    public final boolean LJ() {
        return this.triggeredByNav;
    }

    public FTFeedRefreshParam(String str, boolean z, FamiliarFeedStashType defaultStashType, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(defaultStashType, "defaultStashType");
        this.pushParams = str;
        this.triggeredByNav = z;
        this.defaultStashType = defaultStashType;
        this.resetPreload = z2;
        this.firstRefreshTrigger = i;
    }
}
