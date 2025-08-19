package com.bytedance.minigame.webglgame.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityJsModel {
    public StarkWebGLPackage webGLPackage;
    public String index = "";
    public boolean webglEnv = true;
    public String nativeApkPath = "";

    public final String getIndex() {
        return this.index;
    }

    public final String getNativeApkPath() {
        return this.nativeApkPath;
    }

    public final StarkWebGLPackage getWebGLPackage() {
        return this.webGLPackage;
    }

    public final boolean getWebglEnv() {
        return this.webglEnv;
    }

    public final void setNativeApkPath(String str) {
        this.nativeApkPath = str;
    }

    public final void setWebGLPackage(StarkWebGLPackage starkWebGLPackage) {
        this.webGLPackage = starkWebGLPackage;
    }

    public final void setWebglEnv(boolean z) {
        this.webglEnv = z;
    }

    public final void setIndex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.index = str;
    }
}
