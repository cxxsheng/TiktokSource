package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class PromotedMusicTagStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PromotedMusicTagStruct> CREATOR = new C445510HSg(PromotedMusicTagStruct.class);

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("aspect_ratio")
    public final Float aspectRatio;

    @SerializedName("meta_song_id_str")
    public final String metaSongIdStr;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("tag_url_dark")
    public final UrlModel tagUrlDark;

    @SerializedName("tag_url_light")
    public final UrlModel tagUrlLight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.schemaUrl);
        parcel.writeParcelable(this.tagUrlLight, i);
        parcel.writeParcelable(this.tagUrlDark, i);
        if (this.aspectRatio == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.aspectRatio.floatValue());
        }
        parcel.writeString(this.metaSongIdStr);
        parcel.writeString(this.activityId);
    }

    public PromotedMusicTagStruct() {
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final String getMetaSongIdStr() {
        return this.metaSongIdStr;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final UrlModel getTagUrlDark() {
        return this.tagUrlDark;
    }

    public final UrlModel getTagUrlLight() {
        return this.tagUrlLight;
    }

    public PromotedMusicTagStruct(Parcel parcel) {
        Float fValueOf;
        this.schemaUrl = parcel.readString();
        this.tagUrlLight = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.tagUrlDark = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(parcel.readFloat());
        }
        this.aspectRatio = fValueOf;
        this.metaSongIdStr = parcel.readString();
        this.activityId = parcel.readString();
    }
}
