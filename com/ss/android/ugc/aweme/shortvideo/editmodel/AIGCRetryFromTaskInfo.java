package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCRetryFromTaskInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCRetryFromTaskInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCRetryFromTaskInfo> CREATOR = new Parcelable.Creator<AIGCRetryFromTaskInfo>() { // from class: X.0GGq
        @Override // android.os.Parcelable.Creator
        public final AIGCRetryFromTaskInfo[] newArray(int i) {
            return new AIGCRetryFromTaskInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCRetryFromTaskInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new AIGCRetryFromTaskInfo(string, string2, z, z2);
        }
    };

    @SerializedName("creation_id")
    public String creationId;

    @SerializedName("old_draft_deleted")
    public boolean isDraftDeleted;

    @SerializedName("is_task_deleted")
    public boolean isTaskDeleted;

    @SerializedName("task_id")
    public String taskId;

    public final AIGCRetryFromTaskInfo copy(String str, String str2, boolean z, boolean z2) {
        return new AIGCRetryFromTaskInfo(str, str2, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCRetryFromTaskInfo)) {
            return false;
        }
        AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo = (AIGCRetryFromTaskInfo) obj;
        return Intrinsics.areEqual(this.taskId, aIGCRetryFromTaskInfo.taskId) && Intrinsics.areEqual(this.creationId, aIGCRetryFromTaskInfo.creationId) && this.isDraftDeleted == aIGCRetryFromTaskInfo.isDraftDeleted && this.isTaskDeleted == aIGCRetryFromTaskInfo.isTaskDeleted;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creationId;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isDraftDeleted ? 1231 : 1237)) * 31) + (this.isTaskDeleted ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCRetryFromTaskInfo(taskId=");
        sb.append(this.taskId);
        sb.append(", creationId=");
        sb.append(this.creationId);
        sb.append(", isDraftDeleted=");
        sb.append(this.isDraftDeleted);
        sb.append(", isTaskDeleted=");
        sb.append(this.isTaskDeleted);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskId);
        dest.writeString(this.creationId);
        dest.writeInt(this.isDraftDeleted ? 1 : 0);
        dest.writeInt(this.isTaskDeleted ? 1 : 0);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final boolean isDraftDeleted() {
        return this.isDraftDeleted;
    }

    public final boolean isTaskDeleted() {
        return this.isTaskDeleted;
    }

    public AIGCRetryFromTaskInfo() {
        this(null, null, false, false);
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setDraftDeleted(boolean z) {
        this.isDraftDeleted = z;
    }

    public final void setTaskDeleted(boolean z) {
        this.isTaskDeleted = z;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public AIGCRetryFromTaskInfo(String str) {
        this(str, null, false, false);
    }

    public AIGCRetryFromTaskInfo(String str, String str2) {
        this(str, str2, false, false);
    }

    public AIGCRetryFromTaskInfo(String str, String str2, boolean z) {
        this(str, str2, z, false);
    }

    public AIGCRetryFromTaskInfo(String str, String str2, boolean z, boolean z2) {
        this.taskId = str;
        this.creationId = str2;
        this.isDraftDeleted = z;
        this.isTaskDeleted = z2;
    }
}
