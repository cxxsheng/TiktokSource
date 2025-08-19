package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinImageElement implements Serializable {

    @SerializedName("resource_name")
    public final String resourceName;

    @SerializedName("tint_color")
    public final List<String> tintColor;

    @SerializedName("url")
    public final String url;

    public final ECLiveSkinImageElement copy(String str, List<String> list, String str2) {
        return new ECLiveSkinImageElement(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinImageElement)) {
            return false;
        }
        ECLiveSkinImageElement eCLiveSkinImageElement = (ECLiveSkinImageElement) obj;
        return Intrinsics.areEqual(this.resourceName, eCLiveSkinImageElement.resourceName) && Intrinsics.areEqual(this.tintColor, eCLiveSkinImageElement.tintColor) && Intrinsics.areEqual(this.url, eCLiveSkinImageElement.url);
    }

    public int hashCode() {
        String str = this.resourceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.tintColor;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinImageElement(resourceName=");
        sb.append(this.resourceName);
        sb.append(", tintColor=");
        sb.append(this.tintColor);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getResourceName() {
        return this.resourceName;
    }

    public final List<String> getTintColor() {
        return this.tintColor;
    }

    public final String getUrl() {
        return this.url;
    }

    public ECLiveSkinImageElement() {
        this(null, null, null);
    }

    public ECLiveSkinImageElement(String str, List<String> list, String str2) {
        this.resourceName = str;
        this.tintColor = list;
        this.url = str2;
    }
}
