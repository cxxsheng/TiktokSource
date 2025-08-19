package com.bytedance.minigame.webglgame.config;

import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfoLegacy;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class StarkWebGLRuntimeLibsInfoLegacy implements Serializable {

    @SerializedName("arm32")
    public List<StarkWebGLFileInfoLegacy> arm32LibInfos;

    @SerializedName("arm64")
    public List<StarkWebGLFileInfoLegacy> arm64LibInfos;

    @SerializedName("loadLocalLibs")
    public List<String> loadLocalLibs;

    @SerializedName("loadSystemLibs")
    public List<String> loadSystemLibs;

    public final List<StarkWebGLFileInfoLegacy> getArm32LibInfos() {
        return this.arm32LibInfos;
    }

    public final List<StarkWebGLFileInfoLegacy> getArm64LibInfos() {
        return this.arm64LibInfos;
    }

    public final List<String> getLoadLocalLibs() {
        return this.loadLocalLibs;
    }

    public final List<String> getLoadSystemLibs() {
        return this.loadSystemLibs;
    }

    public final void setArm32LibInfos(List<StarkWebGLFileInfoLegacy> list) {
        this.arm32LibInfos = list;
    }

    public final void setArm64LibInfos(List<StarkWebGLFileInfoLegacy> list) {
        this.arm64LibInfos = list;
    }

    public final void setLoadLocalLibs(List<String> list) {
        this.loadLocalLibs = list;
    }

    public final void setLoadSystemLibs(List<String> list) {
        this.loadSystemLibs = list;
    }
}
