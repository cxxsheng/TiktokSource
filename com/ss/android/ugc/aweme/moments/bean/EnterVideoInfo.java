package com.ss.android.ugc.aweme.moments.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EnterVideoInfo {

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("template_id")
    public final String templateId;

    public final EnterVideoInfo copy(String str, String str2) {
        return new EnterVideoInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterVideoInfo)) {
            return false;
        }
        EnterVideoInfo enterVideoInfo = (EnterVideoInfo) obj;
        return Intrinsics.areEqual(this.groupId, enterVideoInfo.groupId) && Intrinsics.areEqual(this.templateId, enterVideoInfo.templateId);
    }

    public int hashCode() {
        String str = this.groupId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.templateId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterVideoInfo(groupId=");
        sb.append(this.groupId);
        sb.append(", templateId=");
        sb.append(this.templateId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public EnterVideoInfo() {
        this(null, null);
    }

    public EnterVideoInfo(String str, String str2) {
        this.groupId = str;
        this.templateId = str2;
    }
}
