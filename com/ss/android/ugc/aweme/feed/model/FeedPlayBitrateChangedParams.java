package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedPlayBitrateChangedParams extends FeedPlayBaseParam {
    public int bitRate;
    public IResolution resolution;

    public final int LIZJ() {
        return this.bitRate;
    }

    public final IResolution LIZLLL() {
        return this.resolution;
    }

    public final void LJ(int i) {
        this.bitRate = i;
    }

    public final void LJFF(IResolution iResolution) {
        this.resolution = iResolution;
    }

    public FeedPlayBitrateChangedParams(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        LIZIZ(sourceId);
    }
}
