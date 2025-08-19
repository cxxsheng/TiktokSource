package com.ss.ugc.android.smartscan.jni;

import X.C713350Rrm;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum REQUEST_TYPE {
    GET(1),
    POST(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static REQUEST_TYPE swigToEnum(int i) {
        REQUEST_TYPE[] request_typeArr = (REQUEST_TYPE[]) REQUEST_TYPE.class.getEnumConstants();
        if (i < request_typeArr.length && i >= 0) {
            REQUEST_TYPE request_type = request_typeArr[i];
            if (request_type.swigValue == i) {
                return request_type;
            }
        }
        for (REQUEST_TYPE request_type2 : request_typeArr) {
            if (request_type2.swigValue == i) {
                return request_type2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(REQUEST_TYPE.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    REQUEST_TYPE() {
        int i = C713350Rrm.LIZ;
        C713350Rrm.LIZ = i + 1;
        this.swigValue = i;
    }

    REQUEST_TYPE(REQUEST_TYPE request_type) {
        int i = request_type.swigValue;
        this.swigValue = i;
        C713350Rrm.LIZ = i + 1;
    }

    REQUEST_TYPE(int i) {
        this.swigValue = i;
        C713350Rrm.LIZ = i + 1;
    }
}
