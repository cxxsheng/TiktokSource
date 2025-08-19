package com.bytedance.creationkit.jni;

import X.C677340Qan;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum TemplateType {
    Normal(0),
    Image(1);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static TemplateType swigToEnum(int i) {
        TemplateType[] templateTypeArr = (TemplateType[]) TemplateType.class.getEnumConstants();
        if (i < templateTypeArr.length && i >= 0) {
            TemplateType templateType = templateTypeArr[i];
            if (templateType.swigValue == i) {
                return templateType;
            }
        }
        for (TemplateType templateType2 : templateTypeArr) {
            if (templateType2.swigValue == i) {
                return templateType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(TemplateType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    TemplateType() {
        int i = C677340Qan.LIZ;
        C677340Qan.LIZ = i + 1;
        this.swigValue = i;
    }

    TemplateType(int i) {
        this.swigValue = i;
        C677340Qan.LIZ = i + 1;
    }

    TemplateType(TemplateType templateType) {
        int i = templateType.swigValue;
        this.swigValue = i;
        C677340Qan.LIZ = i + 1;
    }
}
