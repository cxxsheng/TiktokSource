package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Divider implements Serializable {

    @SerializedName("background")
    public final Background background;

    @SerializedName("image")
    public final ImageModel image;

    public final Divider copy(Background background, ImageModel imageModel) {
        return new Divider(background, imageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Divider)) {
            return false;
        }
        Divider divider = (Divider) obj;
        return Intrinsics.areEqual(this.background, divider.background) && Intrinsics.areEqual(this.image, divider.image);
    }

    public int hashCode() {
        Background background = this.background;
        int iHashCode = (background == null ? 0 : background.hashCode()) * 31;
        ImageModel imageModel = this.image;
        return iHashCode + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Divider(background=");
        sb.append(this.background);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Background getBackground() {
        return this.background;
    }

    public final ImageModel getImage() {
        return this.image;
    }

    public Divider() {
        this(null, null);
    }

    public Divider(Background background, ImageModel imageModel) {
        this.background = background;
        this.image = imageModel;
    }
}
