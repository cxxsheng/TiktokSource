package com.ss.android.ugc.aweme.miniluna.viprefactor.db;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CommerceInfoMemberShipEntity {

    @SerializedName("expire_time")
    public final Long expireDate;

    @SerializedName("in_grace_period")
    public final Boolean inGracePeriod;

    @SerializedName("is_about_to_expire")
    public final Boolean isAboutToExpired;

    @SerializedName("is_paying_user")
    public final Boolean isPayingUser;

    @SerializedName("is_membership")
    public final Boolean isVip;

    @SerializedName("last_membership_type")
    public final String lastMemberShipType;

    @SerializedName("modifier_vip_label_suffix")
    public final String modifierVipLabelSuffix;

    @SerializedName("vip_label_suffix")
    public final String vipLabelSuffix;

    @SerializedName("membership_type")
    public final String vipStage;

    public final CommerceInfoMemberShipEntity copy(Long l, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, Boolean bool4, String str4) {
        return new CommerceInfoMemberShipEntity(l, bool, bool2, bool3, str, str2, str3, bool4, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceInfoMemberShipEntity)) {
            return false;
        }
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntity = (CommerceInfoMemberShipEntity) obj;
        return Intrinsics.areEqual(this.expireDate, commerceInfoMemberShipEntity.expireDate) && Intrinsics.areEqual(this.inGracePeriod, commerceInfoMemberShipEntity.inGracePeriod) && Intrinsics.areEqual(this.isPayingUser, commerceInfoMemberShipEntity.isPayingUser) && Intrinsics.areEqual(this.isVip, commerceInfoMemberShipEntity.isVip) && Intrinsics.areEqual(this.vipLabelSuffix, commerceInfoMemberShipEntity.vipLabelSuffix) && Intrinsics.areEqual(this.vipStage, commerceInfoMemberShipEntity.vipStage) && Intrinsics.areEqual(this.lastMemberShipType, commerceInfoMemberShipEntity.lastMemberShipType) && Intrinsics.areEqual(this.isAboutToExpired, commerceInfoMemberShipEntity.isAboutToExpired) && Intrinsics.areEqual(this.modifierVipLabelSuffix, commerceInfoMemberShipEntity.modifierVipLabelSuffix);
    }

    public int hashCode() {
        Long l = this.expireDate;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.inGracePeriod;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPayingUser;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isVip;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.vipLabelSuffix;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vipStage;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastMemberShipType;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool4 = this.isAboutToExpired;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str4 = this.modifierVipLabelSuffix;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceInfoMemberShipEntity(expireDate=");
        sb.append(this.expireDate);
        sb.append(", inGracePeriod=");
        sb.append(this.inGracePeriod);
        sb.append(", isPayingUser=");
        sb.append(this.isPayingUser);
        sb.append(", isVip=");
        sb.append(this.isVip);
        sb.append(", vipLabelSuffix=");
        sb.append(this.vipLabelSuffix);
        sb.append(", vipStage=");
        sb.append(this.vipStage);
        sb.append(", lastMemberShipType=");
        sb.append(this.lastMemberShipType);
        sb.append(", isAboutToExpired=");
        sb.append(this.isAboutToExpired);
        sb.append(", modifierVipLabelSuffix=");
        sb.append(this.modifierVipLabelSuffix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getExpireDate() {
        return this.expireDate;
    }

    public final Boolean getInGracePeriod() {
        return this.inGracePeriod;
    }

    public final String getLastMemberShipType() {
        return this.lastMemberShipType;
    }

    public final String getModifierVipLabelSuffix() {
        return this.modifierVipLabelSuffix;
    }

    public final String getVipLabelSuffix() {
        return this.vipLabelSuffix;
    }

    public final String getVipStage() {
        return this.vipStage;
    }

    public final Boolean isAboutToExpired() {
        return this.isAboutToExpired;
    }

    public final Boolean isPayingUser() {
        return this.isPayingUser;
    }

    public final Boolean isVip() {
        return this.isVip;
    }

    public CommerceInfoMemberShipEntity() {
        this(0L, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, "", "", null, Boolean.FALSE, null);
    }

    public CommerceInfoMemberShipEntity(Long l, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, Boolean bool4, String str4) {
        this.expireDate = l;
        this.inGracePeriod = bool;
        this.isPayingUser = bool2;
        this.isVip = bool3;
        this.vipLabelSuffix = str;
        this.vipStage = str2;
        this.lastMemberShipType = str3;
        this.isAboutToExpired = bool4;
        this.modifierVipLabelSuffix = str4;
    }
}
