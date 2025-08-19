package com.ss.android.ugc.aweme.services.composer.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumSelectSize implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumSelectSize> CREATOR = new Creator();
    public final int minHeight;
    public final int minWidth;
    public final String srcLimitedToast;

    public static final class Creator implements Parcelable.Creator<AlbumSelectSize> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumSelectSize createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumSelectSize(parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumSelectSize[] newArray(int i) {
            return new AlbumSelectSize[i];
        }
    }

    public final AlbumSelectSize copy(int i, int i2, String str) {
        return new AlbumSelectSize(i, i2, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumSelectSize)) {
            return false;
        }
        AlbumSelectSize albumSelectSize = (AlbumSelectSize) obj;
        return this.minWidth == albumSelectSize.minWidth && this.minHeight == albumSelectSize.minHeight && Intrinsics.areEqual(this.srcLimitedToast, albumSelectSize.srcLimitedToast);
    }

    public int hashCode() {
        int i = ((this.minWidth * 31) + this.minHeight) * 31;
        String str = this.srcLimitedToast;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumSelectSize(minWidth=");
        sb.append(this.minWidth);
        sb.append(", minHeight=");
        sb.append(this.minHeight);
        sb.append(", srcLimitedToast=");
        sb.append(this.srcLimitedToast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.minWidth);
        dest.writeInt(this.minHeight);
        dest.writeString(this.srcLimitedToast);
    }

    public final int getMinHeight() {
        return this.minHeight;
    }

    public final int getMinWidth() {
        return this.minWidth;
    }

    public final String getSrcLimitedToast() {
        return this.srcLimitedToast;
    }

    public AlbumSelectSize(int i, int i2, String str) {
        this.minWidth = i;
        this.minHeight = i2;
        this.srcLimitedToast = str;
    }
}
