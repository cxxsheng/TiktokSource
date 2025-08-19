package com.bytedance.android.xrsdk.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFlowerTaskParam implements Serializable {
    public final String taskEnterFrom;
    public final String taskExtra;
    public final String taskToast;
    public final String taskToken;
    public final Integer taskType;
    public final String taskUniqueId;

    public final XrFlowerTaskParam copy(Integer num, String str, String str2, String str3, String str4, String str5) {
        return new XrFlowerTaskParam(num, str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrFlowerTaskParam)) {
            return false;
        }
        XrFlowerTaskParam xrFlowerTaskParam = (XrFlowerTaskParam) obj;
        return Intrinsics.areEqual(this.taskType, xrFlowerTaskParam.taskType) && Intrinsics.areEqual(this.taskEnterFrom, xrFlowerTaskParam.taskEnterFrom) && Intrinsics.areEqual(this.taskToken, xrFlowerTaskParam.taskToken) && Intrinsics.areEqual(this.taskUniqueId, xrFlowerTaskParam.taskUniqueId) && Intrinsics.areEqual(this.taskToast, xrFlowerTaskParam.taskToast) && Intrinsics.areEqual(this.taskExtra, xrFlowerTaskParam.taskExtra);
    }

    public int hashCode() {
        Integer num = this.taskType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.taskEnterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskUniqueId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.taskToast;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.taskExtra;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrFlowerTaskParam(taskType=");
        sb.append(this.taskType);
        sb.append(", taskEnterFrom=");
        sb.append(this.taskEnterFrom);
        sb.append(", taskToken=");
        sb.append(this.taskToken);
        sb.append(", taskUniqueId=");
        sb.append(this.taskUniqueId);
        sb.append(", taskToast=");
        sb.append(this.taskToast);
        sb.append(", taskExtra=");
        sb.append(this.taskExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTaskEnterFrom() {
        return this.taskEnterFrom;
    }

    public final String getTaskExtra() {
        return this.taskExtra;
    }

    public final String getTaskToast() {
        return this.taskToast;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final Integer getTaskType() {
        return this.taskType;
    }

    public final String getTaskUniqueId() {
        return this.taskUniqueId;
    }

    public XrFlowerTaskParam() {
        this(0, null, null, null, null, null);
    }

    public XrFlowerTaskParam(Integer num, String str, String str2, String str3, String str4, String str5) {
        this.taskType = num;
        this.taskEnterFrom = str;
        this.taskToken = str2;
        this.taskUniqueId = str3;
        this.taskToast = str4;
        this.taskExtra = str5;
    }
}
