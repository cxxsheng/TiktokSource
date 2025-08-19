package com.ss.android.ugc.aweme.services.composer.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumMaxImageSize implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumMaxImageSize> CREATOR = new Creator();
    public long maxImageFileSize;
    public String toast;

    public static final class Creator implements Parcelable.Creator<AlbumMaxImageSize> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumMaxImageSize createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumMaxImageSize(parcel.readLong(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumMaxImageSize[] newArray(int i) {
            return new AlbumMaxImageSize[i];
        }
    }

    public final AlbumMaxImageSize copy(long j, String str) {
        return new AlbumMaxImageSize(j, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumMaxImageSize)) {
            return false;
        }
        AlbumMaxImageSize albumMaxImageSize = (AlbumMaxImageSize) obj;
        return this.maxImageFileSize == albumMaxImageSize.maxImageFileSize && Intrinsics.areEqual(this.toast, albumMaxImageSize.toast);
    }

    public int hashCode() {
        long j = this.maxImageFileSize;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.toast;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumMaxImageSize(maxImageFileSize=");
        sb.append(this.maxImageFileSize);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.maxImageFileSize);
        dest.writeString(this.toast);
    }

    public final long getMaxImageFileSize() {
        return this.maxImageFileSize;
    }

    public final String getToast() {
        return this.toast;
    }

    public final void setMaxImageFileSize(long j) {
        this.maxImageFileSize = j;
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public AlbumMaxImageSize(long j, String str) {
        this.maxImageFileSize = j;
        this.toast = str;
    }
}
