package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.SetVolumeCmd;

/* loaded from: classes43.dex */
public class SetVolumeRequest extends BaseCmd<SetVolumeCmd> {
    public SetVolumeRequest(String str, int i) {
        super(str);
        this.body = new SetVolumeCmd(i);
    }
}
