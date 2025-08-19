package com.bytedance.ies.mediaprocessors.delegates_jni;

import X.C0GNF;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum REQUEST_ACTION {
    SUCCESS(0),
    FAILURE(1),
    CANCEL(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static REQUEST_ACTION swigToEnum(int i) {
        REQUEST_ACTION[] request_actionArr = (REQUEST_ACTION[]) REQUEST_ACTION.class.getEnumConstants();
        if (i < request_actionArr.length && i >= 0) {
            REQUEST_ACTION request_action = request_actionArr[i];
            if (request_action.swigValue == i) {
                return request_action;
            }
        }
        for (REQUEST_ACTION request_action2 : request_actionArr) {
            if (request_action2.swigValue == i) {
                return request_action2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(REQUEST_ACTION.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    REQUEST_ACTION() {
        int i = C0GNF.LIZ;
        C0GNF.LIZ = i + 1;
        this.swigValue = i;
    }

    REQUEST_ACTION(int i) {
        this.swigValue = i;
        C0GNF.LIZ = i + 1;
    }

    REQUEST_ACTION(REQUEST_ACTION request_action) {
        int i = request_action.swigValue;
        this.swigValue = i;
        C0GNF.LIZ = i + 1;
    }
}
