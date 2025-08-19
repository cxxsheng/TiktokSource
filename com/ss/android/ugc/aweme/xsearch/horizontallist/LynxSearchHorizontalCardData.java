package com.ss.android.ugc.aweme.xsearch.horizontallist;

import com.google.gson.annotations.SerializedName;
import com.lynx.react.bridge.JavaOnlyMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LynxSearchHorizontalCardData implements Serializable {

    @SerializedName("aweme_index")
    public Integer awemeIndex;

    @SerializedName("horizontal_card_name")
    public String cardName;

    @SerializedName("diff_key")
    public String diffKey;

    @SerializedName("height")
    public Integer height;

    @SerializedName("card_data")
    public JavaOnlyMap rawData;

    @SerializedName("schema")
    public String schema;

    @SerializedName("width")
    public Integer width;

    public final Integer getAwemeIndex() {
        return this.awemeIndex;
    }

    public final String getCardName() {
        return this.cardName;
    }

    public final String getDiffKey() {
        return this.diffKey;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final JavaOnlyMap getRawData() {
        return this.rawData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        JavaOnlyMap javaOnlyMap = this.rawData;
        int iHashCode7 = 0;
        if (javaOnlyMap != null) {
            iHashCode = javaOnlyMap.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.schema;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Integer num = this.width;
        if (num != null) {
            iHashCode3 = num.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Integer num2 = this.height;
        if (num2 != null) {
            iHashCode4 = num2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str2 = this.cardName;
        if (str2 != null) {
            iHashCode5 = str2.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        Integer num3 = this.awemeIndex;
        if (num3 != null) {
            iHashCode6 = num3.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str3 = this.diffKey;
        if (str3 != null) {
            iHashCode7 = str3.hashCode();
        }
        return i6 + iHashCode7;
    }

    public final void setAwemeIndex(Integer num) {
        this.awemeIndex = num;
    }

    public final void setCardName(String str) {
        this.cardName = str;
    }

    public final void setDiffKey(String str) {
        this.diffKey = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setRawData(JavaOnlyMap javaOnlyMap) {
        this.rawData = javaOnlyMap;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxSearchHorizontalCardData)) {
            return false;
        }
        LynxSearchHorizontalCardData lynxSearchHorizontalCardData = (LynxSearchHorizontalCardData) obj;
        if (Intrinsics.areEqual(this.rawData, lynxSearchHorizontalCardData.rawData) && Intrinsics.areEqual(this.schema, lynxSearchHorizontalCardData.schema) && Intrinsics.areEqual(this.width, lynxSearchHorizontalCardData.width) && Intrinsics.areEqual(this.height, lynxSearchHorizontalCardData.height) && Intrinsics.areEqual(this.cardName, lynxSearchHorizontalCardData.cardName) && Intrinsics.areEqual(this.awemeIndex, lynxSearchHorizontalCardData.awemeIndex) && Intrinsics.areEqual(this.diffKey, lynxSearchHorizontalCardData.diffKey)) {
            return true;
        }
        return false;
    }
}
