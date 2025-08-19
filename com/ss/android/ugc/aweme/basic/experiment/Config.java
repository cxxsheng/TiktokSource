package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Config {

    @SerializedName("move_tool_cache")
    public final Boolean needMoveToolCache;

    @SerializedName("tool_data")
    public final TopToolsEntranceStruct toolData;

    public final Config copy(TopToolsEntranceStruct topToolsEntranceStruct, Boolean bool) {
        return new Config(topToolsEntranceStruct, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return Intrinsics.areEqual(this.toolData, config.toolData) && Intrinsics.areEqual(this.needMoveToolCache, config.needMoveToolCache);
    }

    public int hashCode() {
        TopToolsEntranceStruct topToolsEntranceStruct = this.toolData;
        int iHashCode = (topToolsEntranceStruct == null ? 0 : topToolsEntranceStruct.hashCode()) * 31;
        Boolean bool = this.needMoveToolCache;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(toolData=");
        sb.append(this.toolData);
        sb.append(", needMoveToolCache=");
        sb.append(this.needMoveToolCache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getNeedMoveToolCache() {
        return this.needMoveToolCache;
    }

    public final TopToolsEntranceStruct getToolData() {
        return this.toolData;
    }

    public Config() {
        this(null, Boolean.TRUE);
    }

    public Config(TopToolsEntranceStruct topToolsEntranceStruct, Boolean bool) {
        this.toolData = topToolsEntranceStruct;
        this.needMoveToolCache = bool;
    }
}
