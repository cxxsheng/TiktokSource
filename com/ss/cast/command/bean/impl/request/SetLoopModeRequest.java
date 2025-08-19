package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.LoopModeCmd;

/* loaded from: classes43.dex */
public class SetLoopModeRequest extends BaseCmd<LoopModeCmd> {
    public SetLoopModeRequest(String str, int i, int i2) {
        super(str);
        this.body = new LoopModeCmd(i, i2);
    }
}
