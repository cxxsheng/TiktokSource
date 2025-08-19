package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyMaskLayerStruct implements Serializable {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName("index")
    public final int index;

    @SerializedName("show_time")
    public final float showTime;

    public final NearbyMaskLayerStruct copy(String str, int i, float f) {
        return new NearbyMaskLayerStruct(str, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyMaskLayerStruct)) {
            return false;
        }
        NearbyMaskLayerStruct nearbyMaskLayerStruct = (NearbyMaskLayerStruct) obj;
        return Intrinsics.areEqual(this.awemeId, nearbyMaskLayerStruct.awemeId) && this.index == nearbyMaskLayerStruct.index && Float.compare(this.showTime, nearbyMaskLayerStruct.showTime) == 0;
    }

    public int hashCode() {
        String str = this.awemeId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.index) * 31) + Float.floatToIntBits(this.showTime);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyMaskLayerStruct(awemeId=");
        sb.append(this.awemeId);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", showTime=");
        sb.append(this.showTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getIndex() {
        return this.index;
    }

    public final float getShowTime() {
        return this.showTime;
    }

    public NearbyMaskLayerStruct() {
        this(null, -1, -1.0f);
    }

    public NearbyMaskLayerStruct(String str, int i, float f) {
        this.awemeId = str;
        this.index = i;
        this.showTime = f;
    }
}
