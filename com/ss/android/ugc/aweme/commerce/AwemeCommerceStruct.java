package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.commercialize.model.DouplusToastStructV3;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class AwemeCommerceStruct implements Serializable, Parcelable {

    @SerializedName("ad_auth_target_type")
    public int adAuthTargetType;

    @SerializedName("ad_ban_mask")
    public int adBanMask;

    @SerializedName("ad_style")
    public Integer adStyle;

    @SerializedName("ad_type")
    public int adType;

    @SerializedName("ad_auth_status")
    public int ad_auth_status;

    @SerializedName("ad_source")
    public int ad_source;

    @SerializedName("adv_promotable")
    public boolean adv_promotable;

    @SerializedName("auction_ad_invited")
    public boolean auction_ad_invited;

    @SerializedName("avoid_global_pendant")
    public boolean avoid_global_pendant;

    @SerializedName("douplus_toast")
    public DouplusToastStructV3 douplus_toast;

    @SerializedName("is_ad")
    public boolean isAd;

    @SerializedName("prevent_delete")
    public boolean preventDelete;

    @SerializedName("prevent_friend_see")
    public boolean preventFriendSee;

    @SerializedName("prevent_privacy_reason")
    public String preventPrivacyReason;

    @SerializedName("prevent_self_see")
    public boolean preventSelfSee;

    @SerializedName("prevent_share")
    public Boolean preventShare;

    @SerializedName("show_share_link")
    public boolean show_share_link;

    @SerializedName("with_comment_filter_words")
    public boolean with_comment_filter_words;
    public static final Parcelable.Creator<AwemeCommerceStruct> CREATOR = new C445510HSg(AwemeCommerceStruct.class);
    public static final ProtoAdapter<AwemeCommerceStruct> ADAPTER = new ProtobufAwemeCommerceStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ad_auth_status);
        parcel.writeInt(this.adBanMask);
        parcel.writeInt(this.adType);
        parcel.writeByte(this.isAd ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ad_source);
        parcel.writeByte(this.avoid_global_pendant ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.show_share_link ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.douplus_toast, i);
        parcel.writeByte(this.auction_ad_invited ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.with_comment_filter_words ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.adv_promotable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preventDelete ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preventSelfSee ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preventFriendSee ? (byte) 1 : (byte) 0);
        parcel.writeString(this.preventPrivacyReason);
        parcel.writeInt(this.adAuthTargetType);
        if (this.adStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.adStyle.intValue());
        }
        if (this.preventShare == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.preventShare.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public AwemeCommerceStruct() {
    }

    public int getAdAuthTargetType() {
        return this.adAuthTargetType;
    }

    public int getAdSource() {
        return this.ad_source;
    }

    public int getAdType() {
        return this.adType;
    }

    public int getAuthStatus() {
        return this.ad_auth_status;
    }

    public DouplusToastStructV3 getDouplusToast() {
        return this.douplus_toast;
    }

    public String getPreventPrivacyReason() {
        return this.preventPrivacyReason;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public boolean isAdvPromotable() {
        return this.adv_promotable;
    }

    public boolean isAuctionAdInvited() {
        return this.auction_ad_invited;
    }

    public boolean isAvoidGlobalPendant() {
        return this.avoid_global_pendant;
    }

    public boolean isPreventDelete() {
        return this.preventDelete;
    }

    public boolean isPreventFriendSee() {
        return this.preventFriendSee;
    }

    public boolean isPreventSelfSee() {
        return this.preventSelfSee;
    }

    public boolean isShowShareLink() {
        return this.show_share_link;
    }

    public boolean isWithCommentFilterWords() {
        return this.with_comment_filter_words;
    }

    public int getAdBanMask() {
        int i = this.adBanMask;
        if (i >= 0 && i <= 4) {
            return i;
        }
        return 0;
    }

    public void setAdAuthTargetType(int i) {
        this.adAuthTargetType = i;
    }

    public void setAdvPromotable(boolean z) {
        this.adv_promotable = z;
    }

    public void setAvoid_global_pendant(boolean z) {
        this.avoid_global_pendant = z;
    }

    public void setPreventDelete(boolean z) {
        this.preventDelete = z;
    }

    public void setPreventFriendSee(boolean z) {
        this.preventFriendSee = z;
    }

    public void setPreventPrivacyReason(String str) {
        this.preventPrivacyReason = str;
    }

    public void setPreventSelfSee(boolean z) {
        this.preventSelfSee = z;
    }

    public void setWithCommentFilterWords(boolean z) {
        this.with_comment_filter_words = z;
    }

    public AwemeCommerceStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        this.ad_auth_status = parcel.readInt();
        this.adBanMask = parcel.readInt();
        this.adType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAd = z;
        this.ad_source = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.avoid_global_pendant = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.show_share_link = z3;
        this.douplus_toast = (DouplusToastStructV3) parcel.readParcelable(DouplusToastStructV3.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.auction_ad_invited = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.with_comment_filter_words = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.adv_promotable = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.preventDelete = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.preventSelfSee = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.preventFriendSee = z9;
        this.preventPrivacyReason = parcel.readString();
        this.adAuthTargetType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.adStyle = null;
        } else {
            this.adStyle = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.preventShare = null;
        } else {
            this.preventShare = Boolean.valueOf(parcel.readByte() != 0);
        }
    }
}
