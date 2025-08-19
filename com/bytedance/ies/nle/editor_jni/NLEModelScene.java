package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEModelScene {
    NLEModel_NORMAL(-1),
    NLEModel_VideoTemplate(0),
    NLEModel_ImageTemplate(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEModelScene swigToEnum(int i) {
        NLEModelScene[] nLEModelSceneArr = (NLEModelScene[]) NLEModelScene.class.getEnumConstants();
        if (i < nLEModelSceneArr.length && i >= 0) {
            NLEModelScene nLEModelScene = nLEModelSceneArr[i];
            if (nLEModelScene.swigValue == i) {
                return nLEModelScene;
            }
        }
        for (NLEModelScene nLEModelScene2 : nLEModelSceneArr) {
            if (nLEModelScene2.swigValue == i) {
                return nLEModelScene2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEModelScene.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEModelScene() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEModelScene(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEModelScene(NLEModelScene nLEModelScene) {
        int i = nLEModelScene.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
