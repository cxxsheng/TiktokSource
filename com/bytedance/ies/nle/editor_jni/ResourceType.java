package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum ResourceType {
    PREFAB(1),
    STICKER(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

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

    ResourceType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    ResourceType(ResourceType resourceType) {
        int i = resourceType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    ResourceType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
