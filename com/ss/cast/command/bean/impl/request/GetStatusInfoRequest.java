package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class GetStatusInfoRequest extends BaseCmd<Cmd> {
    /* JADX WARN: Type inference failed for: r1v0, types: [T extends com.ss.cast.command.bean.api.Cmd, com.ss.cast.command.bean.api.Cmd] */
    public GetStatusInfoRequest(String str) {
        super(str);
        this.body = new Cmd("GetStatusInfo");
    }
}
