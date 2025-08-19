package com.ss.android.ugc.aweme.music;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.LunaDiversionStruct;
import com.ss.android.ugc.aweme.music.model.MusicCardData;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class OriginalMusician implements Serializable, Parcelable {

    @SerializedName("digg_count")
    public int diggCount;

    @SerializedName("force_music_item_count")
    public int forceMusicItemCount;

    @SerializedName("full_music_count")
    public int fullMusicCount;

    @SerializedName("luna_diversion")
    public LunaDiversionStruct lunaDiversion;

    @SerializedName("music_card_data")
    public MusicCardData musicCardData;

    @SerializedName("music_count")
    public int musicCount;

    @SerializedName("music_cover_url")
    public UrlModel musicCoverUrl;

    @SerializedName("music_qrcode_url")
    public UrlModel musicQrcodeUrl;

    @SerializedName("music_used_count")
    public int musicUseCount;
    public static final Parcelable.Creator<OriginalMusician> CREATOR = new C445510HSg(OriginalMusician.class);
    public static final ProtoAdapter<OriginalMusician> ADAPTER = new ProtobufOriginalMusicianStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.musicCount);
        parcel.writeInt(this.musicUseCount);
        parcel.writeParcelable(this.musicQrcodeUrl, i);
        parcel.writeParcelable(this.musicCoverUrl, i);
        parcel.writeInt(this.diggCount);
        parcel.writeInt(this.fullMusicCount);
        parcel.writeInt(this.forceMusicItemCount);
        parcel.writeParcelable(this.lunaDiversion, i);
        parcel.writeParcelable(this.musicCardData, i);
    }

    public OriginalMusician() {
    }

    public int getDiggCount() {
        return this.diggCount;
    }

    public int getForceMusicItemCount() {
        return this.forceMusicItemCount;
    }

    public int getFullMusicCount() {
        return this.fullMusicCount;
    }

    public LunaDiversionStruct getLunaDiversion() {
        return this.lunaDiversion;
    }

    public MusicCardData getMusicCardData() {
        return this.musicCardData;
    }

    public int getMusicCount() {
        return this.musicCount;
    }

    public UrlModel getMusicCoverUrl() {
        return this.musicCoverUrl;
    }

    public UrlModel getMusicQrcodeUrl() {
        return this.musicQrcodeUrl;
    }

    public int getMusicUseCount() {
        return this.musicUseCount;
    }

    public void setDiggCount(int i) {
        this.diggCount = i;
    }

    public void setForceMusicItemCount(int i) {
        this.forceMusicItemCount = i;
    }

    public void setFullMusicCount(int i) {
        this.fullMusicCount = i;
    }

    public void setLunaDiversion(LunaDiversionStruct lunaDiversionStruct) {
        this.lunaDiversion = lunaDiversionStruct;
    }

    public void setMusicCardData(MusicCardData musicCardData) {
        this.musicCardData = musicCardData;
    }

    public void setMusicCount(int i) {
        this.musicCount = i;
    }

    public void setMusicCoverUrl(UrlModel urlModel) {
        this.musicCoverUrl = urlModel;
    }

    public void setMusicQrcodeUrl(UrlModel urlModel) {
        this.musicQrcodeUrl = urlModel;
    }

    public void setMusicUseCount(int i) {
        this.musicUseCount = i;
    }

    public OriginalMusician(Parcel parcel) {
        this.musicCount = parcel.readInt();
        this.musicUseCount = parcel.readInt();
        this.musicQrcodeUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.musicCoverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.diggCount = parcel.readInt();
        this.fullMusicCount = parcel.readInt();
        this.forceMusicItemCount = parcel.readInt();
        this.lunaDiversion = (LunaDiversionStruct) parcel.readParcelable(LunaDiversionStruct.class.getClassLoader());
        this.musicCardData = (MusicCardData) parcel.readParcelable(MusicCardData.class.getClassLoader());
    }
}
