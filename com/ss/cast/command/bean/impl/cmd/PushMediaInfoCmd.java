package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.MediaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class PushMediaInfoCmd extends Cmd {

    @SerializedName("mediaInfo")
    public MediaInfo mediaInfo;

    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    @Override // com.ss.cast.command.bean.api.Cmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='PushMediaInfo', mediaInfo=");
        sb.append(this.mediaInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setMediaInfo(MediaInfo mediaInfo) {
        this.mediaInfo = mediaInfo;
    }

    public PushMediaInfoCmd(MediaInfo mediaInfo) {
        super("PushMediaInfo");
        this.mediaInfo = mediaInfo;
    }
}
