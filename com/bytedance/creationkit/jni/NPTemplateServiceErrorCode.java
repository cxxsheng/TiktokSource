package com.bytedance.creationkit.jni;

import X.C420320GTj;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NPTemplateServiceErrorCode {
    ResourceError(-1000000),
    ApplyError(-2000000),
    GameplayError(-3000001);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPTemplateServiceErrorCode swigToEnum(int i) {
        NPTemplateServiceErrorCode[] nPTemplateServiceErrorCodeArr = (NPTemplateServiceErrorCode[]) NPTemplateServiceErrorCode.class.getEnumConstants();
        if (i < nPTemplateServiceErrorCodeArr.length && i >= 0) {
            NPTemplateServiceErrorCode nPTemplateServiceErrorCode = nPTemplateServiceErrorCodeArr[i];
            if (nPTemplateServiceErrorCode.swigValue == i) {
                return nPTemplateServiceErrorCode;
            }
        }
        for (NPTemplateServiceErrorCode nPTemplateServiceErrorCode2 : nPTemplateServiceErrorCodeArr) {
            if (nPTemplateServiceErrorCode2.swigValue == i) {
                return nPTemplateServiceErrorCode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPTemplateServiceErrorCode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPTemplateServiceErrorCode() {
        int i = C420320GTj.LIZ;
        C420320GTj.LIZ = i + 1;
        this.swigValue = i;
    }

    NPTemplateServiceErrorCode(int i) {
        this.swigValue = i;
        C420320GTj.LIZ = i + 1;
    }

    NPTemplateServiceErrorCode(NPTemplateServiceErrorCode nPTemplateServiceErrorCode) {
        int i = nPTemplateServiceErrorCode.swigValue;
        this.swigValue = i;
        C420320GTj.LIZ = i + 1;
    }
}
