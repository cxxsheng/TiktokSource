package com.bytedance.ies.nleimage.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum ResourceSpace {
    kResourceSpaceRetouch(0),
    kResourceSpaceD(1),
    kResourceSpaceT(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static ResourceSpace swigToEnum(int i) {
        ResourceSpace[] resourceSpaceArr = (ResourceSpace[]) ResourceSpace.class.getEnumConstants();
        if (i < resourceSpaceArr.length && i >= 0) {
            ResourceSpace resourceSpace = resourceSpaceArr[i];
            if (resourceSpace.swigValue == i) {
                return resourceSpace;
            }
        }
        for (ResourceSpace resourceSpace2 : resourceSpaceArr) {
            if (resourceSpace2.swigValue == i) {
                return resourceSpace2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ResourceSpace.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ResourceSpace(int i) {
        this.swigValue = i;
    }
}
