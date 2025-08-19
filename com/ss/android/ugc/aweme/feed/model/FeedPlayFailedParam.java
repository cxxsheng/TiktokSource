package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.playerkit.model.MediaError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPlayFailedParam extends FeedPlayBaseParam {
    public final MediaError error;

    public final MediaError LIZJ() {
        return this.error;
    }

    public FeedPlayFailedParam(MediaError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        LIZIZ(error.sourceId);
    }
}
