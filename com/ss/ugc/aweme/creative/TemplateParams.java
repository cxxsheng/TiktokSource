package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.TemplateParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class TemplateParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<TemplateParams> CREATOR = new Parcelable.Creator<TemplateParams>() { // from class: X.0Rj8
        @Override // android.os.Parcelable.Creator
        public final TemplateParams[] newArray(int i) {
            return new TemplateParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TemplateParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TemplateParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("ai_upload_from_group_id")
    public String aiUploadFromGroupId;

    @SerializedName("ai_upload_from_template_id")
    public String aiUploadFromTemplateId;

    @SerializedName("ai_upload_last_group_id")
    public String aiUploadLastGroupId;

    @SerializedName("ai_upload_last_template_id")
    public String aiUploadLastTemplateId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aiUploadFromGroupId);
        dest.writeString(this.aiUploadLastGroupId);
        dest.writeString(this.aiUploadFromTemplateId);
        dest.writeString(this.aiUploadLastTemplateId);
    }

    public final String getAiUploadFromGroupId() {
        return this.aiUploadFromGroupId;
    }

    public final String getAiUploadFromTemplateId() {
        return this.aiUploadFromTemplateId;
    }

    public final String getAiUploadLastGroupId() {
        return this.aiUploadLastGroupId;
    }

    public final String getAiUploadLastTemplateId() {
        return this.aiUploadLastTemplateId;
    }

    public TemplateParams() {
        this(null, null, null, null);
    }

    public final void setAiUploadFromGroupId(String str) {
        this.aiUploadFromGroupId = str;
    }

    public final void setAiUploadFromTemplateId(String str) {
        this.aiUploadFromTemplateId = str;
    }

    public final void setAiUploadLastGroupId(String str) {
        this.aiUploadLastGroupId = str;
    }

    public final void setAiUploadLastTemplateId(String str) {
        this.aiUploadLastTemplateId = str;
    }

    public TemplateParams(String str, String str2, String str3, String str4) {
        this.aiUploadFromGroupId = str;
        this.aiUploadLastGroupId = str2;
        this.aiUploadFromTemplateId = str3;
        this.aiUploadLastTemplateId = str4;
    }
}
