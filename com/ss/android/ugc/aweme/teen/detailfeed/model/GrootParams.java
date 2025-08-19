package com.ss.android.ugc.aweme.teen.detailfeed.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrootParams implements Serializable {
    public final String awemeId;
    public final int currentIndex;
    public final String reactId;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public GrootParams() {
        this("", -1, "");
    }

    public GrootParams(String reactId, int i, String awemeId) {
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.reactId = reactId;
        this.currentIndex = i;
        this.awemeId = awemeId;
    }
}
