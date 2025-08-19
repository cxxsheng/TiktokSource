package com.ss.ugc.android.davinciresource.jni;

import X.C1756860vi5;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum HttpMethod {
    kUnknown(0),
    kGet,
    kPost;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static HttpMethod swigToEnum(int i) {
        HttpMethod[] httpMethodArr = (HttpMethod[]) HttpMethod.class.getEnumConstants();
        if (i < httpMethodArr.length && i >= 0) {
            HttpMethod httpMethod = httpMethodArr[i];
            if (httpMethod.swigValue == i) {
                return httpMethod;
            }
        }
        for (HttpMethod httpMethod2 : httpMethodArr) {
            if (httpMethod2.swigValue == i) {
                return httpMethod2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(HttpMethod.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    HttpMethod() {
        int i = C1756860vi5.LIZ;
        C1756860vi5.LIZ = i + 1;
        this.swigValue = i;
    }

    HttpMethod(HttpMethod httpMethod) {
        int i = httpMethod.swigValue;
        this.swigValue = i;
        C1756860vi5.LIZ = i + 1;
    }

    HttpMethod(int i) {
        this.swigValue = i;
        C1756860vi5.LIZ = i + 1;
    }
}
