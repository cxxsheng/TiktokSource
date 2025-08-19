package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinTextElement implements Serializable {

    @SerializedName("color")
    public final List<String> color;

    @SerializedName("font_size")
    public final int fontSize;

    @SerializedName("font_weight")
    public final int fontWeight;

    public final ECLiveSkinTextElement copy(int i, List<String> list, int i2) {
        return new ECLiveSkinTextElement(i, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinTextElement)) {
            return false;
        }
        ECLiveSkinTextElement eCLiveSkinTextElement = (ECLiveSkinTextElement) obj;
        return this.fontSize == eCLiveSkinTextElement.fontSize && Intrinsics.areEqual(this.color, eCLiveSkinTextElement.color) && this.fontWeight == eCLiveSkinTextElement.fontWeight;
    }

    public int hashCode() {
        int i = this.fontSize * 31;
        List<String> list = this.color;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + this.fontWeight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinTextElement(fontSize=");
        sb.append(this.fontSize);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", fontWeight=");
        sb.append(this.fontWeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getColor() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public ECLiveSkinTextElement() {
        this(0, null, 0);
    }

    public ECLiveSkinTextElement(int i, List<String> list, int i2) {
        this.fontSize = i;
        this.color = list;
        this.fontWeight = i2;
    }
}
