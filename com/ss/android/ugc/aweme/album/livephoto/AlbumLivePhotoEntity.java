package com.ss.android.ugc.aweme.album.livephoto;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AlbumLivePhotoEntity {
    public final boolean isLivePhoto;
    public final String path;

    private Object[] getObjects() {
        return new Object[]{this.path, Boolean.valueOf(this.isLivePhoto)};
    }

    public final AlbumLivePhotoEntity copy(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new AlbumLivePhotoEntity(path, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AlbumLivePhotoEntity) {
            return CheckNpe.checkEqual(((AlbumLivePhotoEntity) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AlbumLivePhotoEntity:%s,%s", getObjects());
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean isLivePhoto() {
        return this.isLivePhoto;
    }

    public AlbumLivePhotoEntity() {
        this("", false);
    }

    public AlbumLivePhotoEntity(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.isLivePhoto = z;
    }
}
