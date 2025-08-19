package com.bytedance.creationkit.jni;

import X.C782330Ufk;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NPRecommendScene {
    MIX(0),
    EFFECT(1),
    ONECLICKFILMING(2),
    XINGTU(3),
    AUTOCUT(4);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPRecommendScene swigToEnum(int i) {
        NPRecommendScene[] nPRecommendSceneArr = (NPRecommendScene[]) NPRecommendScene.class.getEnumConstants();
        if (i < nPRecommendSceneArr.length && i >= 0) {
            NPRecommendScene nPRecommendScene = nPRecommendSceneArr[i];
            if (nPRecommendScene.swigValue == i) {
                return nPRecommendScene;
            }
        }
        for (NPRecommendScene nPRecommendScene2 : nPRecommendSceneArr) {
            if (nPRecommendScene2.swigValue == i) {
                return nPRecommendScene2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPRecommendScene.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPRecommendScene() {
        int i = C782330Ufk.LIZ;
        C782330Ufk.LIZ = i + 1;
        this.swigValue = i;
    }

    NPRecommendScene(NPRecommendScene nPRecommendScene) {
        int i = nPRecommendScene.swigValue;
        this.swigValue = i;
        C782330Ufk.LIZ = i + 1;
    }

    NPRecommendScene(int i) {
        this.swigValue = i;
        C782330Ufk.LIZ = i + 1;
    }
}
