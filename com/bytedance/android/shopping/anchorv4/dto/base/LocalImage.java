package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LocalImage implements Serializable {

    @SerializedName("height")
    public final int height;

    @SerializedName("resource_name")
    public final String name;

    @SerializedName("width")
    public final int width;

    public final LocalImage copy(String str, int i, int i2) {
        return new LocalImage(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalImage)) {
            return false;
        }
        LocalImage localImage = (LocalImage) obj;
        return Intrinsics.areEqual(this.name, localImage.name) && this.width == localImage.width && this.height == localImage.height;
    }

    public int hashCode() {
        String str = this.name;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalImage(name=");
        sb.append(this.name);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getName() {
        return this.name;
    }

    public final int getWidth() {
        return this.width;
    }

    public LocalImage() {
        this(null, 0, 0);
    }

    public LocalImage(String str, int i, int i2) {
        this.name = str;
        this.width = i;
        this.height = i2;
    }
}
