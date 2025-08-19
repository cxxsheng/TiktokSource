package com.ss.android.ugc.aweme.services.composer.feature.album.basic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class BasicAlbumSelectControlMediaSource implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicAlbumSelectControlMediaSource> CREATOR = new Creator();

    @SerializedName("live_photo")
    public Boolean livePhoto;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public Boolean photo;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Boolean video;

    public static final class Creator implements Parcelable.Creator<BasicAlbumSelectControlMediaSource> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControlMediaSource createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new BasicAlbumSelectControlMediaSource(boolValueOf, boolValueOf2, boolValueOf3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicAlbumSelectControlMediaSource[] newArray(int i) {
            return new BasicAlbumSelectControlMediaSource[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.video;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.photo;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.livePhoto;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getLivePhoto() {
        return this.livePhoto;
    }

    public final Boolean getPhoto() {
        return this.photo;
    }

    public final Boolean getVideo() {
        return this.video;
    }

    public BasicAlbumSelectControlMediaSource() {
        this(null, null, null);
    }

    public final void setLivePhoto(Boolean bool) {
        this.livePhoto = bool;
    }

    public final void setPhoto(Boolean bool) {
        this.photo = bool;
    }

    public final void setVideo(Boolean bool) {
        this.video = bool;
    }

    public BasicAlbumSelectControlMediaSource(Boolean bool, Boolean bool2, Boolean bool3) {
        this.video = bool;
        this.photo = bool2;
        this.livePhoto = bool3;
    }
}
