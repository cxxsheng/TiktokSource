package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VESize;

/* loaded from: classes19.dex */
public class VESize implements Parcelable {
    public static final Parcelable.Creator<VESize> CREATOR = new Parcelable.Creator<VESize>() { // from class: X.0eWe
        @Override // android.os.Parcelable.Creator
        public final VESize[] newArray(int i) {
            return new VESize[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VESize createFromParcel(Parcel parcel) {
            return new VESize(parcel);
        }
    };
    public int height;
    public int width;

    /* loaded from: classes30.dex */
    public enum Ratio {
        RATIO_ORIGINAL,
        RATIO_4_3,
        RATIO_16_9,
        RATIO_1_1
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isValid() {
        if (this.width > 0 && this.height > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.width);
        sb.append("*");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public VESize(Parcel parcel) {
        this.width = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.height = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VESize)) {
            return false;
        }
        VESize vESize = (VESize) obj;
        if (this.width != vESize.width || this.height != vESize.height) {
            return false;
        }
        return true;
    }

    public VESize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }
}
