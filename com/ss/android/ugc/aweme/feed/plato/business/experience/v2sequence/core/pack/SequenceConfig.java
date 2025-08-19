package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceConfig {
    public final boolean crossSession;
    public final SequenceItemConfig itemConfig;
    public final int itemSize;
    public final String key;
    public final int packOrder;
    public final boolean syncLoadData;
    public final TimingConfig timingConfig;

    public final SequenceConfig copy(String key, int i, SequenceItemConfig itemConfig, TimingConfig timingConfig, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
        return new SequenceConfig(key, i, itemConfig, timingConfig, i2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SequenceConfig)) {
            return false;
        }
        SequenceConfig sequenceConfig = (SequenceConfig) obj;
        return Intrinsics.areEqual(this.key, sequenceConfig.key) && this.itemSize == sequenceConfig.itemSize && Intrinsics.areEqual(this.itemConfig, sequenceConfig.itemConfig) && Intrinsics.areEqual(this.timingConfig, sequenceConfig.timingConfig) && this.packOrder == sequenceConfig.packOrder && this.crossSession == sequenceConfig.crossSession && this.syncLoadData == sequenceConfig.syncLoadData;
    }

    public int hashCode() {
        int iHashCode = ((((this.key.hashCode() * 31) + this.itemSize) * 31) + this.itemConfig.hashCode()) * 31;
        TimingConfig timingConfig = this.timingConfig;
        return ((((((iHashCode + (timingConfig == null ? 0 : timingConfig.hashCode())) * 31) + this.packOrder) * 31) + (this.crossSession ? 1231 : 1237)) * 31) + (this.syncLoadData ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceConfig(key=");
        sb.append(this.key);
        sb.append(", itemSize=");
        sb.append(this.itemSize);
        sb.append(", itemConfig=");
        sb.append(this.itemConfig);
        sb.append(", timingConfig=");
        sb.append(this.timingConfig);
        sb.append(", packOrder=");
        sb.append(this.packOrder);
        sb.append(", crossSession=");
        sb.append(this.crossSession);
        sb.append(", syncLoadData=");
        sb.append(this.syncLoadData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCrossSession() {
        return this.crossSession;
    }

    public final SequenceItemConfig getItemConfig() {
        return this.itemConfig;
    }

    public final int getItemSize() {
        return this.itemSize;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getPackOrder() {
        return this.packOrder;
    }

    public final boolean getSyncLoadData() {
        return this.syncLoadData;
    }

    public final TimingConfig getTimingConfig() {
        return this.timingConfig;
    }

    public SequenceConfig(String key, int i, SequenceItemConfig itemConfig, TimingConfig timingConfig, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
        this.key = key;
        this.itemSize = i;
        this.itemConfig = itemConfig;
        this.timingConfig = timingConfig;
        this.packOrder = i2;
        this.crossSession = z;
        this.syncLoadData = z2;
    }
}
