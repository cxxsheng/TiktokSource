package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum ScanScene {
    ScanSceneAlbum(0),
    ScanSceneAggregate(1),
    ScanSceneBeautify(2),
    ScanScenePicTextTemplate(3),
    ScanScenePastMemory(4),
    ScanScenePreset(5),
    ScanSceneIc2c(6),
    ScanScenePastMemoryAggregate(7);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ScanScene swigToEnum(int i) {
        ScanScene[] scanSceneArr = (ScanScene[]) ScanScene.class.getEnumConstants();
        if (i < scanSceneArr.length && i >= 0) {
            ScanScene scanScene = scanSceneArr[i];
            if (scanScene.swigValue == i) {
                return scanScene;
            }
        }
        for (ScanScene scanScene2 : scanSceneArr) {
            if (scanScene2.swigValue == i) {
                return scanScene2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ScanScene.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ScanScene() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ScanScene(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ScanScene(ScanScene scanScene) {
        int i = scanScene.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
