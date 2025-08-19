package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdData {

    @SerializedName("show_pot")
    public final Boolean showPot;

    public final AdData copy(Boolean bool) {
        return new AdData(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AdData) && Intrinsics.areEqual(this.showPot, ((AdData) obj).showPot);
    }

    public int hashCode() {
        Boolean bool = this.showPot;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdData(showPot=");
        sb.append(this.showPot);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getShowPot() {
        return this.showPot;
    }

    public AdData() {
        this(null);
    }

    public AdData(Boolean bool) {
        this.showPot = bool;
    }
}
