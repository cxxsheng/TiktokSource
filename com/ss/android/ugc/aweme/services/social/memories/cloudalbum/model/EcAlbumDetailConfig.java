package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcAlbumDetailConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<EcAlbumDetailConfig> CREATOR = new Creator();
    public final long albumId;
    public final String albumName;
    public final int enterFrom;
    public final boolean mobileNetUploadAllowed;

    public static final class Creator implements Parcelable.Creator<EcAlbumDetailConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EcAlbumDetailConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EcAlbumDetailConfig(parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EcAlbumDetailConfig[] newArray(int i) {
            return new EcAlbumDetailConfig[i];
        }
    }

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.enterFrom), Long.valueOf(this.albumId), this.albumName, Boolean.valueOf(this.mobileNetUploadAllowed)};
    }

    public final EcAlbumDetailConfig copy(int i, long j, String albumName, boolean z) {
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        return new EcAlbumDetailConfig(i, j, albumName, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcAlbumDetailConfig) {
            return CheckNpe.checkEqual(((EcAlbumDetailConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcAlbumDetailConfig:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enterFrom);
        dest.writeLong(this.albumId);
        dest.writeString(this.albumName);
        dest.writeInt(this.mobileNetUploadAllowed ? 1 : 0);
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumName() {
        return this.albumName;
    }

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getMobileNetUploadAllowed() {
        return this.mobileNetUploadAllowed;
    }

    public EcAlbumDetailConfig(int i, long j, String albumName, boolean z) {
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        this.enterFrom = i;
        this.albumId = j;
        this.albumName = albumName;
        this.mobileNetUploadAllowed = z;
    }
}
