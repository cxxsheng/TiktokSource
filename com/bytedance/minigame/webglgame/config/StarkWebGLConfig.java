package com.bytedance.minigame.webglgame.config;

import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes4.dex */
public final class StarkWebGLConfig implements Serializable {

    @SerializedName("enableArm32")
    public Boolean enableArm32;

    @SerializedName("enableSetupEngine")
    public Boolean enableSetupEngine;

    @SerializedName("engine")
    public String engine;

    @SerializedName("entry")
    public String entry;

    @SerializedName("godotJsCore")
    public StarkWebGLFileInfo godotJsCore;

    @SerializedName("jsCore")
    public StarkWebGLFileInfo jsCore;

    @SerializedName("newJsCore")
    public StarkWebGLFileInfo newJsCore;

    public final Boolean getEnableArm32() {
        return this.enableArm32;
    }

    public final Boolean getEnableSetupEngine() {
        return this.enableSetupEngine;
    }

    public final String getEngine() {
        return this.engine;
    }

    public final String getEntry() {
        return this.entry;
    }

    public final StarkWebGLFileInfo getGodotJsCore() {
        return this.godotJsCore;
    }

    public final StarkWebGLFileInfo getJsCore() {
        return this.jsCore;
    }

    public final StarkWebGLFileInfo getNewJsCore() {
        return this.newJsCore;
    }

    public final void setEnableArm32(Boolean bool) {
        this.enableArm32 = bool;
    }

    public final void setEnableSetupEngine(Boolean bool) {
        this.enableSetupEngine = bool;
    }

    public final void setEngine(String str) {
        this.engine = str;
    }

    public final void setEntry(String str) {
        this.entry = str;
    }

    public final void setGodotJsCore(StarkWebGLFileInfo starkWebGLFileInfo) {
        this.godotJsCore = starkWebGLFileInfo;
    }

    public final void setJsCore(StarkWebGLFileInfo starkWebGLFileInfo) {
        this.jsCore = starkWebGLFileInfo;
    }

    public final void setNewJsCore(StarkWebGLFileInfo starkWebGLFileInfo) {
        this.newJsCore = starkWebGLFileInfo;
    }
}
