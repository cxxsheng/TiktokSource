package com.ss.android.ugc.aweme.services.share_story.tasks;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageInfo {
    public final int height;
    public final String path;
    public final int width;

    public final int getHeight() {
        return this.height;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getWidth() {
        return this.width;
    }

    public ImageInfo(String path, int i, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.width = i;
        this.height = i2;
    }
}
