package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EcAlbumResult {
    public final List<EcAlbumModel> albumList;
    public final boolean hasMore;
    public final String nextCursor;

    private Object[] getObjects() {
        return new Object[]{this.albumList, Boolean.valueOf(this.hasMore), this.nextCursor};
    }

    public final EcAlbumResult copy(List<EcAlbumModel> albumList, boolean z, String nextCursor) {
        Intrinsics.checkNotNullParameter(albumList, "albumList");
        Intrinsics.checkNotNullParameter(nextCursor, "nextCursor");
        return new EcAlbumResult(albumList, z, nextCursor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcAlbumResult) {
            return CheckNpe.checkEqual(((EcAlbumResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcAlbumResult:%s,%s,%s", getObjects());
    }

    public final List<EcAlbumModel> getAlbumList() {
        return this.albumList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public EcAlbumResult(List<EcAlbumModel> albumList, boolean z, String nextCursor) {
        Intrinsics.checkNotNullParameter(albumList, "albumList");
        Intrinsics.checkNotNullParameter(nextCursor, "nextCursor");
        this.albumList = albumList;
        this.hasMore = z;
        this.nextCursor = nextCursor;
    }
}
