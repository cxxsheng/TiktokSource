package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.ChunkInfo;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes17.dex */
public final class ExtraInfo implements Serializable {

    @SerializedName("chunk_info")
    public ChunkInfo chunkInfo;

    @SerializedName("time_cost")
    public Map<String, ? extends Object> serverTimeCost;

    @SerializedName("version")
    public String version;

    public final ChunkInfo getChunkInfo() {
        return this.chunkInfo;
    }

    public final Map<String, Object> getServerTimeCost() {
        return this.serverTimeCost;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setChunkInfo(ChunkInfo chunkInfo) {
        this.chunkInfo = chunkInfo;
    }

    public final void setServerTimeCost(Map<String, ? extends Object> map) {
        this.serverTimeCost = map;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
