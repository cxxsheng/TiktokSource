package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum RequestAction {
    IDLE(0),
    SUCCESS(1),
    FAILURE(2),
    CANCEL(3);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static RequestAction swigToEnum(int i) {
        RequestAction[] requestActionArr = (RequestAction[]) RequestAction.class.getEnumConstants();
        if (i < requestActionArr.length && i >= 0) {
            RequestAction requestAction = requestActionArr[i];
            if (requestAction.swigValue == i) {
                return requestAction;
            }
        }
        for (RequestAction requestAction2 : requestActionArr) {
            if (requestAction2.swigValue == i) {
                return requestAction2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(RequestAction.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    RequestAction() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    RequestAction(RequestAction requestAction) {
        int i = requestAction.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    RequestAction(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
