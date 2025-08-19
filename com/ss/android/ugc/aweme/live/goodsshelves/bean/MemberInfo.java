package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MemberInfo implements Serializable {

    @SerializedName("has_member_price")
    public final Boolean hasMemberPrice;

    @SerializedName("is_member")
    public final Boolean isMember;

    @SerializedName("is_member_exclusive")
    public final Boolean isMemberExclusive;

    @SerializedName("show_price_type")
    public final String showPriceType;

    public final MemberInfo copy(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        return new MemberInfo(bool, bool2, bool3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberInfo)) {
            return false;
        }
        MemberInfo memberInfo = (MemberInfo) obj;
        return Intrinsics.areEqual(this.isMember, memberInfo.isMember) && Intrinsics.areEqual(this.isMemberExclusive, memberInfo.isMemberExclusive) && Intrinsics.areEqual(this.hasMemberPrice, memberInfo.hasMemberPrice) && Intrinsics.areEqual(this.showPriceType, memberInfo.showPriceType);
    }

    public int hashCode() {
        Boolean bool = this.isMember;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isMemberExclusive;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hasMemberPrice;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.showPriceType;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemberInfo(isMember=");
        sb.append(this.isMember);
        sb.append(", isMemberExclusive=");
        sb.append(this.isMemberExclusive);
        sb.append(", hasMemberPrice=");
        sb.append(this.hasMemberPrice);
        sb.append(", showPriceType=");
        sb.append(this.showPriceType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasMemberPrice() {
        return this.hasMemberPrice;
    }

    public final String getShowPriceType() {
        return this.showPriceType;
    }

    public final Boolean isMember() {
        return this.isMember;
    }

    public final Boolean isMemberExclusive() {
        return this.isMemberExclusive;
    }

    public MemberInfo() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, LiveAudienceAvatarConfig.DEFAULT);
    }

    public MemberInfo(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        this.isMember = bool;
        this.isMemberExclusive = bool2;
        this.hasMemberPrice = bool3;
        this.showPriceType = str;
    }
}
