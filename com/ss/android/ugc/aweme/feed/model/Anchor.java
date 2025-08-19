package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class Anchor implements Serializable, Parcelable {

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("anchor_info")
    public AnchorCommonStruct anchorInfo;

    @SerializedName("business_type")
    public Integer businessType;

    @SerializedName("shop_link")
    public AnchorShopLinkStruct shopLinkStruct;

    @SerializedName("show_type")
    public Integer showType;

    @SerializedName("wikipedia_info")
    public WikipediaInfo wikipediaInfo;
    public static final Parcelable.Creator<Anchor> CREATOR = new C445510HSg(Anchor.class);
    public static final ProtoAdapter<Anchor> ADAPTER = new ProtobufAnchorStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.showType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showType.intValue());
        }
        if (this.businessType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.businessType.intValue());
        }
        parcel.writeParcelable(this.wikipediaInfo, i);
        parcel.writeParcelable(this.shopLinkStruct, i);
        parcel.writeParcelable(this.anchorInfo, i);
        parcel.writeString(this.anchorId);
    }

    public String getAnchorId() {
        return this.anchorId;
    }

    public AnchorCommonStruct getAnchorInfo() {
        return this.anchorInfo;
    }

    public Integer getBusinessType() {
        return this.businessType;
    }

    public AnchorShopLinkStruct getShopLinkStruct() {
        return this.shopLinkStruct;
    }

    public Integer getShowType() {
        return this.showType;
    }

    public WikipediaInfo getWikipediaInfo() {
        return this.wikipediaInfo;
    }

    public Anchor() {
        this.showType = 0;
        this.businessType = 0;
    }

    public void setAnchorId(String str) {
        this.anchorId = str;
    }

    public void setAnchorInfo(AnchorCommonStruct anchorCommonStruct) {
        this.anchorInfo = anchorCommonStruct;
    }

    public void setBusinessType(Integer num) {
        this.businessType = num;
    }

    public void setShopLinkStruct(AnchorShopLinkStruct anchorShopLinkStruct) {
        this.shopLinkStruct = anchorShopLinkStruct;
    }

    public void setShowType(Integer num) {
        this.showType = num;
    }

    public void setWikipediaInfo(WikipediaInfo wikipediaInfo) {
        this.wikipediaInfo = wikipediaInfo;
    }

    public Anchor(Parcel parcel) {
        this.showType = 0;
        this.businessType = 0;
        if (parcel.readByte() == 0) {
            this.showType = null;
        } else {
            this.showType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.businessType = null;
        } else {
            this.businessType = Integer.valueOf(parcel.readInt());
        }
        this.wikipediaInfo = (WikipediaInfo) parcel.readParcelable(WikipediaInfo.class.getClassLoader());
        this.shopLinkStruct = (AnchorShopLinkStruct) parcel.readParcelable(AnchorShopLinkStruct.class.getClassLoader());
        this.anchorInfo = (AnchorCommonStruct) parcel.readParcelable(AnchorCommonStruct.class.getClassLoader());
        this.anchorId = parcel.readString();
    }
}
