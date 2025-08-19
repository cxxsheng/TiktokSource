package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.LunaColorKV;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDiversion implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicDiversion> CREATOR = new C445510HSg(MusicDiversion.class);

    @SerializedName("append_playlist_info")
    public MusicAppendPlaylistStruct appendPlaylistInfo;

    @SerializedName("author")
    public String author;

    @SerializedName("collect_status")
    public int collectToLUnaStatus;

    @SerializedName("cover_medium")
    public UrlModel coverMedium;

    @SerializedName("show_head")
    public boolean diversionDataShowInHead;

    @SerializedName("hit_strategy")
    public Integer hitStrategy;

    @SerializedName("hit_strategy_v2")
    public Long hitStrategyV2;

    @SerializedName("is_same")
    public boolean isSameMusic;

    @SerializedName("luna_author_info")
    public LunaAuthorStruct lunaAuthorInfo;

    @SerializedName("middle_page_color")
    public List<LunaColorKV> lunaColorKV;

    @SerializedName("luna_song_id")
    public String lunaSongId;

    @SerializedName("media_type")
    public String mediaType;

    @SerializedName("mv_meta_song_id")
    public String mvMetaSongId;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.lunaSongId);
        parcel.writeParcelable(this.coverMedium, i);
        if (this.hitStrategy == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.hitStrategy.intValue());
        }
        if (this.hitStrategyV2 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.hitStrategyV2.longValue());
        }
        parcel.writeString(this.author);
        parcel.writeString(this.title);
        parcel.writeByte(this.isSameMusic ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.diversionDataShowInHead ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.scene);
        parcel.writeInt(this.collectToLUnaStatus);
        parcel.writeParcelable(this.lunaAuthorInfo, i);
        parcel.writeTypedList(this.lunaColorKV);
        parcel.writeString(this.mediaType);
        parcel.writeString(this.mvMetaSongId);
        parcel.writeParcelable(this.appendPlaylistInfo, i);
    }

    public final MusicAppendPlaylistStruct getAppendPlaylistInfo() {
        return this.appendPlaylistInfo;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final int getCollectToLUnaStatus() {
        return this.collectToLUnaStatus;
    }

    public final UrlModel getCoverMedium() {
        return this.coverMedium;
    }

    public final boolean getDiversionDataShowInHead() {
        return this.diversionDataShowInHead;
    }

    public final Integer getHitStrategy() {
        return this.hitStrategy;
    }

    public final Long getHitStrategyV2() {
        return this.hitStrategyV2;
    }

    public final LunaAuthorStruct getLunaAuthorInfo() {
        return this.lunaAuthorInfo;
    }

    public final List<LunaColorKV> getLunaColorKV() {
        return this.lunaColorKV;
    }

    public final String getLunaSongId() {
        return this.lunaSongId;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getMvMetaSongId() {
        return this.mvMetaSongId;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSameMusic() {
        return this.isSameMusic;
    }

    public MusicDiversion() {
        this.scene = 1;
    }

    public final String getLogMetaSongId() {
        if (Intrinsics.areEqual(this.mediaType, "mv")) {
            return this.mvMetaSongId;
        }
        return this.lunaSongId;
    }

    public final String getMVId() {
        if (Intrinsics.areEqual(this.mediaType, "mv")) {
            return this.lunaSongId;
        }
        return "";
    }

    public final void setAppendPlaylistInfo(MusicAppendPlaylistStruct musicAppendPlaylistStruct) {
        this.appendPlaylistInfo = musicAppendPlaylistStruct;
    }

    public final void setAuthor(String str) {
        this.author = str;
    }

    public final void setCollectToLUnaStatus(int i) {
        this.collectToLUnaStatus = i;
    }

    public final void setCoverMedium(UrlModel urlModel) {
        this.coverMedium = urlModel;
    }

    public final void setDiversionDataShowInHead(boolean z) {
        this.diversionDataShowInHead = z;
    }

    public final void setHitStrategy(Integer num) {
        this.hitStrategy = num;
    }

    public final void setHitStrategyV2(Long l) {
        this.hitStrategyV2 = l;
    }

    public final void setLunaAuthorInfo(LunaAuthorStruct lunaAuthorStruct) {
        this.lunaAuthorInfo = lunaAuthorStruct;
    }

    public final void setLunaColorKV(List<LunaColorKV> list) {
        this.lunaColorKV = list;
    }

    public final void setLunaSongId(String str) {
        this.lunaSongId = str;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setMvMetaSongId(String str) {
        this.mvMetaSongId = str;
    }

    public final void setSameMusic(boolean z) {
        this.isSameMusic = z;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public MusicDiversion(Parcel parcel) {
        boolean z;
        this.scene = 1;
        this.lunaSongId = parcel.readString();
        this.coverMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.hitStrategy = null;
        } else {
            this.hitStrategy = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.hitStrategyV2 = null;
        } else {
            this.hitStrategyV2 = Long.valueOf(parcel.readLong());
        }
        this.author = parcel.readString();
        this.title = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isSameMusic = z;
        this.diversionDataShowInHead = parcel.readByte() != 0;
        this.scene = parcel.readInt();
        this.collectToLUnaStatus = parcel.readInt();
        this.lunaAuthorInfo = (LunaAuthorStruct) parcel.readParcelable(LunaAuthorStruct.class.getClassLoader());
        this.lunaColorKV = parcel.createTypedArrayList(LunaColorKV.CREATOR);
        this.mediaType = parcel.readString();
        this.mvMetaSongId = parcel.readString();
        this.appendPlaylistInfo = (MusicAppendPlaylistStruct) parcel.readParcelable(MusicAppendPlaylistStruct.class.getClassLoader());
    }
}
