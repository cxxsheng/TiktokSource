package com.ss.android.ugc.aweme.services.composer.feature.camera.basic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class BasicCameraMediaType implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicCameraMediaType> CREATOR = new Creator();

    @SerializedName("album")
    public Boolean album;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public Boolean photo;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Boolean video;

    public static final class Creator implements Parcelable.Creator<BasicCameraMediaType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicCameraMediaType createFromParcel(Parcel parcel) {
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
            return new BasicCameraMediaType(boolValueOf, boolValueOf2, boolValueOf3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicCameraMediaType[] newArray(int i) {
            return new BasicCameraMediaType[i];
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
        Boolean bool3 = this.album;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAlbum() {
        return this.album;
    }

    public final Boolean getPhoto() {
        return this.photo;
    }

    public final Boolean getVideo() {
        return this.video;
    }

    public BasicCameraMediaType() {
        this(null, null, null);
    }

    public final void setAlbum(Boolean bool) {
        this.album = bool;
    }

    public final void setPhoto(Boolean bool) {
        this.photo = bool;
    }

    public final void setVideo(Boolean bool) {
        this.video = bool;
    }

    public BasicCameraMediaType(Boolean bool, Boolean bool2, Boolean bool3) {
        this.video = bool;
        this.photo = bool2;
        this.album = bool3;
    }
}
