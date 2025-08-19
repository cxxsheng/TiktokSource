package com.bytedance.creationkit.jni;

import X.C424450Gds;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum ResourcePriorityStrategy {
    None(0),
    InsertFrontAndPauseRunning(1),
    InsertFrontAndCancelRunning(2),
    InsertFrontOnly(3);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static ResourcePriorityStrategy swigToEnum(int i) {
        ResourcePriorityStrategy[] resourcePriorityStrategyArr = (ResourcePriorityStrategy[]) ResourcePriorityStrategy.class.getEnumConstants();
        if (i < resourcePriorityStrategyArr.length && i >= 0) {
            ResourcePriorityStrategy resourcePriorityStrategy = resourcePriorityStrategyArr[i];
            if (resourcePriorityStrategy.swigValue == i) {
                return resourcePriorityStrategy;
            }
        }
        for (ResourcePriorityStrategy resourcePriorityStrategy2 : resourcePriorityStrategyArr) {
            if (resourcePriorityStrategy2.swigValue == i) {
                return resourcePriorityStrategy2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ResourcePriorityStrategy.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ResourcePriorityStrategy() {
        int i = C424450Gds.LIZ;
        C424450Gds.LIZ = i + 1;
        this.swigValue = i;
    }

    ResourcePriorityStrategy(int i) {
        this.swigValue = i;
        C424450Gds.LIZ = i + 1;
    }

    ResourcePriorityStrategy(ResourcePriorityStrategy resourcePriorityStrategy) {
        int i = resourcePriorityStrategy.swigValue;
        this.swigValue = i;
        C424450Gds.LIZ = i + 1;
    }
}
