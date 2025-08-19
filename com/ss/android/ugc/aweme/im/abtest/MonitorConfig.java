package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class MonitorConfig implements Serializable {

    @SerializedName("enable")
    public int enable = 63;

    @SerializedName("im_msg_state")
    public ImMsgStateConfig imMsgStateConfig = new ImMsgStateConfig();

    @SerializedName("im_net_state")
    public ImNetStateConfig imNetStateConfig = new ImNetStateConfig();

    @SerializedName("anr_exception")
    public AnrExceptionConfig anrExceptionConfig = new AnrExceptionConfig();

    @SerializedName("im_fps")
    public IMFpsConfig imFpsConfig = new IMFpsConfig();

    @SerializedName("cpu_monitor")
    public IMCpuConfig imCpuConfig = new IMCpuConfig();

    public final AnrExceptionConfig getAnrExceptionConfig() {
        return this.anrExceptionConfig;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final IMCpuConfig getImCpuConfig() {
        return this.imCpuConfig;
    }

    public final IMFpsConfig getImFpsConfig() {
        return this.imFpsConfig;
    }

    public final ImMsgStateConfig getImMsgStateConfig() {
        return this.imMsgStateConfig;
    }

    public final ImNetStateConfig getImNetStateConfig() {
        return this.imNetStateConfig;
    }

    public final void setAnrExceptionConfig(AnrExceptionConfig anrExceptionConfig) {
        this.anrExceptionConfig = anrExceptionConfig;
    }

    public final void setEnable(int i) {
        this.enable = i;
    }

    public final void setImCpuConfig(IMCpuConfig iMCpuConfig) {
        this.imCpuConfig = iMCpuConfig;
    }

    public final void setImFpsConfig(IMFpsConfig iMFpsConfig) {
        this.imFpsConfig = iMFpsConfig;
    }

    public final void setImMsgStateConfig(ImMsgStateConfig imMsgStateConfig) {
        this.imMsgStateConfig = imMsgStateConfig;
    }

    public final void setImNetStateConfig(ImNetStateConfig imNetStateConfig) {
        this.imNetStateConfig = imNetStateConfig;
    }
}
