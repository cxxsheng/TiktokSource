package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HeaderPreviewMeta implements Serializable {

    @SerializedName("default_position")
    public final Integer defaultPosition;

    @SerializedName("sku_tabs")
    public final List<String> skuTabs;

    public final HeaderPreviewMeta copy(List<String> list, Integer num) {
        return new HeaderPreviewMeta(list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderPreviewMeta)) {
            return false;
        }
        HeaderPreviewMeta headerPreviewMeta = (HeaderPreviewMeta) obj;
        return Intrinsics.areEqual(this.skuTabs, headerPreviewMeta.skuTabs) && Intrinsics.areEqual(this.defaultPosition, headerPreviewMeta.defaultPosition);
    }

    public int hashCode() {
        List<String> list = this.skuTabs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.defaultPosition;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderPreviewMeta(skuTabs=");
        sb.append(this.skuTabs);
        sb.append(", defaultPosition=");
        sb.append(this.defaultPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDefaultPosition() {
        return this.defaultPosition;
    }

    public final List<String> getSkuTabs() {
        return this.skuTabs;
    }

    public HeaderPreviewMeta() {
        this(null, null);
    }

    public HeaderPreviewMeta(List<String> list, Integer num) {
        this.skuTabs = list;
        this.defaultPosition = num;
    }
}
