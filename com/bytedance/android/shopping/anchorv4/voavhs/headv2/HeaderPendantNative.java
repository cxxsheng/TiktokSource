package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import X.C331490CsK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeaderPendantNative implements Serializable {

    @SerializedName("expand")
    public final boolean expand;

    @SerializedName("tabs")
    public final List<C331490CsK> headerTabs;

    @SerializedName("max_tab_num")
    public final Integer maxTabNum;

    @SerializedName("new_style")
    public final boolean newStyle;

    public final HeaderPendantNative copy(List<C331490CsK> list, boolean z, Integer num, boolean z2) {
        return new HeaderPendantNative(list, z, num, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderPendantNative)) {
            return false;
        }
        HeaderPendantNative headerPendantNative = (HeaderPendantNative) obj;
        return Intrinsics.areEqual(this.headerTabs, headerPendantNative.headerTabs) && this.expand == headerPendantNative.expand && Intrinsics.areEqual(this.maxTabNum, headerPendantNative.maxTabNum) && this.newStyle == headerPendantNative.newStyle;
    }

    public int hashCode() {
        List<C331490CsK> list = this.headerTabs;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.expand ? 1231 : 1237)) * 31;
        Integer num = this.maxTabNum;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.newStyle ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderPendantNative(headerTabs=");
        sb.append(this.headerTabs);
        sb.append(", expand=");
        sb.append(this.expand);
        sb.append(", maxTabNum=");
        sb.append(this.maxTabNum);
        sb.append(", newStyle=");
        sb.append(this.newStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getExpand() {
        return this.expand;
    }

    public final List<C331490CsK> getHeaderTabs() {
        return this.headerTabs;
    }

    public final Integer getMaxTabNum() {
        return this.maxTabNum;
    }

    public final boolean getNewStyle() {
        return this.newStyle;
    }

    public HeaderPendantNative() {
        this(null, false, null, false);
    }

    public HeaderPendantNative(List<C331490CsK> list, boolean z, Integer num, boolean z2) {
        this.headerTabs = list;
        this.expand = z;
        this.maxTabNum = num;
        this.newStyle = z2;
    }
}
