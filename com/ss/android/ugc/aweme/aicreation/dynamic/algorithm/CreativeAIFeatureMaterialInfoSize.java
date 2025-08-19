package com.ss.android.ugc.aweme.aicreation.dynamic.algorithm;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAIFeatureMaterialInfoSize;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CreativeAIFeatureMaterialInfoSize implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreativeAIFeatureMaterialInfoSize> CREATOR = new Parcelable.Creator<CreativeAIFeatureMaterialInfoSize>() { // from class: X.0Fgs
        @Override // android.os.Parcelable.Creator
        public final CreativeAIFeatureMaterialInfoSize[] newArray(int i) {
            return new CreativeAIFeatureMaterialInfoSize[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreativeAIFeatureMaterialInfoSize createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreativeAIFeatureMaterialInfoSize(parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("height")
    public final int height;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final CreativeAIFeatureMaterialInfoSize copy(int i, int i2) {
        return new CreativeAIFeatureMaterialInfoSize(i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreativeAIFeatureMaterialInfoSize) {
            return CheckNpe.checkEqual(((CreativeAIFeatureMaterialInfoSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreativeAIFeatureMaterialInfoSize:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.width);
        dest.writeInt(this.height);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String toSizeString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.width);
        sb.append('*');
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public CreativeAIFeatureMaterialInfoSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
