package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class AvatarDecoration implements Serializable, Cloneable, Parcelable {

    @SerializedName("atmosphere")
    public String atmosphere;

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName("btn_type")
    public Integer btnType;

    @SerializedName("config_id")
    public String configId;

    @SerializedName("dynamic_source_url")
    public String dynamicSourceUrl;

    @SerializedName("dynamic_source_url_feed")
    public String dynamicSourceUrlFeed;

    @SerializedName("dynamic_source_url_profile")
    public String dynamicSourceUrlProfile;

    @SerializedName("id")
    public long id;

    @SerializedName("is_first_post")
    public boolean isFirstPost;

    @SerializedName("name")
    public String name;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("position_type")
    public int positionType;

    @SerializedName("prepage_url")
    public String prepageUrl;

    @SerializedName("source_url")
    public UrlModel sourceUrl;

    @SerializedName("web_url")
    public String webUrl;
    public static final Parcelable.Creator<AvatarDecoration> CREATOR = new C445510HSg(AvatarDecoration.class);
    public static final ProtoAdapter<AvatarDecoration> ADAPTER = new ProtobufAvatarDecorationStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.sourceUrl, i);
        parcel.writeInt(this.positionType);
        parcel.writeString(this.dynamicSourceUrl);
        parcel.writeString(this.dynamicSourceUrlProfile);
        parcel.writeString(this.webUrl);
        parcel.writeByte(this.isFirstPost ? (byte) 1 : (byte) 0);
        parcel.writeString(this.configId);
        parcel.writeString(this.dynamicSourceUrlFeed);
        if (this.btnType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.btnType.intValue());
        }
        parcel.writeString(this.btnText);
        parcel.writeString(this.atmosphere);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.prepageUrl);
    }

    public AvatarDecoration() {
    }

    public String getDynamicSourceUrl() {
        return this.dynamicSourceUrl;
    }

    public String getDynamicSourceUrlProfile() {
        return this.dynamicSourceUrlProfile;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getPositionType() {
        return this.positionType;
    }

    public UrlModel getSourceUrl() {
        return this.sourceUrl;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public boolean isFirstPost() {
        return this.isFirstPost;
    }

    public AvatarDecoration(Parcel parcel) {
        boolean z;
        Integer numValueOf;
        this.id = parcel.readLong();
        this.name = parcel.readString();
        this.sourceUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.positionType = parcel.readInt();
        this.dynamicSourceUrl = parcel.readString();
        this.dynamicSourceUrlProfile = parcel.readString();
        this.webUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isFirstPost = z;
        this.configId = parcel.readString();
        this.dynamicSourceUrlFeed = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.btnType = numValueOf;
        this.btnText = parcel.readString();
        this.atmosphere = parcel.readString();
        this.openUrl = parcel.readString();
        this.prepageUrl = parcel.readString();
    }
}
