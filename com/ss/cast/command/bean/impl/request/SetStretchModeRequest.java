package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.StretchModeCmd;

/* loaded from: classes43.dex */
public class SetStretchModeRequest extends BaseCmd<StretchModeCmd> {
    public SetStretchModeRequest(String str, int i) {
        super(str);
        this.body = new StretchModeCmd(i);
    }
}
