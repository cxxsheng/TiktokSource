package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.SinkDeviceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class SinkDeviceInfoCmd extends Cmd {
    public SinkDeviceInfo deviceInfo;

    public SinkDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @Override // com.ss.cast.command.bean.api.Cmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='GetDeviceInfo', deviceInfo=");
        sb.append(this.deviceInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDeviceInfo(SinkDeviceInfo sinkDeviceInfo) {
        this.deviceInfo = sinkDeviceInfo;
    }

    public SinkDeviceInfoCmd(SinkDeviceInfo sinkDeviceInfo) {
        super("GetDeviceInfo");
        this.deviceInfo = sinkDeviceInfo;
    }
}
