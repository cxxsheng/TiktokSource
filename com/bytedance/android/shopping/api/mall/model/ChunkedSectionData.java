package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ChunkedSectionData {

    @SerializedName("section_infos")
    public final List<ChunkedTrackAndRec> chunkInfo;

    @SerializedName("section_id")
    public final String chunkSectionId;

    public final ChunkedSectionData copy(String str, List<ChunkedTrackAndRec> list) {
        return new ChunkedSectionData(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChunkedSectionData)) {
            return false;
        }
        ChunkedSectionData chunkedSectionData = (ChunkedSectionData) obj;
        return Intrinsics.areEqual(this.chunkSectionId, chunkedSectionData.chunkSectionId) && Intrinsics.areEqual(this.chunkInfo, chunkedSectionData.chunkInfo);
    }

    public int hashCode() {
        String str = this.chunkSectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ChunkedTrackAndRec> list = this.chunkInfo;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkedSectionData(chunkSectionId=");
        sb.append(this.chunkSectionId);
        sb.append(", chunkInfo=");
        sb.append(this.chunkInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ChunkedTrackAndRec> getChunkInfo() {
        return this.chunkInfo;
    }

    public final String getChunkSectionId() {
        return this.chunkSectionId;
    }

    public ChunkedSectionData() {
        this(null, null);
    }

    public ChunkedSectionData(String str, List<ChunkedTrackAndRec> list) {
        this.chunkSectionId = str;
        this.chunkInfo = list;
    }
}
