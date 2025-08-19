package com.bytedance.locallife.poi.dito.mob;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChunkInfo implements Serializable {

    @SerializedName("chunk_dito_parse_end_time")
    public Long chunkDitoParseEndTime;

    @SerializedName("chunk_read_end_time")
    public Long chunkReadEndTime;

    public final ChunkInfo copy(Long l, Long l2) {
        return new ChunkInfo(l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChunkInfo)) {
            return false;
        }
        ChunkInfo chunkInfo = (ChunkInfo) obj;
        return Intrinsics.areEqual(this.chunkReadEndTime, chunkInfo.chunkReadEndTime) && Intrinsics.areEqual(this.chunkDitoParseEndTime, chunkInfo.chunkDitoParseEndTime);
    }

    public int hashCode() {
        Long l = this.chunkReadEndTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.chunkDitoParseEndTime;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkInfo(chunkReadEndTime=");
        sb.append(this.chunkReadEndTime);
        sb.append(", chunkDitoParseEndTime=");
        sb.append(this.chunkDitoParseEndTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getChunkDitoParseEndTime() {
        return this.chunkDitoParseEndTime;
    }

    public final Long getChunkReadEndTime() {
        return this.chunkReadEndTime;
    }

    public ChunkInfo() {
        this(null, null);
    }

    public final void setChunkDitoParseEndTime(Long l) {
        this.chunkDitoParseEndTime = l;
    }

    public final void setChunkReadEndTime(Long l) {
        this.chunkReadEndTime = l;
    }

    public ChunkInfo(Long l, Long l2) {
        this.chunkReadEndTime = l;
        this.chunkDitoParseEndTime = l2;
    }
}
