package com.ss.android.ugc.aweme.shortvideo.aigc;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.aigc.AIGCCameraData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AIGCCameraData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCCameraData> CREATOR = new Parcelable.Creator<AIGCCameraData>() { // from class: X.0RWc
        @Override // android.os.Parcelable.Creator
        public final AIGCCameraData[] newArray(int i) {
            return new AIGCCameraData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCCameraData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new AIGCCameraData(boolValueOf);
        }
    };
    public Boolean isFromAIGCCamera;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isFromAIGCCamera;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean isFromAIGCCamera() {
        return this.isFromAIGCCamera;
    }

    public AIGCCameraData() {
        this(Boolean.FALSE);
    }

    public final void setFromAIGCCamera(Boolean bool) {
        this.isFromAIGCCamera = bool;
    }

    public AIGCCameraData(Boolean bool) {
        this.isFromAIGCCamera = bool;
    }
}
