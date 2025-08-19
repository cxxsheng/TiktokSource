package com.ss.android.ugc.aweme.shortvideo;

import X.C1346960l2x;
import X.InterfaceC701290RWa;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class NationalTask implements Parcelable, Serializable {

    @SerializedName("anchor")
    public TaskAnchorInfo anchor;

    @SerializedName("mentioned_users")
    public List<? extends TaskMentionedUser> mentionedUsers;

    @SerializedName("name")
    public String name;

    @SerializedName("optional_materials")
    public List<Integer> optionalMaterials;

    @SerializedName("tag")
    public int tag;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("task_type")
    public Integer taskType;
    public static final C1346960l2x Companion = new Object() { // from class: X.0l2x
    };
    public static final Parcelable.Creator<NationalTask> CREATOR = new Parcelable.Creator<NationalTask>() { // from class: X.0FmB
        @Override // android.os.Parcelable.Creator
        public final NationalTask[] newArray(int i) {
            return new NationalTask[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NationalTask createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(NationalTask.class.getClassLoader()));
                }
            }
            String string = parcel.readString();
            TaskAnchorInfo taskAnchorInfo = (TaskAnchorInfo) parcel.readSerializable();
            int i3 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList2.add(Integer.valueOf(parcel.readInt()));
                }
            }
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new NationalTask(arrayList, string, taskAnchorInfo, i3, arrayList2, string2, numValueOf);
        }
    };

    public final NationalTask copy(List<? extends TaskMentionedUser> list, String str, TaskAnchorInfo taskAnchorInfo, int i, List<Integer> list2, String str2, Integer num) {
        return new NationalTask(list, str, taskAnchorInfo, i, list2, str2, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NationalTask)) {
            return false;
        }
        NationalTask nationalTask = (NationalTask) obj;
        return Intrinsics.areEqual(this.mentionedUsers, nationalTask.mentionedUsers) && Intrinsics.areEqual(this.taskId, nationalTask.taskId) && Intrinsics.areEqual(this.anchor, nationalTask.anchor) && this.tag == nationalTask.tag && Intrinsics.areEqual(this.optionalMaterials, nationalTask.optionalMaterials) && Intrinsics.areEqual(this.name, nationalTask.name) && Intrinsics.areEqual(this.taskType, nationalTask.taskType);
    }

    public int hashCode() {
        List<? extends TaskMentionedUser> list = this.mentionedUsers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.taskId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TaskAnchorInfo taskAnchorInfo = this.anchor;
        int iHashCode3 = (((iHashCode2 + (taskAnchorInfo == null ? 0 : taskAnchorInfo.hashCode())) * 31) + this.tag) * 31;
        List<Integer> list2 = this.optionalMaterials;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.taskType;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NationalTask(mentionedUsers=");
        sb.append(this.mentionedUsers);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", anchor=");
        sb.append(this.anchor);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", optionalMaterials=");
        sb.append(this.optionalMaterials);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", taskType=");
        sb.append(this.taskType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<? extends TaskMentionedUser> list = this.mentionedUsers;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<? extends TaskMentionedUser> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.taskId);
        dest.writeSerializable(this.anchor);
        dest.writeInt(this.tag);
        List<Integer> list2 = this.optionalMaterials;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeInt(it2.next().intValue());
            }
        }
        dest.writeString(this.name);
        Integer num = this.taskType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final TaskAnchorInfo getAnchor() {
        return this.anchor;
    }

    public final List<TaskMentionedUser> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Integer> getOptionalMaterials() {
        return this.optionalMaterials;
    }

    public final int getTag() {
        return this.tag;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public NationalTask() {
        this(null, null, null, 0, null, null, null);
    }

    public final void setAnchor(TaskAnchorInfo taskAnchorInfo) {
        this.anchor = taskAnchorInfo;
    }

    public final void setMentionedUsers(List<? extends TaskMentionedUser> list) {
        this.mentionedUsers = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOptionalMaterials(List<Integer> list) {
        this.optionalMaterials = list;
    }

    public final void setTag(int i) {
        this.tag = i;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskType(Integer num) {
        this.taskType = num;
    }

    @JvmStatic
    public static final void register(InterfaceC701290RWa mapping) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        mapping.LIZ(NationalTask.class, "extra_key_national_task");
    }

    public NationalTask(List<? extends TaskMentionedUser> list, String str, TaskAnchorInfo taskAnchorInfo, int i, List<Integer> list2, String str2, Integer num) {
        this.mentionedUsers = list;
        this.taskId = str;
        this.anchor = taskAnchorInfo;
        this.tag = i;
        this.optionalMaterials = list2;
        this.name = str2;
        this.taskType = num;
    }
}
