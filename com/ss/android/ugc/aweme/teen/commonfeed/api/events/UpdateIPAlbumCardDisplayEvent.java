package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class UpdateIPAlbumCardDisplayEvent {
    public final TeenAlbumInfo LIZ;

    public final TeenAlbumInfo getAlbumInfo() {
        return this.LIZ;
    }

    public UpdateIPAlbumCardDisplayEvent(TeenAlbumInfo albumInfo) {
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        this.LIZ = albumInfo;
    }
}
