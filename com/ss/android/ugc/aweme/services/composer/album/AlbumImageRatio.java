package com.ss.android.ugc.aweme.services.composer.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AlbumImageRatio implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumImageRatio> CREATOR = new Creator();
    public final float imageRatio;
    public final String toast;

    public static final class Creator implements Parcelable.Creator<AlbumImageRatio> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumImageRatio createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumImageRatio(parcel.readFloat(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumImageRatio[] newArray(int i) {
            return new AlbumImageRatio[i];
        }
    }

    public final AlbumImageRatio copy(float f, String str) {
        return new AlbumImageRatio(f, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumImageRatio)) {
            return false;
        }
        AlbumImageRatio albumImageRatio = (AlbumImageRatio) obj;
        return Float.compare(this.imageRatio, albumImageRatio.imageRatio) == 0 && Intrinsics.areEqual(this.toast, albumImageRatio.toast);
    }

    public int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.imageRatio) * 31;
        String str = this.toast;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumImageRatio(imageRatio=");
        sb.append(this.imageRatio);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.imageRatio);
        dest.writeString(this.toast);
    }

    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final String getToast() {
        return this.toast;
    }

    public AlbumImageRatio(float f, String str) {
        this.imageRatio = f;
        this.toast = str;
    }
}
