package com.ss.android.ugc.aweme.poi.collect.net;

import com.bytedance.locallife.model.response.BaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCollectResponse extends BaseResponse implements Serializable {

    @SerializedName("collect_count")
    public final Integer collectCount;

    @SerializedName("diamond_collect_entry_edu_schema")
    public final CollectEduScheme collectEduSchema;

    @SerializedName("collect_edu_style")
    public final int collectEduStyle;

    @SerializedName("has_diamond_collect_entry")
    public final Boolean nearbyCollectEntry;

    @SerializedName("scene_info")
    public final PoiCollectSceneInfoStruct sceneInfoStruct;

    public final PoiCollectResponse copy(Integer num, PoiCollectSceneInfoStruct poiCollectSceneInfoStruct, Boolean bool, int i, CollectEduScheme collectEduScheme) {
        return new PoiCollectResponse(num, poiCollectSceneInfoStruct, bool, i, collectEduScheme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCollectResponse)) {
            return false;
        }
        PoiCollectResponse poiCollectResponse = (PoiCollectResponse) obj;
        return Intrinsics.areEqual(this.collectCount, poiCollectResponse.collectCount) && Intrinsics.areEqual(this.sceneInfoStruct, poiCollectResponse.sceneInfoStruct) && Intrinsics.areEqual(this.nearbyCollectEntry, poiCollectResponse.nearbyCollectEntry) && this.collectEduStyle == poiCollectResponse.collectEduStyle && Intrinsics.areEqual(this.collectEduSchema, poiCollectResponse.collectEduSchema);
    }

    public int hashCode() {
        Integer num = this.collectCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        PoiCollectSceneInfoStruct poiCollectSceneInfoStruct = this.sceneInfoStruct;
        int iHashCode2 = (iHashCode + (poiCollectSceneInfoStruct == null ? 0 : poiCollectSceneInfoStruct.hashCode())) * 31;
        Boolean bool = this.nearbyCollectEntry;
        int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.collectEduStyle) * 31;
        CollectEduScheme collectEduScheme = this.collectEduSchema;
        return iHashCode3 + (collectEduScheme != null ? collectEduScheme.hashCode() : 0);
    }

    @Override // com.bytedance.locallife.model.response.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectResponse(collectCount=");
        sb.append(this.collectCount);
        sb.append(", sceneInfoStruct=");
        sb.append(this.sceneInfoStruct);
        sb.append(", nearbyCollectEntry=");
        sb.append(this.nearbyCollectEntry);
        sb.append(", collectEduStyle=");
        sb.append(this.collectEduStyle);
        sb.append(", collectEduSchema=");
        sb.append(this.collectEduSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCollectCount() {
        return this.collectCount;
    }

    public final CollectEduScheme getCollectEduSchema() {
        return this.collectEduSchema;
    }

    public final int getCollectEduStyle() {
        return this.collectEduStyle;
    }

    public final Boolean getNearbyCollectEntry() {
        return this.nearbyCollectEntry;
    }

    public final PoiCollectSceneInfoStruct getSceneInfoStruct() {
        return this.sceneInfoStruct;
    }

    public PoiCollectResponse() {
        this(null, null, Boolean.FALSE, 0, null);
    }

    public final boolean isFTaskAvailable() {
        PoiCollectSceneInfoStruct poiCollectSceneInfoStruct = this.sceneInfoStruct;
        if (poiCollectSceneInfoStruct != null) {
            if (poiCollectSceneInfoStruct.getTaskCounter() > 0 || this.sceneInfoStruct.getSchema() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public PoiCollectResponse(Integer num, PoiCollectSceneInfoStruct poiCollectSceneInfoStruct, Boolean bool, int i, CollectEduScheme collectEduScheme) {
        this.collectCount = num;
        this.sceneInfoStruct = poiCollectSceneInfoStruct;
        this.nearbyCollectEntry = bool;
        this.collectEduStyle = i;
        this.collectEduSchema = collectEduScheme;
    }
}
