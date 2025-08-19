package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum ITMScanState {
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

    public static ITMScanState swigToEnum(int i) {
        ITMScanState[] iTMScanStateArr = (ITMScanState[]) ITMScanState.class.getEnumConstants();
        if (i < iTMScanStateArr.length && i >= 0) {
            ITMScanState iTMScanState = iTMScanStateArr[i];
            if (iTMScanState.swigValue == i) {
                return iTMScanState;
            }
        }
        for (ITMScanState iTMScanState2 : iTMScanStateArr) {
            if (iTMScanState2.swigValue == i) {
                return iTMScanState2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ITMScanState.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ITMScanState() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ITMScanState(ITMScanState iTMScanState) {
        int i = iTMScanState.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ITMScanState(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
