package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BenefitPoint implements Serializable {

    @SerializedName("contact_id")
    public final String contactId;

    @SerializedName("contact_type")
    public final Integer contactType;

    @SerializedName("crowd_type")
    public final Integer crowdType;

    @SerializedName("des")
    public final String des;

    @SerializedName("index")
    public final Integer index;

    public final BenefitPoint copy(String str, String str2, Integer num, Integer num2, Integer num3) {
        return new BenefitPoint(str, str2, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BenefitPoint)) {
            return false;
        }
        BenefitPoint benefitPoint = (BenefitPoint) obj;
        return Intrinsics.areEqual(this.contactId, benefitPoint.contactId) && Intrinsics.areEqual(this.des, benefitPoint.des) && Intrinsics.areEqual(this.contactType, benefitPoint.contactType) && Intrinsics.areEqual(this.index, benefitPoint.index) && Intrinsics.areEqual(this.crowdType, benefitPoint.crowdType);
    }

    public int hashCode() {
        String str = this.contactId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.des;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.contactType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.index;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.crowdType;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BenefitPoint(contactId=");
        sb.append(this.contactId);
        sb.append(", des=");
        sb.append(this.des);
        sb.append(", contactType=");
        sb.append(this.contactType);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", crowdType=");
        sb.append(this.crowdType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final Integer getContactType() {
        return this.contactType;
    }

    public final Integer getCrowdType() {
        return this.crowdType;
    }

    public final String getDes() {
        return this.des;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public BenefitPoint() {
        this(null, null, null, null, null);
    }

    public BenefitPoint(String str, String str2, Integer num, Integer num2, Integer num3) {
        this.contactId = str;
        this.des = str2;
        this.contactType = num;
        this.index = num2;
        this.crowdType = num3;
    }
}
