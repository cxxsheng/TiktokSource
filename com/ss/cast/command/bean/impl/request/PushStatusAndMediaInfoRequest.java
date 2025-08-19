package com.ss.cast.command.bean.impl.request;

import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.StatusInfo;
import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.PushStatusAndMediaInfoCmd;

/* loaded from: classes43.dex */
public class PushStatusAndMediaInfoRequest extends BaseCmd<PushStatusAndMediaInfoCmd> {
    public PushStatusAndMediaInfoRequest(String str, StatusInfo statusInfo, MediaInfo mediaInfo) {
        super(str);
        this.body = new PushStatusAndMediaInfoCmd(statusInfo, mediaInfo);
    }
}
