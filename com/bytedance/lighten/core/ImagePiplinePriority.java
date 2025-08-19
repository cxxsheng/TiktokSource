package com.bytedance.lighten.core;

/* loaded from: classes32.dex */
public enum ImagePiplinePriority {
    LOW,
    MEDIUM,
    HIGH,
    IMMEDIATE;

    public static ImagePiplinePriority convertToPriority(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return MEDIUM;
                    }
                    return IMMEDIATE;
                }
                return HIGH;
            }
            return MEDIUM;
        }
        return LOW;
    }

    public static ImagePiplinePriority getHigherPriority(ImagePiplinePriority imagePiplinePriority, ImagePiplinePriority imagePiplinePriority2) {
        if (imagePiplinePriority == null) {
            return imagePiplinePriority2;
        }
        if (imagePiplinePriority2 == null || imagePiplinePriority.ordinal() > imagePiplinePriority2.ordinal()) {
            return imagePiplinePriority;
        }
        return imagePiplinePriority2;
    }
}
