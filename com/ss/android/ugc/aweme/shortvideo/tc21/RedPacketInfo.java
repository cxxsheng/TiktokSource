package com.ss.android.ugc.aweme.shortvideo.tc21;

import X.C1385520m39;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RedPacketInfo implements Serializable, Parcelable {

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("business_type")
    public String businessType;

    @SerializedName("video_red_packet_coupon_id")
    public String couponId;

    @SerializedName("first_show_time")
    public String firstTime;

    @SerializedName("has_save_draft")
    public boolean hasSaveDraft;

    @SerializedName("mg_app_id")
    public String mgAppId;

    @SerializedName("video_red_packet_has_paid")
    public boolean redPacketHasPaid;

    @SerializedName("video_red_packet_id")
    public String redPacketId;

    @SerializedName("video_red_packet_num")
    public Integer redPacketNum;

    @SerializedName("video_red_packet_order_id")
    public String redPacketOrderId;

    @SerializedName("video_red_packet_type")
    public Integer rpType;

    @SerializedName("show_red_packet_component_switch")
    public boolean showRedPacketComponentSwitch;

    @SerializedName("video_red_packet_uri")
    public String trackUploadId;
    public static final C1385520m39 Companion = new Object() { // from class: X.0m39
    };
    public static final Parcelable.Creator<RedPacketInfo> CREATOR = new Parcelable.Creator<RedPacketInfo>() { // from class: X.0m33
        @Override // android.os.Parcelable.Creator
        public final RedPacketInfo[] newArray(int i) {
            return new RedPacketInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RedPacketInfo createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new RedPacketInfo(z, string, string2, numValueOf, string3, numValueOf2, string4, string5, string6, z2, string7, z3, parcel.readString());
        }
    };

    public final RedPacketInfo copy(boolean z, String str, String str2, Integer num, String str3, Integer num2, String str4, String str5, String str6, boolean z2, String str7, boolean z3, String str8) {
        return new RedPacketInfo(z, str, str2, num, str3, num2, str4, str5, str6, z2, str7, z3, str8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketInfo)) {
            return false;
        }
        RedPacketInfo redPacketInfo = (RedPacketInfo) obj;
        return this.showRedPacketComponentSwitch == redPacketInfo.showRedPacketComponentSwitch && Intrinsics.areEqual(this.businessType, redPacketInfo.businessType) && Intrinsics.areEqual(this.mgAppId, redPacketInfo.mgAppId) && Intrinsics.areEqual(this.rpType, redPacketInfo.rpType) && Intrinsics.areEqual(this.couponId, redPacketInfo.couponId) && Intrinsics.areEqual(this.redPacketNum, redPacketInfo.redPacketNum) && Intrinsics.areEqual(this.trackUploadId, redPacketInfo.trackUploadId) && Intrinsics.areEqual(this.redPacketId, redPacketInfo.redPacketId) && Intrinsics.areEqual(this.redPacketOrderId, redPacketInfo.redPacketOrderId) && this.redPacketHasPaid == redPacketInfo.redPacketHasPaid && Intrinsics.areEqual(this.firstTime, redPacketInfo.firstTime) && this.hasSaveDraft == redPacketInfo.hasSaveDraft && Intrinsics.areEqual(this.bizExtra, redPacketInfo.bizExtra);
    }

    public int hashCode() {
        int i = (this.showRedPacketComponentSwitch ? 1231 : 1237) * 31;
        String str = this.businessType;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mgAppId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.rpType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.couponId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.redPacketNum;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.trackUploadId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.redPacketId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.redPacketOrderId;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.redPacketHasPaid ? 1231 : 1237)) * 31;
        String str7 = this.firstTime;
        int iHashCode9 = (((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.hasSaveDraft ? 1231 : 1237)) * 31;
        String str8 = this.bizExtra;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "RedPacketInfo(showRedPacketComponentSwitch=" + this.showRedPacketComponentSwitch + ", businessType=" + this.businessType + ", mgAppId=" + this.mgAppId + ", rpType=" + this.rpType + ", couponId=" + this.couponId + ", redPacketNum=" + this.redPacketNum + ", trackUploadId=" + this.trackUploadId + ", redPacketId=" + this.redPacketId + ", redPacketOrderId=" + this.redPacketOrderId + ", redPacketHasPaid=" + this.redPacketHasPaid + ", firstTime=" + this.firstTime + ", hasSaveDraft=" + this.hasSaveDraft + ", bizExtra=" + this.bizExtra + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.showRedPacketComponentSwitch ? 1 : 0);
        dest.writeString(this.businessType);
        dest.writeString(this.mgAppId);
        Integer num = this.rpType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.couponId);
        Integer num2 = this.redPacketNum;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.trackUploadId);
        dest.writeString(this.redPacketId);
        dest.writeString(this.redPacketOrderId);
        dest.writeInt(this.redPacketHasPaid ? 1 : 0);
        dest.writeString(this.firstTime);
        dest.writeInt(this.hasSaveDraft ? 1 : 0);
        dest.writeString(this.bizExtra);
    }

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getFirstTime() {
        return this.firstTime;
    }

    public final boolean getHasSaveDraft() {
        return this.hasSaveDraft;
    }

    public final String getMgAppId() {
        return this.mgAppId;
    }

    public final boolean getRedPacketHasPaid() {
        return this.redPacketHasPaid;
    }

    public final String getRedPacketId() {
        return this.redPacketId;
    }

    public final Integer getRedPacketNum() {
        return this.redPacketNum;
    }

    public final String getRedPacketOrderId() {
        return this.redPacketOrderId;
    }

    public final Integer getRpType() {
        return this.rpType;
    }

    public final boolean getShowRedPacketComponentSwitch() {
        return this.showRedPacketComponentSwitch;
    }

    public final String getTrackUploadId() {
        return this.trackUploadId;
    }

    public final boolean c2cHasPaid() {
        boolean z;
        String str = this.redPacketId;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean isCouponRp() {
        boolean z;
        String str = this.couponId;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean isSimpleRp() {
        Integer num = this.rpType;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isTrackRp() {
        Integer num = this.rpType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public RedPacketInfo() {
        this(false, null, null, null, null, null, null, null, null, false, null, false, null);
    }

    public final boolean hasPaid() {
        if (isCouponRp()) {
            return true;
        }
        String str = this.redPacketId;
        if (str != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    public final boolean isMicroGameSwitchOn() {
        if (this.showRedPacketComponentSwitch && Intrinsics.areEqual(this.businessType, "micro_game")) {
            return true;
        }
        return false;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setBusinessType(String str) {
        this.businessType = str;
    }

    public final void setCouponId(String str) {
        this.couponId = str;
    }

    public final void setFirstTime(String str) {
        this.firstTime = str;
    }

    public final void setHasSaveDraft(boolean z) {
        this.hasSaveDraft = z;
    }

    public final void setMgAppId(String str) {
        this.mgAppId = str;
    }

    public final void setRedPacketHasPaid(boolean z) {
        this.redPacketHasPaid = z;
    }

    public final void setRedPacketId(String str) {
        this.redPacketId = str;
    }

    public final void setRedPacketNum(Integer num) {
        this.redPacketNum = num;
    }

    public final void setRedPacketOrderId(String str) {
        this.redPacketOrderId = str;
    }

    public final void setRpType(Integer num) {
        this.rpType = num;
    }

    public final void setShowRedPacketComponentSwitch(boolean z) {
        this.showRedPacketComponentSwitch = z;
    }

    public final void setTrackUploadId(String str) {
        this.trackUploadId = str;
    }

    public RedPacketInfo(boolean z, String str, String str2, Integer num, String str3, Integer num2, String str4, String str5, String str6, boolean z2, String str7, boolean z3, String str8) {
        this.showRedPacketComponentSwitch = z;
        this.businessType = str;
        this.mgAppId = str2;
        this.rpType = num;
        this.couponId = str3;
        this.redPacketNum = num2;
        this.trackUploadId = str4;
        this.redPacketId = str5;
        this.redPacketOrderId = str6;
        this.redPacketHasPaid = z2;
        this.firstTime = str7;
        this.hasSaveDraft = z3;
        this.bizExtra = str8;
    }
}
