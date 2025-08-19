package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DiggChangeEvent {
    public final Aweme LIZ;
    public final boolean LIZIZ;

    public final Aweme getAweme() {
        return this.LIZ;
    }

    public final boolean getType() {
        return this.LIZIZ;
    }

    public DiggChangeEvent(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = z;
    }
}
