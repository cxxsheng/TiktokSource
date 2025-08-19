package com.ss.android.ugc.aweme.feed.model.productcard;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class Extra implements Serializable, Parcelable {
    public static final Parcelable.Creator<Extra> CREATOR = new C445510HSg(Extra.class);

    @SerializedName("background_pic_url")
    public String backgroundPicUrl;

    @SerializedName("bg_video_cover")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public UrlModel bgVideoCover;

    @SerializedName("goods_card_style")
    public String goodsCardStyle;

    @SerializedName("music_url")
    public String music;

    @SerializedName("bg_video_addr")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public VideoUrlModel video;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.video, i);
        parcel.writeParcelable(this.bgVideoCover, i);
        parcel.writeString(this.music);
        parcel.writeString(this.backgroundPicUrl);
        parcel.writeString(this.goodsCardStyle);
    }

    public Extra() {
    }

    public final String getBackgroundPicUrl() {
        return this.backgroundPicUrl;
    }

    public final UrlModel getBgVideoCover() {
        return this.bgVideoCover;
    }

    public final String getGoodsCardStyle() {
        return this.goodsCardStyle;
    }

    public final String getMusic() {
        return this.music;
    }

    public final VideoUrlModel getVideo() {
        return this.video;
    }

    public final void setBackgroundPicUrl(String str) {
        this.backgroundPicUrl = str;
    }

    public final void setBgVideoCover(UrlModel urlModel) {
        this.bgVideoCover = urlModel;
    }

    public final void setGoodsCardStyle(String str) {
        this.goodsCardStyle = str;
    }

    public final void setMusic(String str) {
        this.music = str;
    }

    public final void setVideo(VideoUrlModel videoUrlModel) {
        this.video = videoUrlModel;
    }

    public Extra(Parcel parcel) {
        this.video = (VideoUrlModel) parcel.readParcelable(VideoUrlModel.class.getClassLoader());
        this.bgVideoCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.music = parcel.readString();
        this.backgroundPicUrl = parcel.readString();
        this.goodsCardStyle = parcel.readString();
    }
}
