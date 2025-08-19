package com.ss.android.ugc.aweme.services.composer.flow.result;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EccsAlbumFlowItem {
    public final boolean isVideo;
    public final String uri;

    public final String getUri() {
        return this.uri;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }

    public EccsAlbumFlowItem(String uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.isVideo = z;
    }
}
