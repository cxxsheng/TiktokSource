package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberLabelStruct implements Serializable {

    @SerializedName("end_time_ms")
    public long endTimesMs;

    @SerializedName("icon_jump_schema")
    public String jumpUrl;

    @SerializedName("label_string")
    public String name;

    @SerializedName("priority")
    public int priority;

    @SerializedName("show_times")
    public int times;

    @SerializedName("label_type")
    public int type = LabelType.Unknown.getValue();

    @SerializedName("int_value")
    public Integer level = 0;

    public final long getEndTimesMs() {
        return this.endTimesMs;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getTimes() {
        return this.times;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.type * 31;
        String str = this.name;
        int iIntValue = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (((i + iHashCode) * 31) + this.priority) * 31;
        long j = this.endTimesMs;
        int i3 = (((i2 + ((int) (j ^ (j >>> 32)))) * 31) + this.times) * 31;
        String str2 = this.jumpUrl;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        Integer num = this.level;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return i4 + iIntValue;
    }

    public final void setEndTimesMs(long j) {
        this.endTimesMs = j;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setLevel(Integer num) {
        this.level = num;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setTimes(int i) {
        this.times = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GroupMemberLabelStruct) {
            GroupMemberLabelStruct groupMemberLabelStruct = (GroupMemberLabelStruct) obj;
            if (this.type == groupMemberLabelStruct.type && Intrinsics.areEqual(this.name, groupMemberLabelStruct.name) && this.priority == groupMemberLabelStruct.priority && this.endTimesMs == groupMemberLabelStruct.endTimesMs && this.times == groupMemberLabelStruct.times && Intrinsics.areEqual(this.jumpUrl, groupMemberLabelStruct.jumpUrl) && Intrinsics.areEqual(this.level, groupMemberLabelStruct.level)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x011d, code lost:
    
        if (r0 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1730310v1G getIconConfig(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.IconScene r9, com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType r10) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct.getIconConfig(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.IconScene, com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType):X.0v1G");
    }
}
