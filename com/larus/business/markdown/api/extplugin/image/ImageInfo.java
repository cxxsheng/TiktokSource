package com.larus.business.markdown.api.extplugin.image;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ImageInfo {
    public final String imageThumbUrl;
    public final String imageUri;
    public final String imageUrl;

    public final Object[] LIZ() {
        return new Object[]{this.imageUrl, this.imageUri, this.imageThumbUrl};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageInfo) {
            return CheckNpe.checkEqual(((ImageInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageInfo:%s,%s,%s", LIZ());
    }

    public final String getImageThumbUrl() {
        return this.imageThumbUrl;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public ImageInfo(String imageUrl, String imageUri, String imageThumbUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(imageThumbUrl, "imageThumbUrl");
        this.imageUrl = imageUrl;
        this.imageUri = imageUri;
        this.imageThumbUrl = imageThumbUrl;
    }
}
