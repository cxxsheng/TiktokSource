package com.bytedance.android.livesdk.livecommerce.skin.model;

import X.C0OPB;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinBackgroundElement implements Serializable {
    public static final C0OPB Companion = new C0OPB();

    @SerializedName("color")
    public final List<String> color;

    @SerializedName("image")
    public final ECLiveSkinImageElement image;

    public final ECLiveSkinBackgroundElement copy(ECLiveSkinImageElement eCLiveSkinImageElement, List<String> list) {
        return new ECLiveSkinBackgroundElement(eCLiveSkinImageElement, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinBackgroundElement)) {
            return false;
        }
        ECLiveSkinBackgroundElement eCLiveSkinBackgroundElement = (ECLiveSkinBackgroundElement) obj;
        return Intrinsics.areEqual(this.image, eCLiveSkinBackgroundElement.image) && Intrinsics.areEqual(this.color, eCLiveSkinBackgroundElement.color);
    }

    public int hashCode() {
        ECLiveSkinImageElement eCLiveSkinImageElement = this.image;
        int iHashCode = (eCLiveSkinImageElement == null ? 0 : eCLiveSkinImageElement.hashCode()) * 31;
        List<String> list = this.color;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinBackgroundElement(image=");
        sb.append(this.image);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getColor() {
        return this.color;
    }

    public final ECLiveSkinImageElement getImage() {
        return this.image;
    }

    public ECLiveSkinBackgroundElement() {
        this(null, null);
    }

    public ECLiveSkinBackgroundElement(ECLiveSkinImageElement eCLiveSkinImageElement, List<String> list) {
        this.image = eCLiveSkinImageElement;
        this.color = list;
    }
}
