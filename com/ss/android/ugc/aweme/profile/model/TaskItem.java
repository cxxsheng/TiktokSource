package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TaskItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<TaskItem> CREATOR = new C445510HSg(TaskItem.class);

    @SerializedName("detail_page_url")
    public final String detailPageUrl;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("id")
    public final Long id;

    @SerializedName("reward")
    public final String reward;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("task_url")
    public final String taskSchema;

    @SerializedName("task_type")
    public final String taskType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("widget_url")
    public final String widgetUrl;

    public final TaskItem copy(Long l, String str, String str2, Long l2, Long l3, String str3, String str4, String str5, String str6, String str7) {
        return new TaskItem(l, str, str2, l2, l3, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskItem)) {
            return false;
        }
        TaskItem taskItem = (TaskItem) obj;
        return Intrinsics.areEqual(this.id, taskItem.id) && Intrinsics.areEqual(this.title, taskItem.title) && Intrinsics.areEqual(this.iconUrl, taskItem.iconUrl) && Intrinsics.areEqual(this.startTime, taskItem.startTime) && Intrinsics.areEqual(this.endTime, taskItem.endTime) && Intrinsics.areEqual(this.reward, taskItem.reward) && Intrinsics.areEqual(this.detailPageUrl, taskItem.detailPageUrl) && Intrinsics.areEqual(this.taskType, taskItem.taskType) && Intrinsics.areEqual(this.taskSchema, taskItem.taskSchema) && Intrinsics.areEqual(this.widgetUrl, taskItem.widgetUrl);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.startTime;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.endTime;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str3 = this.reward;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detailPageUrl;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.taskType;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.taskSchema;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.widgetUrl;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskItem(id=");
        sb.append(this.id);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", reward=");
        sb.append(this.reward);
        sb.append(", detailPageUrl=");
        sb.append(this.detailPageUrl);
        sb.append(", taskType=");
        sb.append(this.taskType);
        sb.append(", taskSchema=");
        sb.append(this.taskSchema);
        sb.append(", widgetUrl=");
        sb.append(this.widgetUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.iconUrl);
        if (this.startTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startTime.longValue());
        }
        if (this.endTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.endTime.longValue());
        }
        parcel.writeString(this.reward);
        parcel.writeString(this.detailPageUrl);
        parcel.writeString(this.taskType);
        parcel.writeString(this.taskSchema);
        parcel.writeString(this.widgetUrl);
    }

    public final String getDetailPageUrl() {
        return this.detailPageUrl;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getReward() {
        return this.reward;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTaskSchema() {
        return this.taskSchema;
    }

    public final String getTaskType() {
        return this.taskType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWidgetUrl() {
        return this.widgetUrl;
    }

    public TaskItem() {
        this(0L, null, null, null, null, null, null, null, null, null);
    }

    public TaskItem(Parcel parcel) {
        this(0L, null, null, null, null, null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.title = parcel.readString();
        this.iconUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.startTime = null;
        } else {
            this.startTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.endTime = null;
        } else {
            this.endTime = Long.valueOf(parcel.readLong());
        }
        this.reward = parcel.readString();
        this.detailPageUrl = parcel.readString();
        this.taskType = parcel.readString();
        this.taskSchema = parcel.readString();
        this.widgetUrl = parcel.readString();
    }

    public TaskItem(Long l, String str, String str2, Long l2, Long l3, String str3, String str4, String str5, String str6, String str7) {
        this.id = l;
        this.title = str;
        this.iconUrl = str2;
        this.startTime = l2;
        this.endTime = l3;
        this.reward = str3;
        this.detailPageUrl = str4;
        this.taskType = str5;
        this.taskSchema = str6;
        this.widgetUrl = str7;
    }
}
