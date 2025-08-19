package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LynxTopbarData implements Serializable {

    @SerializedName("bar_type")
    public final int barType;

    @SerializedName("card_tab_info")
    public final List<CardTabInfo> cardTabInfos;

    @SerializedName("new_shelf")
    public final NewTopBarData newShelf;

    public final LynxTopbarData copy(List<CardTabInfo> list, int i, NewTopBarData newShelf) {
        Intrinsics.checkNotNullParameter(newShelf, "newShelf");
        return new LynxTopbarData(list, i, newShelf);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxTopbarData)) {
            return false;
        }
        LynxTopbarData lynxTopbarData = (LynxTopbarData) obj;
        return Intrinsics.areEqual(this.cardTabInfos, lynxTopbarData.cardTabInfos) && this.barType == lynxTopbarData.barType && Intrinsics.areEqual(this.newShelf, lynxTopbarData.newShelf);
    }

    public int hashCode() {
        List<CardTabInfo> list = this.cardTabInfos;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.barType) * 31) + this.newShelf.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxTopbarData(cardTabInfos=");
        sb.append(this.cardTabInfos);
        sb.append(", barType=");
        sb.append(this.barType);
        sb.append(", newShelf=");
        sb.append(this.newShelf);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBarType() {
        return this.barType;
    }

    public final List<CardTabInfo> getCardTabInfos() {
        return this.cardTabInfos;
    }

    public final NewTopBarData getNewShelf() {
        return this.newShelf;
    }

    public LynxTopbarData(List<CardTabInfo> list, int i, NewTopBarData newShelf) {
        Intrinsics.checkNotNullParameter(newShelf, "newShelf");
        this.cardTabInfos = list;
        this.barType = i;
        this.newShelf = newShelf;
    }
}
