package com.bytedance.locallife.aweme.groupon.basicmodule.task.parser;

import X.C0UY5;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AtomicTaskTrigger {

    @SerializedName("trigger_combination")
    public final C0UY5 triggerCombination;

    @SerializedName("trigger_source")
    public final List<String> triggerSource;

    @SerializedName("trigger_type")
    public final String triggerType;

    public final AtomicTaskTrigger copy(String str, List<String> list, C0UY5 c0uy5) {
        return new AtomicTaskTrigger(str, list, c0uy5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AtomicTaskTrigger)) {
            return false;
        }
        AtomicTaskTrigger atomicTaskTrigger = (AtomicTaskTrigger) obj;
        return Intrinsics.areEqual(this.triggerType, atomicTaskTrigger.triggerType) && Intrinsics.areEqual(this.triggerSource, atomicTaskTrigger.triggerSource) && Intrinsics.areEqual(this.triggerCombination, atomicTaskTrigger.triggerCombination);
    }

    public int hashCode() {
        String str = this.triggerType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.triggerSource;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C0UY5 c0uy5 = this.triggerCombination;
        return iHashCode2 + (c0uy5 != null ? c0uy5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskTrigger(triggerType=");
        sb.append(this.triggerType);
        sb.append(", triggerSource=");
        sb.append(this.triggerSource);
        sb.append(", triggerCombination=");
        sb.append(this.triggerCombination);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0UY5 getTriggerCombination() {
        return this.triggerCombination;
    }

    public final List<String> getTriggerSource() {
        return this.triggerSource;
    }

    public final String getTriggerType() {
        return this.triggerType;
    }

    public AtomicTaskTrigger() {
        this("", null, null);
    }

    public AtomicTaskTrigger(String str, List<String> list, C0UY5 c0uy5) {
        this.triggerType = str;
        this.triggerSource = list;
        this.triggerCombination = c0uy5;
    }
}
