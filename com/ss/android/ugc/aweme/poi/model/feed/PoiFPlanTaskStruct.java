package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PoiFPlanTaskStruct implements Serializable {

    @SerializedName("group_name")
    public final String groupName;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("task_name")
    public final String taskName;

    @SerializedName("task_status")
    public final int taskStatus;

    @SerializedName("token")
    public final String token;

    public final PoiFPlanTaskStruct copy(String str, String str2, String str3, String str4, int i) {
        return new PoiFPlanTaskStruct(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFPlanTaskStruct)) {
            return false;
        }
        PoiFPlanTaskStruct poiFPlanTaskStruct = (PoiFPlanTaskStruct) obj;
        return Intrinsics.areEqual(this.groupName, poiFPlanTaskStruct.groupName) && Intrinsics.areEqual(this.taskName, poiFPlanTaskStruct.taskName) && Intrinsics.areEqual(this.token, poiFPlanTaskStruct.token) && Intrinsics.areEqual(this.schema, poiFPlanTaskStruct.schema) && this.taskStatus == poiFPlanTaskStruct.taskStatus;
    }

    public int hashCode() {
        String str = this.groupName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.token;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.taskStatus;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFPlanTaskStruct(groupName=");
        sb.append(this.groupName);
        sb.append(", taskName=");
        sb.append(this.taskName);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", taskStatus=");
        sb.append(this.taskStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final String getToken() {
        return this.token;
    }

    public PoiFPlanTaskStruct() {
        this("", "", "", "", 0);
    }

    public PoiFPlanTaskStruct(String str, String str2, String str3, String str4, int i) {
        this.groupName = str;
        this.taskName = str2;
        this.token = str3;
        this.schema = str4;
        this.taskStatus = i;
    }
}
