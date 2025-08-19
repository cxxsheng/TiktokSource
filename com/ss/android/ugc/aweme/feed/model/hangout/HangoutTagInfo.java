package com.ss.android.ugc.aweme.feed.model.hangout;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class HangoutTagInfo implements Serializable, Parcelable {

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("dark_bg_color")
    public String darkBgColor;

    @SerializedName("dark_icon_url")
    public String darkIconUrl;

    @SerializedName("dark_text_color")
    public String darkTextColor;

    @SerializedName("id")
    public String id;

    @SerializedName("is_click")
    public long isClick;

    @SerializedName("label_type")
    public String labelType;

    @SerializedName("light_bg_color")
    public String lightBgColor;

    @SerializedName("light_icon_url")
    public String lightIconUrl;

    @SerializedName("light_text_color")
    public String lightTextColor;

    @SerializedName("location")
    public long location;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sub_text")
    public String subText;

    @SerializedName("tag_id")
    public long tagId;

    @SerializedName("text")
    public String text;
    public static final Parcelable.Creator<HangoutTagInfo> CREATOR = new C445510HSg(HangoutTagInfo.class);
    public static final ProtoAdapter<HangoutTagInfo> ADAPTER = new ProtobufWannaTagStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.lightIconUrl);
        parcel.writeString(this.darkIconUrl);
        parcel.writeString(this.text);
        parcel.writeString(this.lightBgColor);
        parcel.writeString(this.darkBgColor);
        parcel.writeString(this.lightTextColor);
        parcel.writeString(this.darkTextColor);
        parcel.writeString(this.schema);
        parcel.writeLong(this.location);
        parcel.writeString(this.labelType);
        parcel.writeString(this.subText);
        parcel.writeLong(this.isClick);
        parcel.writeLong(this.tagId);
        parcel.writeParcelable(this.avatar, i);
        parcel.writeString(this.id);
    }

    public HangoutTagInfo() {
    }

    public HangoutTagInfo(Parcel parcel) {
        this.lightIconUrl = parcel.readString();
        this.darkIconUrl = parcel.readString();
        this.text = parcel.readString();
        this.lightBgColor = parcel.readString();
        this.darkBgColor = parcel.readString();
        this.lightTextColor = parcel.readString();
        this.darkTextColor = parcel.readString();
        this.schema = parcel.readString();
        this.location = parcel.readLong();
        this.labelType = parcel.readString();
        this.subText = parcel.readString();
        this.isClick = parcel.readLong();
        this.tagId = parcel.readLong();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.id = parcel.readString();
    }
}
