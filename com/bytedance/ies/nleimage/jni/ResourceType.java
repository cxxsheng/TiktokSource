package com.bytedance.ies.nleimage.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum ResourceType {
    kResourceTypeFile(0),
    kResourceTypeLoki(1),
    kResourceTypeYiKai(2),
    kResourceTypePlay(3),
    kResourceTypeFont(4),
    kResourceTypeImageGraffiti(5),
    kResourceTypePlaceholder(6),
    kResourceTypeEmbedded(7),
    kResourceTypeCutout(8),
    kResourceTypeAlgorithm(9);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static ResourceType swigToEnum(int i) {
        ResourceType[] resourceTypeArr = (ResourceType[]) ResourceType.class.getEnumConstants();
        if (i < resourceTypeArr.length && i >= 0) {
            ResourceType resourceType = resourceTypeArr[i];
            if (resourceType.swigValue == i) {
                return resourceType;
            }
        }
        for (ResourceType resourceType2 : resourceTypeArr) {
            if (resourceType2.swigValue == i) {
                return resourceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ResourceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ResourceType(int i) {
        this.swigValue = i;
    }
}
