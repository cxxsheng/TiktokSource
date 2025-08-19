package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class AdxCoinTask implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdxCoinTask> CREATOR = new C445510HSg(AdxCoinTask.class);

    @SerializedName("ad_coin_task_id")
    public String taskId;

    @SerializedName("ad_coin_task_key")
    public String taskKey;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.taskId);
        parcel.writeString(this.taskKey);
    }

    public AdxCoinTask() {
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskKey(String str) {
        this.taskKey = str;
    }

    public AdxCoinTask(Parcel parcel) {
        this.taskId = parcel.readString();
        this.taskKey = parcel.readString();
    }
}
