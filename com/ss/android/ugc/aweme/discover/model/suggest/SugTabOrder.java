package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SugTabOrder implements Serializable {

    @SerializedName("new_index")
    public final Integer newIndex;

    @SerializedName("tab_type")
    public final String tabType;

    public final SugTabOrder copy(String str, Integer num) {
        return new SugTabOrder(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SugTabOrder)) {
            return false;
        }
        SugTabOrder sugTabOrder = (SugTabOrder) obj;
        return Intrinsics.areEqual(this.tabType, sugTabOrder.tabType) && Intrinsics.areEqual(this.newIndex, sugTabOrder.newIndex);
    }

    public int hashCode() {
        String str = this.tabType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.newIndex;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SugTabOrder(tabType=");
        sb.append(this.tabType);
        sb.append(", newIndex=");
        sb.append(this.newIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getNewIndex() {
        return this.newIndex;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public SugTabOrder() {
        this(null, 0);
    }

    public SugTabOrder(String str, Integer num) {
        this.tabType = str;
        this.newIndex = num;
    }
}
