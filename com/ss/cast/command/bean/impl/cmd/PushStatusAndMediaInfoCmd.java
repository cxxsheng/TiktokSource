package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.StatusInfo;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class PushStatusAndMediaInfoCmd extends Cmd {
    public MediaInfo mediaInfo;
    public StatusInfo statusInfo;

    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public PushStatusAndMediaInfoCmd(StatusInfo statusInfo, MediaInfo mediaInfo) {
        super("PushStatusAndMediaInfo");
        this.mediaInfo = mediaInfo;
        this.statusInfo = statusInfo;
    }
}
