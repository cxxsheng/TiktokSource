package com.bytedance.creationkit.jni;

import X.C420290GTg;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NPAIGCTaskError {
    NPAIGCTaskErrorFaceFailed(1000),
    NPAIGCTaskErrorNullMaterial(1001);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPAIGCTaskError swigToEnum(int i) {
        NPAIGCTaskError[] nPAIGCTaskErrorArr = (NPAIGCTaskError[]) NPAIGCTaskError.class.getEnumConstants();
        if (i < nPAIGCTaskErrorArr.length && i >= 0) {
            NPAIGCTaskError nPAIGCTaskError = nPAIGCTaskErrorArr[i];
            if (nPAIGCTaskError.swigValue == i) {
                return nPAIGCTaskError;
            }
        }
        for (NPAIGCTaskError nPAIGCTaskError2 : nPAIGCTaskErrorArr) {
            if (nPAIGCTaskError2.swigValue == i) {
                return nPAIGCTaskError2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPAIGCTaskError.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPAIGCTaskError() {
        int i = C420290GTg.LIZ;
        C420290GTg.LIZ = i + 1;
        this.swigValue = i;
    }

    NPAIGCTaskError(int i) {
        this.swigValue = i;
        C420290GTg.LIZ = i + 1;
    }

    NPAIGCTaskError(NPAIGCTaskError nPAIGCTaskError) {
        int i = nPAIGCTaskError.swigValue;
        this.swigValue = i;
        C420290GTg.LIZ = i + 1;
    }
}
