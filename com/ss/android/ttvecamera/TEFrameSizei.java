package com.ss.android.ttvecamera;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes30.dex */
public class TEFrameSizei implements Parcelable {
    public static final Parcelable.Creator<TEFrameSizei> CREATOR = new Parcelable.Creator<TEFrameSizei>() { // from class: X.0voP
        @Override // android.os.Parcelable.Creator
        public final TEFrameSizei[] newArray(int i) {
            return new TEFrameSizei[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TEFrameSizei createFromParcel(Parcel parcel) {
            return new TEFrameSizei(parcel);
        }
    };
    public int a;
    public int b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public TEFrameSizei() {
        this.a = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.b = OpenOptimizeTakePhotoMaxH.OPTION_H;
    }

    public final int hashCode() {
        return (this.a * 65537) + 1 + this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append("x");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public TEFrameSizei(Parcel parcel) {
        this.a = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.b = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TEFrameSizei)) {
            return false;
        }
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        if (this.a != tEFrameSizei.a || this.b != tEFrameSizei.b) {
            return false;
        }
        return true;
    }

    public TEFrameSizei(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }
}
