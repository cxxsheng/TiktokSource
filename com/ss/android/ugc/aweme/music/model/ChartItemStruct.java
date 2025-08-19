package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ChartItemStruct {

    @SerializedName("heat")
    public final Integer heat;

    @SerializedName("item_info")
    public final Aweme itemInfo;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartItemStruct)) {
            return false;
        }
        ChartItemStruct chartItemStruct = (ChartItemStruct) obj;
        return Intrinsics.areEqual(this.itemInfo, chartItemStruct.itemInfo) && Intrinsics.areEqual(this.heat, chartItemStruct.heat);
    }

    public final int hashCode() {
        Aweme aweme = this.itemInfo;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Integer num = this.heat;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartItemStruct(itemInfo=");
        sb.append(this.itemInfo);
        sb.append(", heat=");
        sb.append(this.heat);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ChartItemStruct(Aweme aweme, Integer num) {
        this.itemInfo = aweme;
        this.heat = num;
    }
}
