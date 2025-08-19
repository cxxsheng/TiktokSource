package com.ss.android.ugc.aweme.opt.profileinstall.profile;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    public final long mValue;

    public long getValue() {
        return this.mValue;
    }

    public static FileSectionType fromValue(long j) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i = 0; i < fileSectionTypeArrValues.length; i++) {
            if (fileSectionTypeArrValues[i].getValue() == j) {
                return fileSectionTypeArrValues[i];
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported FileSection Type ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    FileSectionType(long j) {
        this.mValue = j;
    }
}
