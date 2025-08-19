package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum PermissionState {
    Disable(0),
    Enable(1);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static PermissionState swigToEnum(int i) {
        PermissionState[] permissionStateArr = (PermissionState[]) PermissionState.class.getEnumConstants();
        if (i < permissionStateArr.length && i >= 0) {
            PermissionState permissionState = permissionStateArr[i];
            if (permissionState.swigValue == i) {
                return permissionState;
            }
        }
        for (PermissionState permissionState2 : permissionStateArr) {
            if (permissionState2.swigValue == i) {
                return permissionState2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(PermissionState.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    PermissionState() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    PermissionState(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    PermissionState(PermissionState permissionState) {
        int i = permissionState.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
