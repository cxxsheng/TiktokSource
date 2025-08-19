package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class MatchedSongStruct implements Serializable, Parcelable {

    @SerializedName("author")
    public String author;

    @SerializedName("cover_medium")
    public UrlModel coverUrl;

    @SerializedName("dsp_name")
    public String dspName;

    @SerializedName("full_clip_id")
    public String fullClipId;

    @SerializedName("h5_url")
    public String h5Url;

    @SerializedName("id")
    public String songId;

    @SerializedName("source_id")
    public String sourceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<MatchedSongStruct> CREATOR = new C445510HSg(MatchedSongStruct.class);
    public static final ProtoAdapter<MatchedSongStruct> ADAPTER = new ProtobufMatchedSongStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.songId);
        parcel.writeString(this.author);
        parcel.writeString(this.title);
        parcel.writeString(this.h5Url);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeString(this.dspName);
        parcel.writeString(this.sourceId);
        parcel.writeString(this.fullClipId);
    }

    public MatchedSongStruct() {
    }

    public String getAuthor() {
        return this.author;
    }

    public UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public String getDspName() {
        return this.dspName;
    }

    public String getFullClipId() {
        return this.fullClipId;
    }

    public String getH5Url() {
        return this.h5Url;
    }

    public String getSongId() {
        return this.songId;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.songId) && !TextUtils.isEmpty(this.h5Url)) {
            return true;
        }
        return false;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public void setDspName(String str) {
        this.dspName = str;
    }

    public void setFullClipId(String str) {
        this.fullClipId = str;
    }

    public void setH5Url(String str) {
        this.h5Url = str;
    }

    public void setSourceId(String str) {
        this.sourceId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public MatchedSongStruct(Parcel parcel) {
        this.songId = parcel.readString();
        this.author = parcel.readString();
        this.title = parcel.readString();
        this.h5Url = parcel.readString();
        this.coverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dspName = parcel.readString();
        this.sourceId = parcel.readString();
        this.fullClipId = parcel.readString();
    }
}
