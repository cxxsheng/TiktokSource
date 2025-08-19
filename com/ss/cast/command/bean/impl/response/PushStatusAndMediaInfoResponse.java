package com.ss.cast.command.bean.impl.response;

import com.ss.cast.command.bean.api.BaseCmdResponse;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class PushStatusAndMediaInfoResponse extends BaseCmdResponse<Cmd> {
    /* JADX WARN: Type inference failed for: r1v0, types: [T extends com.ss.cast.command.bean.api.Cmd, com.ss.cast.command.bean.api.Cmd] */
    public PushStatusAndMediaInfoResponse(String str, int i, String str2) {
        super(str, i, str2);
        this.body = new Cmd("PushStatusAndMediaInfo");
    }
}
