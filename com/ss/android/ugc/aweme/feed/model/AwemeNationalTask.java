package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class AwemeNationalTask implements Serializable, Parcelable {

    @SerializedName("live_appointment")
    public AwemeRawAd liveAppointment;

    @SerializedName("link_info")
    public NationalTaskLink nationalTaskLink;

    @SerializedName("task_id")
    public String taskId;
    public static final Parcelable.Creator<AwemeNationalTask> CREATOR = new C445510HSg(AwemeNationalTask.class);
    public static final ProtoAdapter<AwemeNationalTask> ADAPTER = new ProtobufAwemeNationalTaskStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.nationalTaskLink, i);
        parcel.writeParcelable(this.liveAppointment, i);
        parcel.writeString(this.taskId);
    }

    public AwemeNationalTask() {
    }

    public AwemeRawAd getLiveAppointment() {
        return this.liveAppointment;
    }

    public NationalTaskLink getNationalTaskLink() {
        return this.nationalTaskLink;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setNationalTaskLink(NationalTaskLink nationalTaskLink) {
        this.nationalTaskLink = nationalTaskLink;
    }

    public AwemeNationalTask(Parcel parcel) {
        this.nationalTaskLink = (NationalTaskLink) parcel.readParcelable(NationalTaskLink.class.getClassLoader());
        this.liveAppointment = (AwemeRawAd) parcel.readParcelable(AwemeRawAd.class.getClassLoader());
        this.taskId = parcel.readString();
    }
}
