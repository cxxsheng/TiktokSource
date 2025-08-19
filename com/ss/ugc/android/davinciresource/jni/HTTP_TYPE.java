package com.ss.ugc.android.davinciresource.jni;

import X.C1756210vh2;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum HTTP_TYPE {
    HTTP_GET(0),
    HTTP_POST(1);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static HTTP_TYPE swigToEnum(int i) {
        HTTP_TYPE[] http_typeArr = (HTTP_TYPE[]) HTTP_TYPE.class.getEnumConstants();
        if (i < http_typeArr.length && i >= 0) {
            HTTP_TYPE http_type = http_typeArr[i];
            if (http_type.swigValue == i) {
                return http_type;
            }
        }
        for (HTTP_TYPE http_type2 : http_typeArr) {
            if (http_type2.swigValue == i) {
                return http_type2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(HTTP_TYPE.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    HTTP_TYPE() {
        int i = C1756210vh2.LIZ;
        C1756210vh2.LIZ = i + 1;
        this.swigValue = i;
    }

    HTTP_TYPE(HTTP_TYPE http_type) {
        int i = http_type.swigValue;
        this.swigValue = i;
        C1756210vh2.LIZ = i + 1;
    }

    HTTP_TYPE(int i) {
        this.swigValue = i;
        C1756210vh2.LIZ = i + 1;
    }
}
