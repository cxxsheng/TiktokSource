package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TlabExpandConfigItem {

    @SerializedName("all_thread_expand_size")
    public int allThreadtlabExpandSize;

    @SerializedName("memory_threshold_lower")
    public float memoryThresholdLower;

    @SerializedName("memory_threshold_upper")
    public float memoryThresholdUpper;

    @SerializedName("thread_expand_size_array")
    public Integer[] threadExpandSizes;

    @SerializedName("thread_name_array")
    public String[] threadNames;

    public final TlabExpandConfigItem copy(float f, float f2, Integer[] numArr, String[] strArr, int i) {
        return new TlabExpandConfigItem(f, f2, numArr, strArr, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TlabExpandConfigItem)) {
            return false;
        }
        TlabExpandConfigItem tlabExpandConfigItem = (TlabExpandConfigItem) obj;
        return Float.compare(this.memoryThresholdLower, tlabExpandConfigItem.memoryThresholdLower) == 0 && Float.compare(this.memoryThresholdUpper, tlabExpandConfigItem.memoryThresholdUpper) == 0 && Intrinsics.areEqual(this.threadExpandSizes, tlabExpandConfigItem.threadExpandSizes) && Intrinsics.areEqual(this.threadNames, tlabExpandConfigItem.threadNames) && this.allThreadtlabExpandSize == tlabExpandConfigItem.allThreadtlabExpandSize;
    }

    public int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.memoryThresholdLower) * 31) + Float.floatToIntBits(this.memoryThresholdUpper)) * 31;
        Integer[] numArr = this.threadExpandSizes;
        int iHashCode = (iFloatToIntBits + (numArr == null ? 0 : Arrays.hashCode(numArr))) * 31;
        String[] strArr = this.threadNames;
        return ((iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31) + this.allThreadtlabExpandSize;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TlabExpandConfigItem(memoryThresholdLower=");
        sb.append(this.memoryThresholdLower);
        sb.append(", memoryThresholdUpper=");
        sb.append(this.memoryThresholdUpper);
        sb.append(", threadExpandSizes=");
        sb.append(Arrays.toString(this.threadExpandSizes));
        sb.append(", threadNames=");
        sb.append(Arrays.toString(this.threadNames));
        sb.append(", allThreadtlabExpandSize=");
        sb.append(this.allThreadtlabExpandSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAllThreadtlabExpandSize() {
        return this.allThreadtlabExpandSize;
    }

    public final float getMemoryThresholdLower() {
        return this.memoryThresholdLower;
    }

    public final float getMemoryThresholdUpper() {
        return this.memoryThresholdUpper;
    }

    public final Integer[] getThreadExpandSizes() {
        return this.threadExpandSizes;
    }

    public final String[] getThreadNames() {
        return this.threadNames;
    }

    public TlabExpandConfigItem() {
        this(-1.0f, -1.0f, null, null, 0);
    }

    public final void setAllThreadtlabExpandSize(int i) {
        this.allThreadtlabExpandSize = i;
    }

    public final void setMemoryThresholdLower(float f) {
        this.memoryThresholdLower = f;
    }

    public final void setMemoryThresholdUpper(float f) {
        this.memoryThresholdUpper = f;
    }

    public final void setThreadExpandSizes(Integer[] numArr) {
        this.threadExpandSizes = numArr;
    }

    public final void setThreadNames(String[] strArr) {
        this.threadNames = strArr;
    }

    public TlabExpandConfigItem(float f, float f2, Integer[] numArr, String[] strArr, int i) {
        this.memoryThresholdLower = f;
        this.memoryThresholdUpper = f2;
        this.threadExpandSizes = numArr;
        this.threadNames = strArr;
        this.allThreadtlabExpandSize = i;
    }
}
