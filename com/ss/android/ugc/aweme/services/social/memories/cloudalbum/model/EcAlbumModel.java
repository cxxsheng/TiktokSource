package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EcAlbumModel {
    public final long albumId;
    public final String albumName;
    public final String coverAssetId;
    public final String coverPath;
    public final String coverUrl;

    public final EcAlbumModel copy(long j, String albumName, String str, String str2, String coverAssetId) {
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        Intrinsics.checkNotNullParameter(coverAssetId, "coverAssetId");
        return new EcAlbumModel(j, albumName, str, str2, coverAssetId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcAlbumModel)) {
            return false;
        }
        EcAlbumModel ecAlbumModel = (EcAlbumModel) obj;
        return this.albumId == ecAlbumModel.albumId && Intrinsics.areEqual(this.albumName, ecAlbumModel.albumName) && Intrinsics.areEqual(this.coverPath, ecAlbumModel.coverPath) && Intrinsics.areEqual(this.coverUrl, ecAlbumModel.coverUrl) && Intrinsics.areEqual(this.coverAssetId, ecAlbumModel.coverAssetId);
    }

    public int hashCode() {
        long j = this.albumId;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.albumName.hashCode()) * 31;
        String str = this.coverPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverUrl;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.coverAssetId.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumModel(albumId=");
        sb.append(this.albumId);
        sb.append(", albumName=");
        sb.append(this.albumName);
        sb.append(", coverPath=");
        sb.append(this.coverPath);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", coverAssetId=");
        sb.append(this.coverAssetId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final String getCoverAssetId() {
        return this.coverAssetId;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public EcAlbumModel(long j, String albumName, String str, String str2, String coverAssetId) {
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        Intrinsics.checkNotNullParameter(coverAssetId, "coverAssetId");
        this.albumId = j;
        this.albumName = albumName;
        this.coverPath = str;
        this.coverUrl = str2;
        this.coverAssetId = coverAssetId;
    }
}
