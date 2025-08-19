package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum ScanPriority {
    kScanPriDefault(0),
    kScanPriHeight(1);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ScanPriority swigToEnum(int i) {
        ScanPriority[] scanPriorityArr = (ScanPriority[]) ScanPriority.class.getEnumConstants();
        if (i < scanPriorityArr.length && i >= 0) {
            ScanPriority scanPriority = scanPriorityArr[i];
            if (scanPriority.swigValue == i) {
                return scanPriority;
            }
        }
        for (ScanPriority scanPriority2 : scanPriorityArr) {
            if (scanPriority2.swigValue == i) {
                return scanPriority2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ScanPriority.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ScanPriority() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ScanPriority(ScanPriority scanPriority) {
        int i = scanPriority.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ScanPriority(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
