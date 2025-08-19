package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.SeekCmd;

/* loaded from: classes43.dex */
public class SeekRequest extends BaseCmd<SeekCmd> {
    public SeekRequest(String str, long j) {
        super(str);
        this.body = new SeekCmd(j);
    }
}
