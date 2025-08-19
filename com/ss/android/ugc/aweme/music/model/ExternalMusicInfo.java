package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class ExternalMusicInfo implements Serializable, Parcelable {

    @SerializedName("external_app_link")
    public String externalAppLink;

    @SerializedName("external_deep_link")
    public String externalDeepLink;

    @SerializedName("external_song_key")
    public String externalSongKey;

    @SerializedName("h5_url")
    public String jumpUrl;

    @SerializedName("partner_name")
    public String partnerName;

    @SerializedName("partner_song_id")
    public String partnerSongId;
    public static final Parcelable.Creator<ExternalMusicInfo> CREATOR = new C445510HSg(ExternalMusicInfo.class);
    public static final ProtoAdapter<ExternalMusicInfo> ADAPTER = new ProtobufExternalSongStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.partnerName);
        parcel.writeString(this.externalSongKey);
        parcel.writeString(this.partnerSongId);
        parcel.writeString(this.jumpUrl);
        parcel.writeString(this.externalAppLink);
        parcel.writeString(this.externalDeepLink);
    }

    public ExternalMusicInfo() {
    }

    public String getExternalAppLink() {
        return this.externalAppLink;
    }

    public String getExternalDeepLink() {
        return this.externalDeepLink;
    }

    public String getExternalSongKey() {
        return this.externalSongKey;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getPartnerName() {
        return this.partnerName;
    }

    public String getPartnerSongId() {
        return this.partnerSongId;
    }

    public void setExternalAppLink(String str) {
        this.externalAppLink = str;
    }

    public void setExternalDeepLink(String str) {
        this.externalDeepLink = str;
    }

    public void setExternalSongKey(String str) {
        this.externalSongKey = str;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setPartnerName(String str) {
        this.partnerName = str;
    }

    public void setPartnerSongId(String str) {
        this.partnerSongId = str;
    }

    public ExternalMusicInfo(Parcel parcel) {
        this.partnerName = parcel.readString();
        this.externalSongKey = parcel.readString();
        this.partnerSongId = parcel.readString();
        this.jumpUrl = parcel.readString();
        this.externalAppLink = parcel.readString();
        this.externalDeepLink = parcel.readString();
    }
}
