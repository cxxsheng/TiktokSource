package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.C1878340ys1;
import X.C1878440ysB;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiRank extends C1878440ysB implements Serializable {

    @SerializedName("rank_code")
    public final String rankCode;

    @SerializedName("rank_desc")
    public final String rankDesc;

    @SerializedName("rank_style")
    public final C1878340ys1 rankStyle;

    @SerializedName("rank_type")
    public final Integer rankType;

    @SerializedName("schema_type")
    public final Integer schemaType;

    @SerializedName("schema_url")
    public final String schemaUrl;

    public final PoiRank copy(Integer num, C1878340ys1 c1878340ys1, String str, String str2, Integer num2, String str3) {
        return new PoiRank(num, c1878340ys1, str, str2, num2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRank)) {
            return false;
        }
        PoiRank poiRank = (PoiRank) obj;
        return Intrinsics.areEqual(this.rankType, poiRank.rankType) && Intrinsics.areEqual(this.rankStyle, poiRank.rankStyle) && Intrinsics.areEqual(this.rankCode, poiRank.rankCode) && Intrinsics.areEqual(this.rankDesc, poiRank.rankDesc) && Intrinsics.areEqual(this.schemaType, poiRank.schemaType) && Intrinsics.areEqual(this.schemaUrl, poiRank.schemaUrl);
    }

    public int hashCode() {
        Integer num = this.rankType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C1878340ys1 c1878340ys1 = this.rankStyle;
        int iHashCode2 = (iHashCode + (c1878340ys1 == null ? 0 : c1878340ys1.hashCode())) * 31;
        String str = this.rankCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rankDesc;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.schemaType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.schemaUrl;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRank(rankType=");
        sb.append(this.rankType);
        sb.append(", rankStyle=");
        sb.append(this.rankStyle);
        sb.append(", rankCode=");
        sb.append(this.rankCode);
        sb.append(", rankDesc=");
        sb.append(this.rankDesc);
        sb.append(", schemaType=");
        sb.append(this.schemaType);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRankCode() {
        return this.rankCode;
    }

    public final String getRankDesc() {
        return this.rankDesc;
    }

    public final C1878340ys1 getRankStyle() {
        return this.rankStyle;
    }

    public final Integer getRankType() {
        return this.rankType;
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public PoiRank(Integer num, C1878340ys1 c1878340ys1, String str, String str2, Integer num2, String str3) {
        super(0, -1);
        this.rankType = num;
        this.rankStyle = c1878340ys1;
        this.rankCode = str;
        this.rankDesc = str2;
        this.schemaType = num2;
        this.schemaUrl = str3;
    }
}
