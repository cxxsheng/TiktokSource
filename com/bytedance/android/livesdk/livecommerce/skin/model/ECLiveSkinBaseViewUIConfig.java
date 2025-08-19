package com.bytedance.android.livesdk.livecommerce.skin.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveSkinBaseViewUIConfig extends AbsECLiveSkinBaseUIConfig {

    @SerializedName("bg")
    public final ECLiveSkinBackgroundElement background;

    @SerializedName("border")
    public final ECLiveSkinBorderElement border;

    @SerializedName("image")
    public final ECLiveSkinImageElement image;

    @SerializedName("radius")
    public final List<Integer> radius;

    @SerializedName("text")
    public final ECLiveSkinTextElement text;

    public final ECLiveSkinBaseViewUIConfig copy(ECLiveSkinTextElement eCLiveSkinTextElement, ECLiveSkinImageElement eCLiveSkinImageElement, ECLiveSkinBackgroundElement eCLiveSkinBackgroundElement, ECLiveSkinBorderElement eCLiveSkinBorderElement, List<Integer> list) {
        return new ECLiveSkinBaseViewUIConfig(eCLiveSkinTextElement, eCLiveSkinImageElement, eCLiveSkinBackgroundElement, eCLiveSkinBorderElement, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveSkinBaseViewUIConfig)) {
            return false;
        }
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig = (ECLiveSkinBaseViewUIConfig) obj;
        return Intrinsics.areEqual(this.text, eCLiveSkinBaseViewUIConfig.text) && Intrinsics.areEqual(this.image, eCLiveSkinBaseViewUIConfig.image) && Intrinsics.areEqual(this.background, eCLiveSkinBaseViewUIConfig.background) && Intrinsics.areEqual(this.border, eCLiveSkinBaseViewUIConfig.border) && Intrinsics.areEqual(this.radius, eCLiveSkinBaseViewUIConfig.radius);
    }

    public int hashCode() {
        ECLiveSkinTextElement eCLiveSkinTextElement = this.text;
        int iHashCode = (eCLiveSkinTextElement == null ? 0 : eCLiveSkinTextElement.hashCode()) * 31;
        ECLiveSkinImageElement eCLiveSkinImageElement = this.image;
        int iHashCode2 = (iHashCode + (eCLiveSkinImageElement == null ? 0 : eCLiveSkinImageElement.hashCode())) * 31;
        ECLiveSkinBackgroundElement eCLiveSkinBackgroundElement = this.background;
        int iHashCode3 = (iHashCode2 + (eCLiveSkinBackgroundElement == null ? 0 : eCLiveSkinBackgroundElement.hashCode())) * 31;
        ECLiveSkinBorderElement eCLiveSkinBorderElement = this.border;
        int iHashCode4 = (iHashCode3 + (eCLiveSkinBorderElement == null ? 0 : eCLiveSkinBorderElement.hashCode())) * 31;
        List<Integer> list = this.radius;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinBaseViewUIConfig(text=");
        sb.append(this.text);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", border=");
        sb.append(this.border);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECLiveSkinBackgroundElement getBackground() {
        return this.background;
    }

    public final ECLiveSkinBorderElement getBorder() {
        return this.border;
    }

    public final ECLiveSkinImageElement getImage() {
        return this.image;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig
    public List<Integer> getRadius() {
        return this.radius;
    }

    public final ECLiveSkinTextElement getText() {
        return this.text;
    }

    public ECLiveSkinBaseViewUIConfig() {
        this(null, null, null, null, null);
    }

    public ECLiveSkinBaseViewUIConfig(ECLiveSkinTextElement eCLiveSkinTextElement, ECLiveSkinImageElement eCLiveSkinImageElement, ECLiveSkinBackgroundElement eCLiveSkinBackgroundElement, ECLiveSkinBorderElement eCLiveSkinBorderElement, List<Integer> list) {
        this.text = eCLiveSkinTextElement;
        this.image = eCLiveSkinImageElement;
        this.background = eCLiveSkinBackgroundElement;
        this.border = eCLiveSkinBorderElement;
        this.radius = list;
    }
}
