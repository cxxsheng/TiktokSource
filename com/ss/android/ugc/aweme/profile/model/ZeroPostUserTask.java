package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ZeroPostUserTask implements Serializable, Parcelable {
    public static final Parcelable.Creator<ZeroPostUserTask> CREATOR = new C445510HSg(ZeroPostUserTask.class);

    @SerializedName("task_count")
    public final Integer taskCount;

    @SerializedName("detail_rule_url")
    public final String taskDetailUrl;

    @SerializedName("user_task_item")
    public final List<TaskItem> taskItems;

    @SerializedName("help_content")
    public final String taskTips;

    public final ZeroPostUserTask copy(Integer num, String str, String str2, List<TaskItem> list) {
        return new ZeroPostUserTask(num, str, str2, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZeroPostUserTask)) {
            return false;
        }
        ZeroPostUserTask zeroPostUserTask = (ZeroPostUserTask) obj;
        return Intrinsics.areEqual(this.taskCount, zeroPostUserTask.taskCount) && Intrinsics.areEqual(this.taskTips, zeroPostUserTask.taskTips) && Intrinsics.areEqual(this.taskDetailUrl, zeroPostUserTask.taskDetailUrl) && Intrinsics.areEqual(this.taskItems, zeroPostUserTask.taskItems);
    }

    public int hashCode() {
        Integer num = this.taskCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.taskTips;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskDetailUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TaskItem> list = this.taskItems;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZeroPostUserTask(taskCount=");
        sb.append(this.taskCount);
        sb.append(", taskTips=");
        sb.append(this.taskTips);
        sb.append(", taskDetailUrl=");
        sb.append(this.taskDetailUrl);
        sb.append(", taskItems=");
        sb.append(this.taskItems);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.taskCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.taskCount.intValue());
        }
        parcel.writeString(this.taskTips);
        parcel.writeString(this.taskDetailUrl);
        parcel.writeTypedList(this.taskItems);
    }

    public final Integer getTaskCount() {
        return this.taskCount;
    }

    public final String getTaskDetailUrl() {
        return this.taskDetailUrl;
    }

    public final List<TaskItem> getTaskItems() {
        return this.taskItems;
    }

    public final String getTaskTips() {
        return this.taskTips;
    }

    public ZeroPostUserTask() {
        this(0, null, null, null);
    }

    public ZeroPostUserTask(Parcel parcel) {
        Integer numValueOf;
        this(0, null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.taskCount = numValueOf;
        this.taskTips = parcel.readString();
        this.taskDetailUrl = parcel.readString();
        this.taskItems = parcel.createTypedArrayList(TaskItem.CREATOR);
    }

    public ZeroPostUserTask(Integer num, String str, String str2, List<TaskItem> list) {
        this.taskCount = num;
        this.taskTips = str;
        this.taskDetailUrl = str2;
        this.taskItems = list;
    }
}
