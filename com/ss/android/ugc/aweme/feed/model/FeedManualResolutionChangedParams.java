package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedManualResolutionChangedParams extends FeedPlayBaseParam {
    public int bitRate;
    public ManualResolution resolution;

    public final int LIZJ() {
        return this.bitRate;
    }

    public final ManualResolution LIZLLL() {
        return this.resolution;
    }

    public final void LJ(int i) {
        this.bitRate = i;
    }

    public final void LJFF(ManualResolution manualResolution) {
        this.resolution = manualResolution;
    }

    public FeedManualResolutionChangedParams(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        LIZIZ(sourceId);
    }
}
