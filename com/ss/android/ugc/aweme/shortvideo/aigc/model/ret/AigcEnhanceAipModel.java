package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAipModel;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcEnhanceAipModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcEnhanceAipModel> CREATOR = new Parcelable.Creator<AigcEnhanceAipModel>() { // from class: X.0GTx
        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceAipModel[] newArray(int i) {
            return new AigcEnhanceAipModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceAipModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new AigcEnhanceAipModel(string, string2, string3, z, z2);
        }
    };

    @SerializedName("aipDownloadBinary")
    @CCG(draftName = "enhance_feature_aip_download_binary", owner = "niudongkai")
    public final boolean aipDownloadBinary;

    @SerializedName("aipUploadBinary")
    @CCG(draftName = "enhance_feature_aip_upload_binary", owner = "niudongkai")
    public final boolean aipUploadBinary;

    @SerializedName("bizType")
    @CCG(draftName = "enhance_feature_aip_biz_type", owner = "niudongkai")
    public final String bizName;

    @SerializedName("algoReqJSONStr")
    @CCG(draftName = "enhance_feature_aip_req_json", owner = "niudongkai")
    public final String reqJson;

    @SerializedName("stepName")
    @CCG(draftName = "enhance_feature_aip_step_name", owner = "niudongkai")
    public final String stepName;

    private Object[] getObjects() {
        return new Object[]{this.bizName, this.stepName, this.reqJson, Boolean.valueOf(this.aipUploadBinary), Boolean.valueOf(this.aipDownloadBinary)};
    }

    public final AigcEnhanceAipModel copy(String bizName, String stepName, String reqJson, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(reqJson, "reqJson");
        return new AigcEnhanceAipModel(bizName, stepName, reqJson, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AigcEnhanceAipModel) {
            return CheckNpe.checkEqual(((AigcEnhanceAipModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceAipModel:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bizName);
        dest.writeString(this.stepName);
        dest.writeString(this.reqJson);
        dest.writeInt(this.aipUploadBinary ? 1 : 0);
        dest.writeInt(this.aipDownloadBinary ? 1 : 0);
    }

    public final boolean getAipDownloadBinary() {
        return this.aipDownloadBinary;
    }

    public final boolean getAipUploadBinary() {
        return this.aipUploadBinary;
    }

    public final String getBizName() {
        return this.bizName;
    }

    public final String getReqJson() {
        return this.reqJson;
    }

    public final String getStepName() {
        return this.stepName;
    }

    public AigcEnhanceAipModel() {
        this("", "", "", false, false);
    }

    public AigcEnhanceAipModel(String bizName, String stepName, String reqJson, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(reqJson, "reqJson");
        this.bizName = bizName;
        this.stepName = stepName;
        this.reqJson = reqJson;
        this.aipUploadBinary = z;
        this.aipDownloadBinary = z2;
    }
}
