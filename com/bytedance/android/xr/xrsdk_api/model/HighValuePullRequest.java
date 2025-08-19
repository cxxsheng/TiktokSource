package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.HighValuePullRequest;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HighValuePullRequest implements Parcelable {
    public static final Parcelable.Creator<HighValuePullRequest> CREATOR = new Parcelable.Creator<HighValuePullRequest>() { // from class: X.0G2V
        @Override // android.os.Parcelable.Creator
        public final HighValuePullRequest[] newArray(int i) {
            return new HighValuePullRequest[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HighValuePullRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HighValuePullRequest(parcel.readString());
        }
    };

    @SerializedName("effect_sdk_version")
    public String effectSdkVersion;

    private Object[] getObjects() {
        return new Object[]{this.effectSdkVersion};
    }

    public final HighValuePullRequest copy(String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        return new HighValuePullRequest(effectSdkVersion);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HighValuePullRequest) {
            return CheckNpe.checkEqual(((HighValuePullRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HighValuePullRequest:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectSdkVersion);
    }

    public final String getEffectSdkVersion() {
        return this.effectSdkVersion;
    }

    public HighValuePullRequest() {
        this("");
    }

    public final void setEffectSdkVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectSdkVersion = str;
    }

    public HighValuePullRequest(String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        this.effectSdkVersion = effectSdkVersion;
    }
}
