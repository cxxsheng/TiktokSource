package com.ss.android.ugc.aweme.shortvideo.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditFrameStageModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditFrameStageModel> CREATOR = new Parcelable.Creator<EditFrameStageModel>() { // from class: X.0Raj
        @Override // android.os.Parcelable.Creator
        public final EditFrameStageModel[] newArray(int i) {
            return new EditFrameStageModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditFrameStageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditFrameStageModel();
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

    @SerializedName("edit_frame_end_time")
    public long editFrameEndTime = -1;

    @SerializedName("fill_creation_data_time")
    public long fillCreationDataDuration = -1;

    @SerializedName("root_scene_create_view_duration")
    public long rootSceneCreateViewDuration = -1;

    @SerializedName("root_scene_activity_create_duration")
    public long rootSceneActivityCreatedDuration = -1;

    @SerializedName("root_attach_component_duration")
    public long rootAttachComponentDuration = -1;

    @SerializedName("root_load_ui_duration")
    public long rootLoadUIDuration = -1;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final long getEditActivityCreateTime() {
        return this.activityCreateTime;
    }

    public final long getEditFrameEndTime() {
        return this.editFrameEndTime;
    }

    public final long getEditFrameStartTime() {
        return this.frameStartTime;
    }

    public final long getFillCreationDataDuration() {
        return this.fillCreationDataDuration;
    }

    public final long getRootAttachComponentDuration() {
        return this.rootAttachComponentDuration;
    }

    public final long getRootLoadUIDuration() {
        return this.rootLoadUIDuration;
    }

    public final long getRootSceneActivityCreatedDuration() {
        return this.rootSceneActivityCreatedDuration;
    }

    public final long getRootSceneCreateViewDuration() {
        return this.rootSceneCreateViewDuration;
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

    public final long getCameraFrameEndStageTime() {
        return this.editFrameEndTime - this.frameStartTime;
    }

    public final long getStartActivityStageTime() {
        return this.startActivityTime - this.frameStartTime;
    }

    public final boolean isEditFrameValid() {
        if (this.frameStartTime > 0 && this.startActivityTime > 0 && this.activityCreateTime > 0 && this.activityStartTime > 0 && this.activityResumeTime > 0 && this.editFrameEndTime > 0) {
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

    public final void setEditFrameTime(long j) {
        this.editFrameEndTime = j;
    }

    public final void setFillCreationDataDuration(long j) {
        this.fillCreationDataDuration = j;
    }

    public final void setRootAttachComponentDuration(long j) {
        this.rootAttachComponentDuration = j;
    }

    public final void setRootLoadUIDuration(long j) {
        this.rootLoadUIDuration = j;
    }

    public final void setRootSceneActivityCreatedDuration(long j) {
        this.rootSceneActivityCreatedDuration = j;
    }

    public final void setRootSceneCreateViewDuration(long j) {
        this.rootSceneCreateViewDuration = j;
    }

    public final void setEditStartTime(long j, long j2) {
        this.frameStartTime = j;
        this.startActivityTime = j2;
    }
}
