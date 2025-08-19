package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$HotTaskStaticInfo {

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("id")
    public final String id;

    @SerializedName("start_time")
    public final Long startTime;

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.id;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }

    public final boolean isValid(long j) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        if (this.id != null && Intrinsics.areEqual(this.enable, Boolean.TRUE)) {
            Long l = this.endTime;
            long jLongValue4 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long l2 = this.startTime;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jLongValue > jLongValue2) {
                Long l3 = this.startTime;
                if (l3 != null) {
                    jLongValue3 = l3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                if (j > jLongValue3) {
                    Long l4 = this.endTime;
                    if (l4 != null) {
                        jLongValue4 = l4.longValue();
                    }
                    if (j < jLongValue4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
