package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class ItemLikeEggData implements Serializable, Parcelable {

    @SerializedName("appear_count_down")
    public long appearCountDown;

    @SerializedName("detail_label_font_url")
    public String detailLabelFontUrl;

    @SerializedName("disappear_count_down")
    public long disappearCountDown;

    @SerializedName("file_type")
    public String fileType;

    @SerializedName("like_button_animation_url")
    public String likeButtonAnimationUrl;

    @SerializedName("like_egg_alpha_video")
    public String likeEggAlphaVideo;

    @SerializedName("like_icon_title")
    public String likeIconTitle;

    @SerializedName("logo_icon_url")
    public String logoIconUrl;

    @SerializedName("material_url")
    public String materialUrl;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName("web_url")
    public String webUrl;
    public static final Parcelable.Creator<ItemLikeEggData> CREATOR = new C445510HSg(ItemLikeEggData.class);
    public static final ProtoAdapter<ItemLikeEggData> ADAPTER = new ProtobufItemLikeEggDataV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.materialUrl);
        parcel.writeString(this.fileType);
        parcel.writeString(this.webUrl);
        parcel.writeInt(this.subType);
        parcel.writeString(this.likeButtonAnimationUrl);
        parcel.writeString(this.likeEggAlphaVideo);
        parcel.writeString(this.logoIconUrl);
        parcel.writeString(this.detailLabelFontUrl);
        parcel.writeLong(this.appearCountDown);
        parcel.writeLong(this.disappearCountDown);
        parcel.writeString(this.likeIconTitle);
    }

    public ItemLikeEggData() {
    }

    public String getFileType() {
        return this.fileType;
    }

    public String getMaterialUrl() {
        return this.materialUrl;
    }

    public void setFileType(String str) {
        this.fileType = str;
    }

    public void setMaterialUrl(String str) {
        this.materialUrl = str;
    }

    public ItemLikeEggData(Parcel parcel) {
        this.materialUrl = parcel.readString();
        this.fileType = parcel.readString();
        this.webUrl = parcel.readString();
        this.subType = parcel.readInt();
        this.likeButtonAnimationUrl = parcel.readString();
        this.likeEggAlphaVideo = parcel.readString();
        this.logoIconUrl = parcel.readString();
        this.detailLabelFontUrl = parcel.readString();
        this.appearCountDown = parcel.readLong();
        this.disappearCountDown = parcel.readLong();
        this.likeIconTitle = parcel.readString();
    }
}
