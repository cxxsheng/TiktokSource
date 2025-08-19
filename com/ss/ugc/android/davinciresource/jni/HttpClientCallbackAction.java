package com.ss.ugc.android.davinciresource.jni;

import X.C782260Ufd;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum HttpClientCallbackAction {
    SUCCESS(0),
    RECEIVING_DATA(1),
    CANCELED(2),
    FAIL(3);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static HttpClientCallbackAction swigToEnum(int i) {
        HttpClientCallbackAction[] httpClientCallbackActionArr = (HttpClientCallbackAction[]) HttpClientCallbackAction.class.getEnumConstants();
        if (i < httpClientCallbackActionArr.length && i >= 0) {
            HttpClientCallbackAction httpClientCallbackAction = httpClientCallbackActionArr[i];
            if (httpClientCallbackAction.swigValue == i) {
                return httpClientCallbackAction;
            }
        }
        for (HttpClientCallbackAction httpClientCallbackAction2 : httpClientCallbackActionArr) {
            if (httpClientCallbackAction2.swigValue == i) {
                return httpClientCallbackAction2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(HttpClientCallbackAction.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    HttpClientCallbackAction() {
        int i = C782260Ufd.LIZ;
        C782260Ufd.LIZ = i + 1;
        this.swigValue = i;
    }

    HttpClientCallbackAction(HttpClientCallbackAction httpClientCallbackAction) {
        int i = httpClientCallbackAction.swigValue;
        this.swigValue = i;
        C782260Ufd.LIZ = i + 1;
    }

    HttpClientCallbackAction(int i) {
        this.swigValue = i;
        C782260Ufd.LIZ = i + 1;
    }
}
