package com.ss.android.ugc.aweme.feedliveshare.api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ScreenChangedEvent {
    public final String awemeId;
    public final boolean dismissRightWhenLandScape;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final boolean getDismissRightWhenLandScape() {
        return this.dismissRightWhenLandScape;
    }

    public ScreenChangedEvent(String awemeId, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.awemeId = awemeId;
        this.dismissRightWhenLandScape = z;
    }
}
