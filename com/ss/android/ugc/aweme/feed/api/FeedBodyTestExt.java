package com.ss.android.ugc.aweme.feed.api;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedBodyTestExt implements FeedApiBodyExt {
    public static FeedBodyTestExt LJJIIJ() {
        return new FeedBodyTestExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
    }
}
