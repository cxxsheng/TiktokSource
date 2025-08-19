package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationQueueInfo> CREATOR = new Parcelable.Creator<AICreationQueueInfo>() { // from class: X.0GFi
        @Override // android.os.Parcelable.Creator
        public final AICreationQueueInfo[] newArray(int i) {
            return new AICreationQueueInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationQueueInfo createFromParcel(Parcel parcel) {
            boolean z;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            String string = parcel.readString();
            long j = parcel.readLong();
            String string2 = parcel.readString();
            long j2 = parcel.readLong();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            int i2 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(AigcMedia.CREATOR.createFromParcel(parcel));
                }
            }
            return new AICreationQueueInfo(z, i, string, j, string2, j2, string3, arrayListCreateStringArrayList, string4, string5, i2, arrayList);
        }
    };

    @SerializedName("async_generated_resources")
    public List<AigcMedia> asyncGeneratedResult;

    @SerializedName("ai_creation_create_time")
    public long createTime;

    @SerializedName("enter_edit_method")
    public String enterEditMethod;

    @SerializedName("ai_creation_queue_image_url")
    public List<String> imageUrl;

    @SerializedName("media_type")
    public int mediaType;

    @SerializedName("ai_creation_queue_req_key")
    public String reqKey;

    @SerializedName("ai_creation_queue_save_path")
    public String savePath;

    @SerializedName("ai_creation_queue_status")
    public int status;

    @SerializedName("ai_creation_queue_task_id")
    public String taskId;

    @SerializedName("ai_creation_use_queue")
    public boolean useQueue;

    @SerializedName("ai_creation_queue_waiting_time")
    public long waitingTime;

    @SerializedName("ai_creation_queue_waiting_time_tip")
    public String waitingTimeTip;

    public final AICreationQueueInfo copy(boolean z, int i, String taskId, long j, String str, long j2, String reqKey, List<String> list, String savePath, String enterEditMethod, int i2, List<AigcMedia> list2) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(reqKey, "reqKey");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(enterEditMethod, "enterEditMethod");
        return new AICreationQueueInfo(z, i, taskId, j, str, j2, reqKey, list, savePath, enterEditMethod, i2, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationQueueInfo)) {
            return false;
        }
        AICreationQueueInfo aICreationQueueInfo = (AICreationQueueInfo) obj;
        return this.useQueue == aICreationQueueInfo.useQueue && this.status == aICreationQueueInfo.status && Intrinsics.areEqual(this.taskId, aICreationQueueInfo.taskId) && this.waitingTime == aICreationQueueInfo.waitingTime && Intrinsics.areEqual(this.waitingTimeTip, aICreationQueueInfo.waitingTimeTip) && this.createTime == aICreationQueueInfo.createTime && Intrinsics.areEqual(this.reqKey, aICreationQueueInfo.reqKey) && Intrinsics.areEqual(this.imageUrl, aICreationQueueInfo.imageUrl) && Intrinsics.areEqual(this.savePath, aICreationQueueInfo.savePath) && Intrinsics.areEqual(this.enterEditMethod, aICreationQueueInfo.enterEditMethod) && this.mediaType == aICreationQueueInfo.mediaType && Intrinsics.areEqual(this.asyncGeneratedResult, aICreationQueueInfo.asyncGeneratedResult);
    }

    public int hashCode() {
        int iHashCode = (((((this.useQueue ? 1231 : 1237) * 31) + this.status) * 31) + this.taskId.hashCode()) * 31;
        long j = this.waitingTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.waitingTimeTip;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j2 = this.createTime;
        int iHashCode3 = (((((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.reqKey.hashCode()) * 31;
        List<String> list = this.imageUrl;
        int iHashCode4 = (((((((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.savePath.hashCode()) * 31) + this.enterEditMethod.hashCode()) * 31) + this.mediaType) * 31;
        List<AigcMedia> list2 = this.asyncGeneratedResult;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "AICreationQueueInfo(useQueue=" + this.useQueue + ", status=" + this.status + ", taskId=" + this.taskId + ", waitingTime=" + this.waitingTime + ", waitingTimeTip=" + this.waitingTimeTip + ", createTime=" + this.createTime + ", reqKey=" + this.reqKey + ", imageUrl=" + this.imageUrl + ", savePath=" + this.savePath + ", enterEditMethod=" + this.enterEditMethod + ", mediaType=" + this.mediaType + ", asyncGeneratedResult=" + this.asyncGeneratedResult + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.useQueue ? 1 : 0);
        dest.writeInt(this.status);
        dest.writeString(this.taskId);
        dest.writeLong(this.waitingTime);
        dest.writeString(this.waitingTimeTip);
        dest.writeLong(this.createTime);
        dest.writeString(this.reqKey);
        dest.writeStringList(this.imageUrl);
        dest.writeString(this.savePath);
        dest.writeString(this.enterEditMethod);
        dest.writeInt(this.mediaType);
        List<AigcMedia> list = this.asyncGeneratedResult;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AigcMedia> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<AigcMedia> getAsyncGeneratedResult() {
        return this.asyncGeneratedResult;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getEnterEditMethod() {
        return this.enterEditMethod;
    }

    public final List<String> getImageUrl() {
        return this.imageUrl;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getReqKey() {
        return this.reqKey;
    }

    public final String getSavePath() {
        return this.savePath;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final boolean getUseQueue() {
        return this.useQueue;
    }

    public final long getWaitingTime() {
        return this.waitingTime;
    }

    public final String getWaitingTimeTip() {
        return this.waitingTimeTip;
    }

    public final boolean isInProgress() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public final boolean isWaiting() {
        if (this.status == 0) {
            return true;
        }
        return false;
    }

    public final boolean isFailed() {
        if (this.status == -1) {
            return true;
        }
        return false;
    }

    public final boolean isSuccess() {
        int i = this.status;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        return true;
    }

    public AICreationQueueInfo() {
        this(false, 0, "", 60000L, null, 0L, "", null, "", "", 0, null);
    }

    public final void setAsyncGeneratedResult(List<AigcMedia> list) {
        this.asyncGeneratedResult = list;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setImageUrl(List<String> list) {
        this.imageUrl = list;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUseQueue(boolean z) {
        this.useQueue = z;
    }

    public final void setWaitingTime(long j) {
        this.waitingTime = j;
    }

    public final void setWaitingTimeTip(String str) {
        this.waitingTimeTip = str;
    }

    public final void setEnterEditMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterEditMethod = str;
    }

    public final void setReqKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reqKey = str;
    }

    public final void setSavePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.savePath = str;
    }

    public final void setTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public AICreationQueueInfo(boolean z, int i, String taskId, long j, String str, long j2, String reqKey, List<String> list, String savePath, String enterEditMethod, int i2, List<AigcMedia> list2) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(reqKey, "reqKey");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(enterEditMethod, "enterEditMethod");
        this.useQueue = z;
        this.status = i;
        this.taskId = taskId;
        this.waitingTime = j;
        this.waitingTimeTip = str;
        this.createTime = j2;
        this.reqKey = reqKey;
        this.imageUrl = list;
        this.savePath = savePath;
        this.enterEditMethod = enterEditMethod;
        this.mediaType = i2;
        this.asyncGeneratedResult = list2;
    }
}
