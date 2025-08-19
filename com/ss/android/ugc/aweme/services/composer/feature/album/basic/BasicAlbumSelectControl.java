package com.ss.android.ugc.aweme.services.composer.feature.album.basic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class BasicAlbumSelectControl implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicAlbumSelectControl> CREATOR = new Creator();

    @SerializedName("max_count")
    public Integer maxCount;

    @SerializedName("max_photo_count")
    public Integer maxPhotoCount;

    @SerializedName("max_video_count")
    public Integer maxVideoCount;

    @SerializedName("max_video_duration")
    public Integer maxVideoDuration;

    @SerializedName("media_source")
    public BasicAlbumSelectControlMediaSource mediaSource;

    @SerializedName("min_count")
    public Integer minCount;

    @SerializedName("min_photo_count")
    public Integer minPhotoCount;

    @SerializedName("min_video_count")
    public Integer minVideoCount;

    @SerializedName("min_video_duration")
    public Integer minVideoDuration;

    public static final class Creator implements Parcelable.Creator<BasicAlbumSelectControl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BasicAlbumSelectControl((BasicAlbumSelectControlMediaSource) parcel.readParcelable(BasicAlbumSelectControl.class.getClassLoader()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControl[] newArray(int i) {
            return new BasicAlbumSelectControl[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.mediaSource, i);
        Integer num = this.minCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.maxCount;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.minVideoCount;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.maxVideoCount;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.minPhotoCount;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        Integer num6 = this.maxPhotoCount;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        Integer num7 = this.minVideoDuration;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        Integer num8 = this.maxVideoDuration;
        if (num8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num8.intValue());
        }
    }

    public final Integer getMaxCount() {
        return this.maxCount;
    }

    public final Integer getMaxPhotoCount() {
        return this.maxPhotoCount;
    }

    public final Integer getMaxVideoCount() {
        return this.maxVideoCount;
    }

    public final Integer getMaxVideoDuration() {
        return this.maxVideoDuration;
    }

    public final BasicAlbumSelectControlMediaSource getMediaSource() {
        return this.mediaSource;
    }

    public final Integer getMinCount() {
        return this.minCount;
    }

    public final Integer getMinPhotoCount() {
        return this.minPhotoCount;
    }

    public final Integer getMinVideoCount() {
        return this.minVideoCount;
    }

    public final Integer getMinVideoDuration() {
        return this.minVideoDuration;
    }

    public BasicAlbumSelectControl() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setMaxCount(Integer num) {
        this.maxCount = num;
    }

    public final void setMaxPhotoCount(Integer num) {
        this.maxPhotoCount = num;
    }

    public final void setMaxVideoCount(Integer num) {
        this.maxVideoCount = num;
    }

    public final void setMaxVideoDuration(Integer num) {
        this.maxVideoDuration = num;
    }

    public final void setMediaSource(BasicAlbumSelectControlMediaSource basicAlbumSelectControlMediaSource) {
        this.mediaSource = basicAlbumSelectControlMediaSource;
    }

    public final void setMinCount(Integer num) {
        this.minCount = num;
    }

    public final void setMinPhotoCount(Integer num) {
        this.minPhotoCount = num;
    }

    public final void setMinVideoCount(Integer num) {
        this.minVideoCount = num;
    }

    public final void setMinVideoDuration(Integer num) {
        this.minVideoDuration = num;
    }

    public BasicAlbumSelectControl(BasicAlbumSelectControlMediaSource basicAlbumSelectControlMediaSource, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8) {
        this.mediaSource = basicAlbumSelectControlMediaSource;
        this.minCount = num;
        this.maxCount = num2;
        this.minVideoCount = num3;
        this.maxVideoCount = num4;
        this.minPhotoCount = num5;
        this.maxPhotoCount = num6;
        this.minVideoDuration = num7;
        this.maxVideoDuration = num8;
    }
}
