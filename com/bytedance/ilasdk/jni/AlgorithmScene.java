package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum AlgorithmScene {
    AutoCut,
    AlbumScanner,
    MobileAutoCutV1,
    MobileAutoCutV2,
    Clip128;

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static AlgorithmScene swigToEnum(int i) {
        AlgorithmScene[] algorithmSceneArr = (AlgorithmScene[]) AlgorithmScene.class.getEnumConstants();
        if (i < algorithmSceneArr.length && i >= 0) {
            AlgorithmScene algorithmScene = algorithmSceneArr[i];
            if (algorithmScene.swigValue == i) {
                return algorithmScene;
            }
        }
        for (AlgorithmScene algorithmScene2 : algorithmSceneArr) {
            if (algorithmScene2.swigValue == i) {
                return algorithmScene2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(AlgorithmScene.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    AlgorithmScene() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    AlgorithmScene(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    AlgorithmScene(AlgorithmScene algorithmScene) {
        int i = algorithmScene.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
