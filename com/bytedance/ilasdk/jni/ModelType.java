package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum ModelType {
    kNodeHubC3_300(0),
    kTTLeader(2),
    kTTFaceAttributeAge(3),
    kTTFaceAttributeExp(4),
    kTTFaceAttributeExtra(5),
    kTTFaceExtra(6),
    kTTFace(7),
    kTTFaceVerify(8),
    kTTPornClassifier(9),
    kTTSim(10),
    kTTAfterEffect(11),
    kNodeHubClip128(12),
    kTTC1Small(15),
    kVidaAES(16),
    kNodeHubC3_300Ext(17),
    kSkeleton(18),
    kNodeHubClip12830M(19),
    kNodeHubC1500(20);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ModelType swigToEnum(int i) {
        ModelType[] modelTypeArr = (ModelType[]) ModelType.class.getEnumConstants();
        if (i < modelTypeArr.length && i >= 0) {
            ModelType modelType = modelTypeArr[i];
            if (modelType.swigValue == i) {
                return modelType;
            }
        }
        for (ModelType modelType2 : modelTypeArr) {
            if (modelType2.swigValue == i) {
                return modelType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ModelType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ModelType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ModelType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ModelType(ModelType modelType) {
        int i = modelType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
