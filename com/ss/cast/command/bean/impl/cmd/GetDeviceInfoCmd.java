package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.SourceDeviceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class GetDeviceInfoCmd extends Cmd {
    public final SourceDeviceInfo deviceInfo;

    public SourceDeviceInfo getDeviceInfo() {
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

    public GetDeviceInfoCmd(SourceDeviceInfo sourceDeviceInfo) {
        super("GetDeviceInfo");
        this.deviceInfo = sourceDeviceInfo;
    }
}
