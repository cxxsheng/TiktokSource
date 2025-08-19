package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.SpeedCmd;

/* loaded from: classes43.dex */
public class SetSpeedRequest extends BaseCmd<SpeedCmd> {
    public SetSpeedRequest(String str, float f) {
        super(str);
        this.body = new SpeedCmd(f);
    }
}
