package com.ss.cast.command.bean.impl.request;

import com.byted.cast.common.bean.StatusInfo;
import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.PushStatusInfoCmd;

/* loaded from: classes43.dex */
public class PushStatusInfoRequest extends BaseCmd<PushStatusInfoCmd> {
    public PushStatusInfoRequest(String str, StatusInfo statusInfo) {
        super(str);
        this.body = new PushStatusInfoCmd(statusInfo);
    }
}
