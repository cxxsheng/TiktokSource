package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.MediaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class GetMediaInfoCmd extends Cmd {
    public MediaInfo mediaInfo;

    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    @Override // com.ss.cast.command.bean.api.Cmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='GetMediaInfo', mediaInfo=");
        sb.append(this.mediaInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public GetMediaInfoCmd(MediaInfo mediaInfo) {
        super("GetMediaInfo");
        this.mediaInfo = mediaInfo;
    }
}
