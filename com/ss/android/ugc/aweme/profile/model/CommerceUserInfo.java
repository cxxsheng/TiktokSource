package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public class CommerceUserInfo implements Serializable, Parcelable {

    @SerializedName("ad_authorization")
    public boolean adAuthorization;

    @SerializedName("ad_influencer_type")
    public int adInfluencerType;

    @SerializedName("ad_revenue_rits")
    public List<Integer> adRevenueRits;

    @SerializedName("ad_revenue_sharing")
    public boolean adRevenueSharing;

    @SerializedName("has_ads_entry")
    public boolean hasAdEntry;

    @SerializedName("is_ad_partner")
    public boolean isAdPartner;

    @SerializedName("is_auction_ad_influencer")
    public boolean isAuctionAdInfluencer;

    @SerializedName("link_user_info")
    public LinkUserInfoStruct linkUserInfo;

    @SerializedName("show_star_atlas_cooperation")
    public boolean showStarAtlasCooperation;

    @SerializedName("star_atlas")
    public int starAtlas;
    public static final Parcelable.Creator<CommerceUserInfo> CREATOR = new C445510HSg(CommerceUserInfo.class);
    public static final ProtoAdapter<CommerceUserInfo> ADAPTER = new ProtobufCommerceUserStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.starAtlas);
        parcel.writeByte(this.hasAdEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showStarAtlasCooperation ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.linkUserInfo, i);
        parcel.writeInt(this.adInfluencerType);
        parcel.writeByte(this.isAdPartner ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAuctionAdInfluencer ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.adAuthorization ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.adRevenueSharing ? (byte) 1 : (byte) 0);
        parcel.writeList(this.adRevenueRits);
    }

    public CommerceUserInfo() {
    }

    public int getAdInfluencerType() {
        return this.adInfluencerType;
    }

    public List<Integer> getAdRevenueRits() {
        return this.adRevenueRits;
    }

    public LinkUserInfoStruct getLinkUserInfo() {
        return this.linkUserInfo;
    }

    public int getStarAtlas() {
        return this.starAtlas;
    }

    public boolean isAdPartner() {
        return this.isAdPartner;
    }

    public boolean isAdRevenueSharing() {
        return this.adRevenueSharing;
    }

    public boolean isAuctionAdInfluencer() {
        return this.isAuctionAdInfluencer;
    }

    public boolean isShowStarAtlasCooperation() {
        return this.showStarAtlasCooperation;
    }

    public CommerceUserInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        this.starAtlas = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasAdEntry = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.showStarAtlasCooperation = z2;
        this.linkUserInfo = (LinkUserInfoStruct) parcel.readParcelable(LinkUserInfoStruct.class.getClassLoader());
        this.adInfluencerType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isAdPartner = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isAuctionAdInfluencer = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.adAuthorization = z5;
        this.adRevenueSharing = parcel.readByte() != 0;
        this.adRevenueRits = parcel.readArrayList(CommerceUserInfo.class.getClassLoader());
    }
}
