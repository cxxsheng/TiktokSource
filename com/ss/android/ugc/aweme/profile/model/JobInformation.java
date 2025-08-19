package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class JobInformation implements Serializable, Parcelable {
    public static final Parcelable.Creator<JobInformation> CREATOR = new C445510HSg(JobInformation.class);

    @SerializedName("job_name")
    public String jobName;

    @SerializedName("jump_url")
    public String jumpUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.jobName);
        parcel.writeString(this.jumpUrl);
    }

    public JobInformation() {
    }

    public final String getJobName() {
        return this.jobName;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final void setJobName(String str) {
        this.jobName = str;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public JobInformation(Parcel parcel) {
        this.jobName = parcel.readString();
        this.jumpUrl = parcel.readString();
    }
}
