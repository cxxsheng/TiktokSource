package com.ss.android.ugc.aweme.enterprise.shop.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImageInfo implements Serializable {

    @SerializedName("height")
    public final int height;

    @SerializedName("pic_uri")
    public final String imageUri;

    @SerializedName("pic_urls")
    public final ArrayList<String> imageUrlList;
    public int source;

    @SerializedName("width")
    public final int width;

    public final ImageInfo copy(int i, int i2, String str, ArrayList<String> arrayList) {
        return new ImageInfo(i, i2, str, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        return this.width == imageInfo.width && this.height == imageInfo.height && Intrinsics.areEqual(this.imageUri, imageInfo.imageUri) && Intrinsics.areEqual(this.imageUrlList, imageInfo.imageUrlList);
    }

    public int hashCode() {
        int i = ((this.width * 31) + this.height) * 31;
        String str = this.imageUri;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<String> arrayList = this.imageUrlList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageInfo(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", imageUri=");
        sb.append(this.imageUri);
        sb.append(", imageUrlList=");
        sb.append(this.imageUrlList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageUri() {
        return this.imageUri;
    }

    public final ArrayList<String> getImageUrlList() {
        return this.imageUrlList;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getWidth() {
        return this.width;
    }

    public ImageInfo() {
        this(0, 0, null, null);
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public ImageInfo(int i, int i2, String str, ArrayList<String> arrayList) {
        this.width = i;
        this.height = i2;
        this.imageUri = str;
        this.imageUrlList = arrayList;
    }
}
