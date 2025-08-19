package com.ss.android.ugc.aweme.c2feed.flow;

import X.C787702vg;
import X.C921203c7;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultHomePageApiBodyExt implements C2FeedApiBodyExt {
    public static DefaultHomePageApiBodyExt LJJIIJ() {
        return new DefaultHomePageApiBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final void LJIILIIL(JsonObject json, C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final boolean LJIILLIIL(C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }
}
