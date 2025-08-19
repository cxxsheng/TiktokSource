package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum ScanState {
    kInit(0),
    kRuning(1),
    kPause(2),
    kStop(3);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ScanState swigToEnum(int i) {
        ScanState[] scanStateArr = (ScanState[]) ScanState.class.getEnumConstants();
        if (i < scanStateArr.length && i >= 0) {
            ScanState scanState = scanStateArr[i];
            if (scanState.swigValue == i) {
                return scanState;
            }
        }
        for (ScanState scanState2 : scanStateArr) {
            if (scanState2.swigValue == i) {
                return scanState2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ScanState.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ScanState() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ScanState(ScanState scanState) {
        int i = scanState.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ScanState(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
