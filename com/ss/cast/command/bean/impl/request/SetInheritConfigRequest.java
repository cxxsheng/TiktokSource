package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.SetInheritConfigCmd;

/* loaded from: classes43.dex */
public class SetInheritConfigRequest extends BaseCmd<SetInheritConfigCmd> {
    public SetInheritConfigRequest(String str, int i) {
        super(str);
        this.body = new SetInheritConfigCmd(i);
    }
}
