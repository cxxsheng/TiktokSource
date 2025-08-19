package com.ss.android.ugc.aweme.shortvideo.prop;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordFrameStageModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordFrameStageModel> CREATOR = new Parcelable.Creator<RecordFrameStageModel>() { // from class: X.0Rac
        @Override // android.os.Parcelable.Creator
        public final RecordFrameStageModel[] newArray(int i) {
            return new RecordFrameStageModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordFrameStageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new RecordFrameStageModel();
        }
    };

    @SerializedName("frame_start_time")
    public long frameStartTime = -1;

    @SerializedName("start_activity_time")
    public long startActivityTime = -1;

    @SerializedName("activity_create_time")
    public long activityCreateTime = -1;

    @SerializedName("activity_start_time")
    public long activityStartTime = -1;

    @SerializedName("activity_resume_time")
    public long activityResumeTime = -1;

    @SerializedName("camera_frame_end_time")
    public long cameraFrameEndTime = -1;

    @SerializedName("camera_frame_on_event_time")
    public long cameraFrameOnEventTime = -1;

    @SerializedName("load_prop_time")
    public long loadPropTime = -1;

    @SerializedName("download_prop_start_time")
    public long downloadPropStartTime = -1;

    @SerializedName("download_prop_end_time")
    public long downloadPropEndTime = -1;

    @SerializedName("apply_prop_time")
    public long applyPropTime = -1;

    @SerializedName("prop_frame_end_time")
    public long propFrameEndTime = -1;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final long getActivityCreateStageTime() {
        return this.activityCreateTime - this.frameStartTime;
    }

    public final long getActivityResumeStageTime() {
        return this.activityResumeTime - this.frameStartTime;
    }

    public final long getActivityStartStageTime() {
        return this.activityStartTime - this.frameStartTime;
    }

    public final long getApplyPropStageTime() {
        return this.applyPropTime - this.frameStartTime;
    }

    public final long getCameraFrameEndStageTime() {
        return this.cameraFrameEndTime - this.frameStartTime;
    }

    public final long getCameraFrameOnEventStageTime() {
        return this.cameraFrameOnEventTime - this.frameStartTime;
    }

    public final long getDownloadPropEndStage() {
        return this.downloadPropEndTime - this.frameStartTime;
    }

    public final long getDownloadPropStartStageTime() {
        return this.downloadPropStartTime - this.frameStartTime;
    }

    public final long getLoadPropStageTime() {
        return this.loadPropTime - this.frameStartTime;
    }

    public final long getPropFrameEndStageTime() {
        return this.propFrameEndTime - this.frameStartTime;
    }

    public final long getStartActivityStageTime() {
        return this.startActivityTime - this.frameStartTime;
    }

    public final boolean isCameraFrameValid() {
        if (this.frameStartTime > 0 && this.startActivityTime > 0 && this.activityCreateTime > 0 && this.activityStartTime > 0 && this.activityResumeTime > 0 && this.cameraFrameEndTime > 0) {
            return true;
        }
        return false;
    }

    public final boolean isPropFrameValid() {
        if (isCameraFrameValid() && this.cameraFrameOnEventTime > 0 && this.loadPropTime > 0 && this.downloadPropStartTime > 0 && this.downloadPropEndTime > 0 && this.applyPropTime > 0 && this.propFrameEndTime > 0) {
            return true;
        }
        return false;
    }

    public final void setActivityCreateTime(long j) {
        this.activityCreateTime = j;
    }

    public final void setActivityResumeTime(long j) {
        this.activityResumeTime = j;
    }

    public final void setActivityStartTime(long j) {
        this.activityStartTime = j;
    }

    public final void setApplyPropTime(long j) {
        this.applyPropTime = j;
    }

    public final void setCameraFrameOnEventTime(long j) {
        this.cameraFrameOnEventTime = j;
    }

    public final void setCameraFrameTime(long j) {
        this.cameraFrameEndTime = j;
    }

    public final void setDownloadPropEndTime(long j) {
        this.downloadPropEndTime = j;
    }

    public final void setDownloadPropStartTime(long j) {
        this.downloadPropStartTime = j;
    }

    public final void setLoadPropTime(long j) {
        this.loadPropTime = j;
    }

    public final void setPropFrameEndTime(long j) {
        this.propFrameEndTime = j;
    }

    public final void setRecordStartTime(long j, long j2) {
        this.frameStartTime = j;
        this.startActivityTime = j2;
    }
}
