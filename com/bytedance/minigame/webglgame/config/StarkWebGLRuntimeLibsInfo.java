package com.bytedance.minigame.webglgame.config;

import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class StarkWebGLRuntimeLibsInfo implements Serializable {

    @SerializedName("arm32")
    public List<StarkWebGLFileInfo> arm32LibInfos;

    @SerializedName("arm64")
    public List<StarkWebGLFileInfo> arm64LibInfos;

    @SerializedName("loadLibs")
    public List<StarkLibInfo> loadLibs;

    public final List<StarkWebGLFileInfo> getArm32LibInfos() {
        return this.arm32LibInfos;
    }

    public final List<StarkWebGLFileInfo> getArm64LibInfos() {
        return this.arm64LibInfos;
    }

    public final List<StarkLibInfo> getLoadLibs() {
        return this.loadLibs;
    }

    public final void setArm32LibInfos(List<StarkWebGLFileInfo> list) {
        this.arm32LibInfos = list;
    }

    public final void setArm64LibInfos(List<StarkWebGLFileInfo> list) {
        this.arm64LibInfos = list;
    }

    public final void setLoadLibs(List<StarkLibInfo> list) {
        this.loadLibs = list;
    }
}
