package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class RawAdDataAdInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<RawAdDataAdInfo> CREATOR = new C445510HSg(RawAdDataAdInfo.class);

    @SerializedName("ad_id")
    public String adId;

    @SerializedName("content_type")
    public Integer contentType;

    @SerializedName("create_channel")
    public Integer createChannel;

    @SerializedName("creative_id")
    public String creativeId;

    @SerializedName("external_action")
    public Integer externalAction;

    @SerializedName("group_type")
    public Integer groupType;

    @SerializedName("landing_type")
    public Integer landingType;

    @SerializedName("system_origin")
    public Integer systemOrigin;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.adId);
        if (this.contentType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.contentType.intValue());
        }
        if (this.createChannel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.createChannel.intValue());
        }
        parcel.writeString(this.creativeId);
        if (this.externalAction == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.externalAction.intValue());
        }
        if (this.groupType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.groupType.intValue());
        }
        if (this.landingType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.landingType.intValue());
        }
        if (this.systemOrigin == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.systemOrigin.intValue());
        }
    }

    public final String getAdId() {
        return this.adId;
    }

    public final Integer getContentType() {
        return this.contentType;
    }

    public final Integer getCreateChannel() {
        return this.createChannel;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final Integer getExternalAction() {
        return this.externalAction;
    }

    public final Integer getGroupType() {
        return this.groupType;
    }

    public final Integer getLandingType() {
        return this.landingType;
    }

    public final Integer getSystemOrigin() {
        return this.systemOrigin;
    }

    public RawAdDataAdInfo() {
        this.adId = "";
        this.contentType = -1;
        this.createChannel = -1;
        this.creativeId = "";
        this.externalAction = -1;
        this.groupType = -1;
        this.landingType = -1;
        this.systemOrigin = -1;
    }

    public final void setAdId(String str) {
        this.adId = str;
    }

    public final void setContentType(Integer num) {
        this.contentType = num;
    }

    public final void setCreateChannel(Integer num) {
        this.createChannel = num;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setExternalAction(Integer num) {
        this.externalAction = num;
    }

    public final void setGroupType(Integer num) {
        this.groupType = num;
    }

    public final void setLandingType(Integer num) {
        this.landingType = num;
    }

    public final void setSystemOrigin(Integer num) {
        this.systemOrigin = num;
    }

    public RawAdDataAdInfo(Parcel parcel) {
        this.adId = "";
        this.contentType = -1;
        this.createChannel = -1;
        this.creativeId = "";
        this.externalAction = -1;
        this.groupType = -1;
        this.landingType = -1;
        this.systemOrigin = -1;
        this.adId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.contentType = null;
        } else {
            this.contentType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.createChannel = null;
        } else {
            this.createChannel = Integer.valueOf(parcel.readInt());
        }
        this.creativeId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.externalAction = null;
        } else {
            this.externalAction = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.groupType = null;
        } else {
            this.groupType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.landingType = null;
        } else {
            this.landingType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.systemOrigin = null;
        } else {
            this.systemOrigin = Integer.valueOf(parcel.readInt());
        }
    }
}
