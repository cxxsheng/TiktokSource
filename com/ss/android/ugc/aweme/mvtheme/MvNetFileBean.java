package com.ss.android.ugc.aweme.mvtheme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MvNetFileBean implements Serializable, Parcelable {
    public static final Parcelable.Creator<MvNetFileBean> CREATOR = new Parcelable.Creator<MvNetFileBean>() { // from class: X.0RkM
        @Override // android.os.Parcelable.Creator
        public final MvNetFileBean[] newArray(int i) {
            return new MvNetFileBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvNetFileBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MvNetFileBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("algorithm")
    public final String algorithm;

    @SerializedName("filePath")
    @DraftTransMark
    public final String filePath;

    @SerializedName("jsonParams")
    public final String jsonParams;

    @SerializedName("photo_path")
    @DraftTransMark
    public final String photonPath;

    public final Object[] LIZ() {
        return new Object[]{this.photonPath, this.algorithm, this.filePath, this.jsonParams};
    }

    public final MvNetFileBean copy(String photonPath, String algorithm, String filePath, String jsonParams) {
        Intrinsics.checkNotNullParameter(photonPath, "photonPath");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        return new MvNetFileBean(photonPath, algorithm, filePath, jsonParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MvNetFileBean) {
            return CheckNpe.checkEqual(((MvNetFileBean) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MvNetFileBean:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.photonPath);
        dest.writeString(this.algorithm);
        dest.writeString(this.filePath);
        dest.writeString(this.jsonParams);
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getJsonParams() {
        return this.jsonParams;
    }

    public final String getPhotonPath() {
        return this.photonPath;
    }

    public MvNetFileBean(String photonPath, String algorithm, String filePath, String jsonParams) {
        Intrinsics.checkNotNullParameter(photonPath, "photonPath");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        this.photonPath = photonPath;
        this.algorithm = algorithm;
        this.filePath = filePath;
        this.jsonParams = jsonParams;
    }
}
