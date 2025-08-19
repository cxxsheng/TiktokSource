package com.ss.android.ugc.aweme.services.composer.flow.result;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AlbumEditFlowItem {
    public final String editedPath;
    public final int height;
    public final boolean isVideo;
    public final String path;
    public final int width;

    public final String getEditedPath() {
        return this.editedPath;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }

    public AlbumEditFlowItem(String path, String str, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.editedPath = str;
        this.isVideo = z;
        this.width = i;
        this.height = i2;
    }
}
