package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class InnerPushExitInfo implements Serializable {

    @SerializedName("exit_action_count")
    public Integer actionCount;

    @SerializedName("exit_action_type")
    public Integer actionType;

    @SerializedName("exit_hidden_period")
    public Long hiddenPeriod;

    @SerializedName("name")
    public String value;

    public final InnerPushExitInfo copy(String str, Integer num, Integer num2, Long l) {
        return new InnerPushExitInfo(str, num, num2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPushExitInfo)) {
            return false;
        }
        InnerPushExitInfo innerPushExitInfo = (InnerPushExitInfo) obj;
        return Intrinsics.areEqual(this.value, innerPushExitInfo.value) && Intrinsics.areEqual(this.actionCount, innerPushExitInfo.actionCount) && Intrinsics.areEqual(this.actionType, innerPushExitInfo.actionType) && Intrinsics.areEqual(this.hiddenPeriod, innerPushExitInfo.hiddenPeriod);
    }

    public int hashCode() {
        String str = this.value;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.actionCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.actionType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.hiddenPeriod;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPushExitInfo(value=");
        sb.append(this.value);
        sb.append(", actionCount=");
        sb.append(this.actionCount);
        sb.append(", actionType=");
        sb.append(this.actionType);
        sb.append(", hiddenPeriod=");
        sb.append(this.hiddenPeriod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getActionCount() {
        return this.actionCount;
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final Long getHiddenPeriod() {
        return this.hiddenPeriod;
    }

    public final String getValue() {
        return this.value;
    }

    public InnerPushExitInfo() {
        this(null, null, null, 0L);
    }

    public final void setActionCount(Integer num) {
        this.actionCount = num;
    }

    public final void setActionType(Integer num) {
        this.actionType = num;
    }

    public final void setHiddenPeriod(Long l) {
        this.hiddenPeriod = l;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public InnerPushExitInfo(String str, Integer num, Integer num2, Long l) {
        this.value = str;
        this.actionCount = num;
        this.actionType = num2;
        this.hiddenPeriod = l;
    }
}
