package com.ss.android.ugc.aweme.feed.model.nearby;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiThemeRankItemStruct implements Serializable {

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

    @SerializedName("rank_index")
    public final int rankIndex;

    @SerializedName("rank_score")
    public final String rankScore;

    public final PoiThemeRankItemStruct copy(SimplePoiInfoStruct simplePoiInfoStruct, int i, String str) {
        return new PoiThemeRankItemStruct(simplePoiInfoStruct, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiThemeRankItemStruct)) {
            return false;
        }
        PoiThemeRankItemStruct poiThemeRankItemStruct = (PoiThemeRankItemStruct) obj;
        return Intrinsics.areEqual(this.poiInfo, poiThemeRankItemStruct.poiInfo) && this.rankIndex == poiThemeRankItemStruct.rankIndex && Intrinsics.areEqual(this.rankScore, poiThemeRankItemStruct.rankScore);
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode = (((simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31) + this.rankIndex) * 31;
        String str = this.rankScore;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiThemeRankItemStruct(poiInfo=");
        sb.append(this.poiInfo);
        sb.append(", rankIndex=");
        sb.append(this.rankIndex);
        sb.append(", rankScore=");
        sb.append(this.rankScore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SimplePoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final int getRankIndex() {
        return this.rankIndex;
    }

    public final String getRankScore() {
        return this.rankScore;
    }

    public PoiThemeRankItemStruct() {
        this(null, 0, null);
    }

    public PoiThemeRankItemStruct(SimplePoiInfoStruct simplePoiInfoStruct, int i, String str) {
        this.poiInfo = simplePoiInfoStruct;
        this.rankIndex = i;
        this.rankScore = str;
    }
}
