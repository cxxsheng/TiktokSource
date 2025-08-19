package com.ss.android.ugc.aweme.poi.rate.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiSimpleUserStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiTagRateStruct implements Serializable {

    @SerializedName("aweme_extend")
    public final int awemeExtend;

    @SerializedName("aweme_info")
    public final Aweme awemeInfo;

    @SerializedName("create_ms_time")
    public final long createMsTime;

    @SerializedName("digg_count")
    public int diggCount;

    @SerializedName("order_info")
    public final PoiTagRateOrderStruct order;

    @SerializedName("poi_info")
    public final PoiStruct poiInfo;

    @SerializedName("rate_content")
    public final String rateContent;

    @SerializedName("rate_grade")
    public final PoiTagRateGradeStruct rateGrade;

    @SerializedName("rate_id")
    public final String rateId;

    @SerializedName("source_id")
    public final String sourceId;

    @SerializedName("source_text")
    public final String sourceText;

    @SerializedName("source_type")
    public final int sourceType;

    @SerializedName("user_digged")
    public int userDigged;

    @SerializedName("user_info")
    public final PoiSimpleUserStruct userInfo;

    @SerializedName("user_relation_tag")
    public final String userRelationTag;

    public final PoiTagRateStruct copy(int i, Aweme aweme, long j, int i2, PoiStruct poiStruct, String str, PoiTagRateGradeStruct poiTagRateGradeStruct, String str2, String str3, int i3, int i4, PoiSimpleUserStruct poiSimpleUserStruct, PoiTagRateOrderStruct poiTagRateOrderStruct, String str4, String str5) {
        return new PoiTagRateStruct(i, aweme, j, i2, poiStruct, str, poiTagRateGradeStruct, str2, str3, i3, i4, poiSimpleUserStruct, poiTagRateOrderStruct, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateStruct)) {
            return false;
        }
        PoiTagRateStruct poiTagRateStruct = (PoiTagRateStruct) obj;
        return this.awemeExtend == poiTagRateStruct.awemeExtend && Intrinsics.areEqual(this.awemeInfo, poiTagRateStruct.awemeInfo) && this.createMsTime == poiTagRateStruct.createMsTime && this.diggCount == poiTagRateStruct.diggCount && Intrinsics.areEqual(this.poiInfo, poiTagRateStruct.poiInfo) && Intrinsics.areEqual(this.rateContent, poiTagRateStruct.rateContent) && Intrinsics.areEqual(this.rateGrade, poiTagRateStruct.rateGrade) && Intrinsics.areEqual(this.rateId, poiTagRateStruct.rateId) && Intrinsics.areEqual(this.sourceId, poiTagRateStruct.sourceId) && this.sourceType == poiTagRateStruct.sourceType && this.userDigged == poiTagRateStruct.userDigged && Intrinsics.areEqual(this.userInfo, poiTagRateStruct.userInfo) && Intrinsics.areEqual(this.order, poiTagRateStruct.order) && Intrinsics.areEqual(this.userRelationTag, poiTagRateStruct.userRelationTag) && Intrinsics.areEqual(this.sourceText, poiTagRateStruct.sourceText);
    }

    public int hashCode() {
        int i = this.awemeExtend * 31;
        Aweme aweme = this.awemeInfo;
        int iHashCode = aweme == null ? 0 : aweme.hashCode();
        long j = this.createMsTime;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.diggCount) * 31;
        PoiStruct poiStruct = this.poiInfo;
        int iHashCode2 = (i2 + (poiStruct == null ? 0 : poiStruct.hashCode())) * 31;
        String str = this.rateContent;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        PoiTagRateGradeStruct poiTagRateGradeStruct = this.rateGrade;
        int iHashCode4 = (iHashCode3 + (poiTagRateGradeStruct == null ? 0 : poiTagRateGradeStruct.hashCode())) * 31;
        String str2 = this.rateId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sourceId;
        int iHashCode6 = (((((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.sourceType) * 31) + this.userDigged) * 31;
        PoiSimpleUserStruct poiSimpleUserStruct = this.userInfo;
        int iHashCode7 = (iHashCode6 + (poiSimpleUserStruct == null ? 0 : poiSimpleUserStruct.hashCode())) * 31;
        PoiTagRateOrderStruct poiTagRateOrderStruct = this.order;
        int iHashCode8 = (iHashCode7 + (poiTagRateOrderStruct == null ? 0 : poiTagRateOrderStruct.hashCode())) * 31;
        String str4 = this.userRelationTag;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourceText;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PoiTagRateStruct(awemeExtend=" + this.awemeExtend + ", awemeInfo=" + this.awemeInfo + ", createMsTime=" + this.createMsTime + ", diggCount=" + this.diggCount + ", poiInfo=" + this.poiInfo + ", rateContent=" + this.rateContent + ", rateGrade=" + this.rateGrade + ", rateId=" + this.rateId + ", sourceId=" + this.sourceId + ", sourceType=" + this.sourceType + ", userDigged=" + this.userDigged + ", userInfo=" + this.userInfo + ", order=" + this.order + ", userRelationTag=" + this.userRelationTag + ", sourceText=" + this.sourceText + ')';
    }

    public final int getAwemeExtend() {
        return this.awemeExtend;
    }

    public final Aweme getAwemeInfo() {
        return this.awemeInfo;
    }

    public final long getCreateMsTime() {
        return this.createMsTime;
    }

    public final int getDiggCount() {
        return this.diggCount;
    }

    public final PoiTagRateOrderStruct getOrder() {
        return this.order;
    }

    public final PoiStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final String getRateContent() {
        return this.rateContent;
    }

    public final PoiTagRateGradeStruct getRateGrade() {
        return this.rateGrade;
    }

    public final String getRateId() {
        return this.rateId;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final String getSourceText() {
        return this.sourceText;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final int getUserDigged() {
        return this.userDigged;
    }

    public final PoiSimpleUserStruct getUserInfo() {
        return this.userInfo;
    }

    public final String getUserRelationTag() {
        return this.userRelationTag;
    }

    public PoiTagRateStruct() {
        this(0, null, 0L, 0, null, null, null, null, null, 0, 0, null, null, null, null);
    }

    public final void setDiggCount(int i) {
        this.diggCount = i;
    }

    public final void setUserDigged(int i) {
        this.userDigged = i;
    }

    public PoiTagRateStruct(int i, Aweme aweme, long j, int i2, PoiStruct poiStruct, String str, PoiTagRateGradeStruct poiTagRateGradeStruct, String str2, String str3, int i3, int i4, PoiSimpleUserStruct poiSimpleUserStruct, PoiTagRateOrderStruct poiTagRateOrderStruct, String str4, String str5) {
        this.awemeExtend = i;
        this.awemeInfo = aweme;
        this.createMsTime = j;
        this.diggCount = i2;
        this.poiInfo = poiStruct;
        this.rateContent = str;
        this.rateGrade = poiTagRateGradeStruct;
        this.rateId = str2;
        this.sourceId = str3;
        this.sourceType = i3;
        this.userDigged = i4;
        this.userInfo = poiSimpleUserStruct;
        this.order = poiTagRateOrderStruct;
        this.userRelationTag = str4;
        this.sourceText = str5;
    }
}
