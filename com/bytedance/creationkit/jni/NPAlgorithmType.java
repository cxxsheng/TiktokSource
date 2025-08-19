package com.bytedance.creationkit.jni;

import X.C420300GTh;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NPAlgorithmType {
    NPAlgorithmTypeFaceVerifyInfo(0),
    NPAlgorithmTypeFace,
    NPAlgorithmTypeFaceAttribute,
    NPAlgorithmTypePornCls,
    NPAlgorithmTypeAfterEffect,
    NPAlgorithmTypeSceneRecogV3,
    NPAlgorithmTypeSceneRecog,
    NPAlgorithmTypeSimilarity,
    NPAlgorithmTypeRelationRecog,
    NPAlgorithmTypePetMatting,
    NPAlgorithmTypePetDetect,
    NPAlgorithmTypeSaliencySeg,
    NPAlgorithmTypeSkeleton,
    NPAlgorithmTypeMatting,
    NPAlgorithmTypeC3_300,
    NPAlgorithmTypeFaceClusting,
    NPAlgorithmTypeVideoClusting;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPAlgorithmType swigToEnum(int i) {
        NPAlgorithmType[] nPAlgorithmTypeArr = (NPAlgorithmType[]) NPAlgorithmType.class.getEnumConstants();
        if (i < nPAlgorithmTypeArr.length && i >= 0) {
            NPAlgorithmType nPAlgorithmType = nPAlgorithmTypeArr[i];
            if (nPAlgorithmType.swigValue == i) {
                return nPAlgorithmType;
            }
        }
        for (NPAlgorithmType nPAlgorithmType2 : nPAlgorithmTypeArr) {
            if (nPAlgorithmType2.swigValue == i) {
                return nPAlgorithmType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPAlgorithmType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPAlgorithmType() {
        int i = C420300GTh.LIZ;
        C420300GTh.LIZ = i + 1;
        this.swigValue = i;
    }

    NPAlgorithmType(int i) {
        this.swigValue = i;
        C420300GTh.LIZ = i + 1;
    }

    NPAlgorithmType(NPAlgorithmType nPAlgorithmType) {
        int i = nPAlgorithmType.swigValue;
        this.swigValue = i;
        C420300GTh.LIZ = i + 1;
    }
}
