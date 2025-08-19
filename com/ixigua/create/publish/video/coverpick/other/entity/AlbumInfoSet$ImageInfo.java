package com.ixigua.create.publish.video.coverpick.other.entity;

import android.net.Uri;

/* loaded from: classes30.dex */
public class AlbumInfoSet$ImageInfo extends AlbumInfoSet$MediaInfo {
    public static final long serialVersionUID = 5208878923301253439L;
    public Uri imagePath;

    @Override // com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo
    public int getMediaType() {
        return 1;
    }

    public Uri getImagePath() {
        return this.imagePath;
    }

    @Override // com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo
    public Uri getShowImagePath() {
        return getImagePath();
    }

    public void setImagePath(Uri uri) {
        this.imagePath = uri;
    }
}
