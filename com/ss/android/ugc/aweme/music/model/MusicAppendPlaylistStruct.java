package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.constant.MusicDetailAppendPlaylistStyle;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class MusicAppendPlaylistStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicAppendPlaylistStruct> CREATOR = new C445510HSg(MusicAppendPlaylistStruct.class);

    @SerializedName("append_after_btn_text")
    public final String appendAfterBtnText;

    @SerializedName("append_before_btn_text")
    public final String appendBeforeBtnText;

    @SerializedName("collect_status")
    public final Integer collectStatus;

    @SerializedName("middle_page_style")
    public final Integer middlePageStyle;

    @SerializedName("playlist_fallback_title_after")
    public final String playlistDefaultTitleAfter;

    @SerializedName("playlist_fallback_title_before")
    public final String playlistDefaultTitleBefore;

    @SerializedName("playlist_id")
    public final String playlistId;

    @SerializedName("playlist_sub_title")
    public final String playlistSubTitle;

    @SerializedName("playlist_title_after")
    public final String playlistTitleAfter;

    @SerializedName("playlist_title_before")
    public final String playlistTitleBefore;

    @SerializedName("playlist_track_count")
    public final Long playlistTrackCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appendBeforeBtnText);
        parcel.writeString(this.appendAfterBtnText);
        if (this.playlistTrackCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.playlistTrackCount.longValue());
        }
        parcel.writeString(this.playlistTitleBefore);
        parcel.writeString(this.playlistTitleAfter);
        parcel.writeString(this.playlistSubTitle);
        if (this.collectStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.collectStatus.intValue());
        }
        parcel.writeString(this.playlistId);
        if (this.middlePageStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.middlePageStyle.intValue());
        }
        parcel.writeString(this.playlistDefaultTitleBefore);
        parcel.writeString(this.playlistDefaultTitleAfter);
    }

    public MusicAppendPlaylistStruct() {
    }

    public final String getAppendAfterBtnText() {
        return this.appendAfterBtnText;
    }

    public final String getAppendBeforeBtnText() {
        return this.appendBeforeBtnText;
    }

    public final Integer getCollectStatus() {
        return this.collectStatus;
    }

    public final Integer getMiddlePageStyle() {
        return this.middlePageStyle;
    }

    public final String getPlaylistDefaultTitleAfter() {
        return this.playlistDefaultTitleAfter;
    }

    public final String getPlaylistDefaultTitleBefore() {
        return this.playlistDefaultTitleBefore;
    }

    public final String getPlaylistId() {
        return this.playlistId;
    }

    public final String getPlaylistSubTitle() {
        return this.playlistSubTitle;
    }

    public final String getPlaylistTitleAfter() {
        return this.playlistTitleAfter;
    }

    public final String getPlaylistTitleBefore() {
        return this.playlistTitleBefore;
    }

    public final Long getPlaylistTrackCount() {
        return this.playlistTrackCount;
    }

    public final MusicDetailAppendPlaylistStyle getDialogStyle(boolean z) {
        Long l;
        Integer num = this.middlePageStyle;
        if (num != null && num.intValue() == 1) {
            if (z || ((l = this.playlistTrackCount) != null && l.longValue() >= 3)) {
                return MusicDetailAppendPlaylistStyle.PLAYLIST;
            }
            return MusicDetailAppendPlaylistStyle.SINGLE_SONG;
        }
        return MusicDetailAppendPlaylistStyle.SINGLE_SONG;
    }

    public MusicAppendPlaylistStruct(Parcel parcel) {
        this.appendBeforeBtnText = parcel.readString();
        this.appendAfterBtnText = parcel.readString();
        if (parcel.readByte() == 0) {
            this.playlistTrackCount = null;
        } else {
            this.playlistTrackCount = Long.valueOf(parcel.readLong());
        }
        this.playlistTitleBefore = parcel.readString();
        this.playlistTitleAfter = parcel.readString();
        this.playlistSubTitle = parcel.readString();
        if (parcel.readByte() == 0) {
            this.collectStatus = null;
        } else {
            this.collectStatus = Integer.valueOf(parcel.readInt());
        }
        this.playlistId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.middlePageStyle = null;
        } else {
            this.middlePageStyle = Integer.valueOf(parcel.readInt());
        }
        this.playlistDefaultTitleBefore = parcel.readString();
        this.playlistDefaultTitleAfter = parcel.readString();
    }
}
