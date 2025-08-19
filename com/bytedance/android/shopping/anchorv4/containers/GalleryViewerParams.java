package com.bytedance.android.shopping.anchorv4.containers;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class GalleryViewerParams implements Serializable {
    public final int galleryIndex;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.galleryIndex)};
    }

    public final GalleryViewerParams copy(int i) {
        return new GalleryViewerParams(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GalleryViewerParams) {
            return CheckNpe.checkEqual(((GalleryViewerParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GalleryViewerParams:%s", LIZ());
    }

    public final int getGalleryIndex() {
        return this.galleryIndex;
    }

    public GalleryViewerParams() {
        this(0);
    }

    public GalleryViewerParams(int i) {
        this.galleryIndex = i;
    }
}
