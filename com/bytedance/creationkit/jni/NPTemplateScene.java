package com.bytedance.creationkit.jni;

import X.C713410Rrs;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NPTemplateScene {
    LV(0),
    CC(1),
    TTUGC(2);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPTemplateScene swigToEnum(int i) {
        NPTemplateScene[] nPTemplateSceneArr = (NPTemplateScene[]) NPTemplateScene.class.getEnumConstants();
        if (i < nPTemplateSceneArr.length && i >= 0) {
            NPTemplateScene nPTemplateScene = nPTemplateSceneArr[i];
            if (nPTemplateScene.swigValue == i) {
                return nPTemplateScene;
            }
        }
        for (NPTemplateScene nPTemplateScene2 : nPTemplateSceneArr) {
            if (nPTemplateScene2.swigValue == i) {
                return nPTemplateScene2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPTemplateScene.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPTemplateScene() {
        int i = C713410Rrs.LIZ;
        C713410Rrs.LIZ = i + 1;
        this.swigValue = i;
    }

    NPTemplateScene(NPTemplateScene nPTemplateScene) {
        int i = nPTemplateScene.swigValue;
        this.swigValue = i;
        C713410Rrs.LIZ = i + 1;
    }

    NPTemplateScene(int i) {
        this.swigValue = i;
        C713410Rrs.LIZ = i + 1;
    }
}
