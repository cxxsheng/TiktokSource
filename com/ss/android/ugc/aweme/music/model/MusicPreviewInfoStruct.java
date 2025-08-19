package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class MusicPreviewInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicPreviewInfoStruct> CREATOR = new C445510HSg(MusicPreviewInfoStruct.class);

    @SerializedName("duration_ms")
    public Long durationMs;

    @SerializedName("full_play_url")
    public UrlModel fullPlayUrl;

    @SerializedName("start_ms")
    public Long startMs;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.startMs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startMs.longValue());
        }
        if (this.durationMs == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.durationMs.longValue());
        }
        parcel.writeParcelable(this.fullPlayUrl, i);
    }

    public MusicPreviewInfoStruct() {
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    public UrlModel getFullPlayUrl() {
        return this.fullPlayUrl;
    }

    public Long getStartMs() {
        return this.startMs;
    }

    public void setDurationMs(Long l) {
        this.durationMs = l;
    }

    public void setFullPlayUrl(UrlModel urlModel) {
        this.fullPlayUrl = urlModel;
    }

    public void setStartMs(Long l) {
        this.startMs = l;
    }

    public MusicPreviewInfoStruct(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.startMs = null;
        } else {
            this.startMs = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.durationMs = null;
        } else {
            this.durationMs = Long.valueOf(parcel.readLong());
        }
        this.fullPlayUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
