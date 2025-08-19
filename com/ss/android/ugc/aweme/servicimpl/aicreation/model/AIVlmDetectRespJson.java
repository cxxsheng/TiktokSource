package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIVlmDetectRespJson;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIVlmDetectRespJson implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIVlmDetectRespJson> CREATOR = new Parcelable.Creator<AIVlmDetectRespJson>() { // from class: X.0FlX
        @Override // android.os.Parcelable.Creator
        public final AIVlmDetectRespJson[] newArray(int i) {
            return new AIVlmDetectRespJson[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIVlmDetectRespJson createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIVlmDetectRespJson(parcel.readString());
        }
    };

    @SerializedName("vlm_info")
    public final String vlmInfo;

    public final AIVlmDetectRespJson copy(String vlmInfo) {
        Intrinsics.checkNotNullParameter(vlmInfo, "vlmInfo");
        return new AIVlmDetectRespJson(vlmInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.vlmInfo);
    }

    public final String getVlmInfo() {
        return this.vlmInfo;
    }

    public int hashCode() {
        return Objects.hash(this.vlmInfo);
    }

    public String toString() {
        return CheckNpe.toStringFormat("AIVlmDetectRespJson:%s", this.vlmInfo);
    }

    public AIVlmDetectRespJson(String vlmInfo) {
        Intrinsics.checkNotNullParameter(vlmInfo, "vlmInfo");
        this.vlmInfo = vlmInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIVlmDetectRespJson)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AIVlmDetectRespJson) obj).vlmInfo}, new Object[]{this.vlmInfo});
    }
}
