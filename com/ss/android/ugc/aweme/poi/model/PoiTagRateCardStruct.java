package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiTagRateCardStruct implements Serializable {

    @SerializedName("coupon_desc")
    public final String couponDesc;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("exp_groups")
    public final List<PoiTagRateCardExpGroupStruct> expGroups;

    @SerializedName("rate_grades")
    public final List<PoiTagRateGradeStruct> rateGrade;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("small_desc")
    public final String smallDesc;

    @SerializedName("small_prompt")
    public final String smallPrompt;

    public final PoiTagRateCardStruct copy(String str, String str2, String str3, List<? extends PoiTagRateGradeStruct> list, String str4, String str5, List<PoiTagRateCardExpGroupStruct> list2) {
        return new PoiTagRateCardStruct(str, str2, str3, list, str4, str5, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateCardStruct)) {
            return false;
        }
        PoiTagRateCardStruct poiTagRateCardStruct = (PoiTagRateCardStruct) obj;
        return Intrinsics.areEqual(this.smallPrompt, poiTagRateCardStruct.smallPrompt) && Intrinsics.areEqual(this.desc, poiTagRateCardStruct.desc) && Intrinsics.areEqual(this.smallDesc, poiTagRateCardStruct.smallDesc) && Intrinsics.areEqual(this.rateGrade, poiTagRateCardStruct.rateGrade) && Intrinsics.areEqual(this.couponDesc, poiTagRateCardStruct.couponDesc) && Intrinsics.areEqual(this.schemaUrl, poiTagRateCardStruct.schemaUrl) && Intrinsics.areEqual(this.expGroups, poiTagRateCardStruct.expGroups);
    }

    public int hashCode() {
        String str = this.smallPrompt;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.smallDesc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<PoiTagRateGradeStruct> list = this.rateGrade;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.couponDesc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.schemaUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<PoiTagRateCardExpGroupStruct> list2 = this.expGroups;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTagRateCardStruct(smallPrompt=");
        sb.append(this.smallPrompt);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", smallDesc=");
        sb.append(this.smallDesc);
        sb.append(", rateGrade=");
        sb.append(this.rateGrade);
        sb.append(", couponDesc=");
        sb.append(this.couponDesc);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", expGroups=");
        sb.append(this.expGroups);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCouponDesc() {
        return this.couponDesc;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<PoiTagRateCardExpGroupStruct> getExpGroups() {
        return this.expGroups;
    }

    public final List<PoiTagRateGradeStruct> getRateGrade() {
        return this.rateGrade;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getSmallDesc() {
        return this.smallDesc;
    }

    public final String getSmallPrompt() {
        return this.smallPrompt;
    }

    public PoiTagRateCardStruct() {
        this(null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiTagRateCardStruct(String str, String str2, String str3, List<? extends PoiTagRateGradeStruct> list, String str4, String str5, List<PoiTagRateCardExpGroupStruct> list2) {
        this.smallPrompt = str;
        this.desc = str2;
        this.smallDesc = str3;
        this.rateGrade = list;
        this.couponDesc = str4;
        this.schemaUrl = str5;
        this.expGroups = list2;
    }
}
