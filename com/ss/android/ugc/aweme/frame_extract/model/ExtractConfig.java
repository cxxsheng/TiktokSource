package com.ss.android.ugc.aweme.frame_extract.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ExtractConfig {
    public final boolean customExtractStrategy;
    public final int sizeMode;
    public final int startOffset;
    public final int targetSize;
    public final int timeInterval;
    public final List<Integer> timeList;
    public final int timeMode;

    public final ExtractConfig copy(boolean z, int i, List<Integer> list, int i2, int i3, int i4, int i5) {
        return new ExtractConfig(z, i, list, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtractConfig)) {
            return false;
        }
        ExtractConfig extractConfig = (ExtractConfig) obj;
        return this.customExtractStrategy == extractConfig.customExtractStrategy && this.timeMode == extractConfig.timeMode && Intrinsics.areEqual(this.timeList, extractConfig.timeList) && this.startOffset == extractConfig.startOffset && this.timeInterval == extractConfig.timeInterval && this.sizeMode == extractConfig.sizeMode && this.targetSize == extractConfig.targetSize;
    }

    public int hashCode() {
        int i = (((this.customExtractStrategy ? 1231 : 1237) * 31) + this.timeMode) * 31;
        List<Integer> list = this.timeList;
        return ((((((((i + (list == null ? 0 : list.hashCode())) * 31) + this.startOffset) * 31) + this.timeInterval) * 31) + this.sizeMode) * 31) + this.targetSize;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtractConfig(customExtractStrategy=");
        sb.append(this.customExtractStrategy);
        sb.append(", timeMode=");
        sb.append(this.timeMode);
        sb.append(", timeList=");
        sb.append(this.timeList);
        sb.append(", startOffset=");
        sb.append(this.startOffset);
        sb.append(", timeInterval=");
        sb.append(this.timeInterval);
        sb.append(", sizeMode=");
        sb.append(this.sizeMode);
        sb.append(", targetSize=");
        sb.append(this.targetSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCustomExtractStrategy() {
        return this.customExtractStrategy;
    }

    public final int getSizeMode() {
        return this.sizeMode;
    }

    public final int getStartOffset() {
        return this.startOffset;
    }

    public final int getTargetSize() {
        return this.targetSize;
    }

    public final int getTimeInterval() {
        return this.timeInterval;
    }

    public final List<Integer> getTimeList() {
        return this.timeList;
    }

    public final int getTimeMode() {
        return this.timeMode;
    }

    public ExtractConfig() {
        this(false, 0, null, 0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 256);
    }

    public ExtractConfig(boolean z, int i, List<Integer> list, int i2, int i3, int i4, int i5) {
        this.customExtractStrategy = z;
        this.timeMode = i;
        this.timeList = list;
        this.startOffset = i2;
        this.timeInterval = i3;
        this.sizeMode = i4;
        this.targetSize = i5;
    }
}
