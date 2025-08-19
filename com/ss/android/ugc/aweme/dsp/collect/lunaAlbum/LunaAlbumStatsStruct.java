package com.ss.android.ugc.aweme.dsp.collect.lunaAlbum;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LunaAlbumStatsStruct implements Serializable {

    @SerializedName("count_collected")
    public Integer collectionCount;

    @SerializedName("count_shared")
    public Integer shareCount;

    public final LunaAlbumStatsStruct copy(Integer num, Integer num2) {
        return new LunaAlbumStatsStruct(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LunaAlbumStatsStruct)) {
            return false;
        }
        LunaAlbumStatsStruct lunaAlbumStatsStruct = (LunaAlbumStatsStruct) obj;
        return Intrinsics.areEqual(this.collectionCount, lunaAlbumStatsStruct.collectionCount) && Intrinsics.areEqual(this.shareCount, lunaAlbumStatsStruct.shareCount);
    }

    public int hashCode() {
        Integer num = this.collectionCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.shareCount;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaAlbumStatsStruct(collectionCount=");
        sb.append(this.collectionCount);
        sb.append(", shareCount=");
        sb.append(this.shareCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCollectionCount() {
        return this.collectionCount;
    }

    public final Integer getShareCount() {
        return this.shareCount;
    }

    public LunaAlbumStatsStruct() {
        this(null, null);
    }

    public final void setCollectionCount(Integer num) {
        this.collectionCount = num;
    }

    public final void setShareCount(Integer num) {
        this.shareCount = num;
    }

    public LunaAlbumStatsStruct(Integer num, Integer num2) {
        this.collectionCount = num;
        this.shareCount = num2;
    }
}
