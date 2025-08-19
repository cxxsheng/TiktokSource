package com.ss.android.ugc.aweme.teen.albumfeed.api;

import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumRecentEvent {
    public final TeenAlbumInfo LIZ;

    public final TeenAlbumInfo getInfo() {
        return this.LIZ;
    }

    public TeenAlbumRecentEvent(TeenAlbumInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }
}
