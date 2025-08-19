package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AnchorPostExtra implements Serializable {

    @SerializedName("anchor_content")
    public final String anchorContent;

    @SerializedName("is_recommend")
    public final Boolean isRecommend;

    public final AnchorPostExtra copy(Boolean bool, String str) {
        return new AnchorPostExtra(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorPostExtra)) {
            return false;
        }
        AnchorPostExtra anchorPostExtra = (AnchorPostExtra) obj;
        return Intrinsics.areEqual(this.isRecommend, anchorPostExtra.isRecommend) && Intrinsics.areEqual(this.anchorContent, anchorPostExtra.anchorContent);
    }

    public int hashCode() {
        Boolean bool = this.isRecommend;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.anchorContent;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorPostExtra(isRecommend=");
        sb.append(this.isRecommend);
        sb.append(", anchorContent=");
        sb.append(this.anchorContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorContent() {
        return this.anchorContent;
    }

    public final Boolean isRecommend() {
        return this.isRecommend;
    }

    public AnchorPostExtra() {
        this(Boolean.FALSE, "{}");
    }

    public AnchorPostExtra(Boolean bool, String str) {
        this.isRecommend = bool;
        this.anchorContent = str;
    }
}
