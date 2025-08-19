package com.ss.android.ugc.aweme.commerce.sdk.markanchor.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AnchorTab implements Serializable {

    @SerializedName("text")
    public final String text;

    @SerializedName("toast")
    public final String toast;

    @SerializedName("type")
    public final Long type;

    public final AnchorTab copy(Long l, String str, String str2) {
        return new AnchorTab(l, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorTab)) {
            return false;
        }
        AnchorTab anchorTab = (AnchorTab) obj;
        return Intrinsics.areEqual(this.type, anchorTab.type) && Intrinsics.areEqual(this.text, anchorTab.text) && Intrinsics.areEqual(this.toast, anchorTab.toast);
    }

    public int hashCode() {
        Long l = this.type;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.toast;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorTab(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getToast() {
        return this.toast;
    }

    public final Long getType() {
        return this.type;
    }

    public AnchorTab() {
        this(null, null, null);
    }

    public AnchorTab(Long l, String str, String str2) {
        this.type = l;
        this.text = str;
        this.toast = str2;
    }
}
