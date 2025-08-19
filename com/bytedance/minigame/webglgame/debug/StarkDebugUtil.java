package com.bytedance.minigame.webglgame.debug;

import X.C0JTV;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkDebugUtil {
    public static final StarkDebugUtil INSTANCE = new StarkDebugUtil();

    public final boolean isDebugMode(UnityJsModel webGLModel) {
        StarkWebGLPackage webGLPackage;
        Intrinsics.checkNotNullParameter(webGLModel, "webGLModel");
        if (C0JTV.LIZIZ() || ((webGLPackage = webGLModel.getWebGLPackage()) != null && webGLPackage.getEnableDebug())) {
            return true;
        }
        return false;
    }
}
