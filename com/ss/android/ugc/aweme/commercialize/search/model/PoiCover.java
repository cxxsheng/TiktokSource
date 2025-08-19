package com.ss.android.ugc.aweme.commercialize.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiCover implements Serializable {

    @SerializedName("cover_image")
    public final CoverImage coverImage;

    public final PoiCover copy(CoverImage coverImage) {
        return new PoiCover(coverImage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiCover) && Intrinsics.areEqual(this.coverImage, ((PoiCover) obj).coverImage);
    }

    public int hashCode() {
        CoverImage coverImage = this.coverImage;
        if (coverImage == null) {
            return 0;
        }
        return coverImage.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCover(coverImage=");
        sb.append(this.coverImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CoverImage getCoverImage() {
        return this.coverImage;
    }

    public PoiCover() {
        this(null);
    }

    public PoiCover(CoverImage coverImage) {
        this.coverImage = coverImage;
    }
}
