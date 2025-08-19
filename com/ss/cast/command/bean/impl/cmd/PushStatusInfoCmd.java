package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.StatusInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class PushStatusInfoCmd extends Cmd {
    public StatusInfo statusInfo;

    public StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    @Override // com.ss.cast.command.bean.api.Cmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='PushStatusInfo', statusInfo=");
        sb.append(this.statusInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setStatusInfo(StatusInfo statusInfo) {
        this.statusInfo = statusInfo;
    }

    public PushStatusInfoCmd(StatusInfo statusInfo) {
        super("PushStatusInfo");
        this.statusInfo = statusInfo;
    }
}
