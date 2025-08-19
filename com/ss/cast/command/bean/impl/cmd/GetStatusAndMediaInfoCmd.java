package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.StatusInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class GetStatusAndMediaInfoCmd extends Cmd {
    public MediaInfo mediaInfo;
    public StatusInfo statusInfo;

    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    @Override // com.ss.cast.command.bean.api.Cmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='GetStatusAndMediaInfo', mediaInfo=");
        sb.append(this.mediaInfo);
        sb.append(", statusInfo=");
        sb.append(this.statusInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public GetStatusAndMediaInfoCmd(StatusInfo statusInfo, MediaInfo mediaInfo) {
        super("GetStatusAndMediaInfo");
        this.statusInfo = statusInfo;
        this.mediaInfo = mediaInfo;
    }
}
