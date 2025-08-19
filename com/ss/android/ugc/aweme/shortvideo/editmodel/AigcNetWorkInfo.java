package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcNetWorkInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcProcessInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcNetWorkInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcNetWorkInfo> CREATOR = new Parcelable.Creator<AigcNetWorkInfo>() { // from class: X.0GGw
        @Override // android.os.Parcelable.Creator
        public final AigcNetWorkInfo[] newArray(int i) {
            return new AigcNetWorkInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcNetWorkInfo createFromParcel(Parcel parcel) {
            AigcProcessInfo aigcProcessInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                aigcProcessInfoCreateFromParcel = null;
            } else {
                aigcProcessInfoCreateFromParcel = AigcProcessInfo.CREATOR.createFromParcel(parcel);
            }
            return new AigcNetWorkInfo(aigcProcessInfoCreateFromParcel);
        }
    };

    @SerializedName("aigc_process_info")
    public AigcProcessInfo aigcProcessInfo;

    public final AigcNetWorkInfo copy(AigcProcessInfo aigcProcessInfo) {
        return new AigcNetWorkInfo(aigcProcessInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AigcNetWorkInfo) && Intrinsics.areEqual(this.aigcProcessInfo, ((AigcNetWorkInfo) obj).aigcProcessInfo);
    }

    public int hashCode() {
        AigcProcessInfo aigcProcessInfo = this.aigcProcessInfo;
        if (aigcProcessInfo == null) {
            return 0;
        }
        return aigcProcessInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcNetWorkInfo(aigcProcessInfo=");
        sb.append(this.aigcProcessInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AigcProcessInfo aigcProcessInfo = this.aigcProcessInfo;
        if (aigcProcessInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcProcessInfo.writeToParcel(dest, i);
        }
    }

    public final AigcProcessInfo getAigcProcessInfo() {
        return this.aigcProcessInfo;
    }

    public AigcNetWorkInfo() {
        this(null);
    }

    public final void setAigcProcessInfo(AigcProcessInfo aigcProcessInfo) {
        this.aigcProcessInfo = aigcProcessInfo;
    }

    public AigcNetWorkInfo(AigcProcessInfo aigcProcessInfo) {
        this.aigcProcessInfo = aigcProcessInfo;
    }
}
