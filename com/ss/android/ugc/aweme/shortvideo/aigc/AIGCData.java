package com.ss.android.ugc.aweme.shortvideo.aigc;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.aigc.AICreationMainCameraData;
import com.ss.android.ugc.aweme.shortvideo.aigc.AIGCCameraData;
import com.ss.android.ugc.aweme.shortvideo.aigc.AIGCData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AIGCData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCData> CREATOR = new Parcelable.Creator<AIGCData>() { // from class: X.0RWb
        @Override // android.os.Parcelable.Creator
        public final AIGCData[] newArray(int i) {
            return new AIGCData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCData createFromParcel(Parcel parcel) {
            AIGCCameraData aIGCCameraDataCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AICreationMainCameraData aICreationMainCameraDataCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aIGCCameraDataCreateFromParcel = null;
            } else {
                aIGCCameraDataCreateFromParcel = AIGCCameraData.CREATOR.createFromParcel(parcel);
            }
            AIGCCameraData aIGCCameraData = aIGCCameraDataCreateFromParcel;
            if (parcel.readInt() != 0) {
                aICreationMainCameraDataCreateFromParcel = AICreationMainCameraData.CREATOR.createFromParcel(parcel);
            }
            return new AIGCData(aIGCCameraData, aICreationMainCameraDataCreateFromParcel);
        }
    };
    public AIGCCameraData loraCamera;
    public AICreationMainCameraData mainCamera;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AIGCCameraData aIGCCameraData = this.loraCamera;
        if (aIGCCameraData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCCameraData.writeToParcel(dest, i);
        }
        AICreationMainCameraData aICreationMainCameraData = this.mainCamera;
        if (aICreationMainCameraData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationMainCameraData.writeToParcel(dest, i);
        }
    }

    public final AIGCCameraData getLoraCamera() {
        return this.loraCamera;
    }

    public final AICreationMainCameraData getMainCamera() {
        return this.mainCamera;
    }

    public final void setLoraCamera(AIGCCameraData aIGCCameraData) {
        this.loraCamera = aIGCCameraData;
    }

    public final void setMainCamera(AICreationMainCameraData aICreationMainCameraData) {
        this.mainCamera = aICreationMainCameraData;
    }

    public AIGCData(AIGCCameraData aIGCCameraData, AICreationMainCameraData aICreationMainCameraData) {
        this.loraCamera = aIGCCameraData;
        this.mainCamera = aICreationMainCameraData;
    }
}
