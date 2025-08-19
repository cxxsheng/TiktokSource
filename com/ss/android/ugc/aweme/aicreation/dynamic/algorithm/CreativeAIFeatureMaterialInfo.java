package com.ss.android.ugc.aweme.aicreation.dynamic.algorithm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAIFeatureMaterialInfo;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAIFeatureMaterialInfoSize;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CreativeAIFeatureMaterialInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreativeAIFeatureMaterialInfo> CREATOR = new Parcelable.Creator<CreativeAIFeatureMaterialInfo>() { // from class: X.0Fgt
        @Override // android.os.Parcelable.Creator
        public final CreativeAIFeatureMaterialInfo[] newArray(int i) {
            return new CreativeAIFeatureMaterialInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreativeAIFeatureMaterialInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreativeAIFeatureMaterialInfo(parcel.readString(), CreativeAIFeatureMaterialInfoSize.CREATOR.createFromParcel(parcel));
        }
    };

    @SerializedName("filePath")
    public final String filePath;

    @SerializedName("size")
    public final CreativeAIFeatureMaterialInfoSize size;

    private Object[] getObjects() {
        return new Object[]{this.filePath, this.size};
    }

    public final CreativeAIFeatureMaterialInfo copy(String filePath, CreativeAIFeatureMaterialInfoSize size) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(size, "size");
        return new CreativeAIFeatureMaterialInfo(filePath, size);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreativeAIFeatureMaterialInfo) {
            return CheckNpe.checkEqual(((CreativeAIFeatureMaterialInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreativeAIFeatureMaterialInfo:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.filePath);
        this.size.writeToParcel(dest, i);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final CreativeAIFeatureMaterialInfoSize getSize() {
        return this.size;
    }

    public CreativeAIFeatureMaterialInfo(String filePath, CreativeAIFeatureMaterialInfoSize size) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(size, "size");
        this.filePath = filePath;
        this.size = size;
    }
}
