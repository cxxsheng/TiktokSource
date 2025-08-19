package com.ss.cast.command.bean.impl.request;

import com.byted.cast.common.bean.SourceDeviceInfo;
import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.api.Cmd;
import com.ss.cast.command.bean.impl.cmd.GetDeviceInfoCmd;

/* loaded from: classes43.dex */
public class GetDeviceInfoRequest extends BaseCmd<Cmd> {
    public GetDeviceInfoRequest(String str, SourceDeviceInfo sourceDeviceInfo) {
        super(str);
        this.body = new GetDeviceInfoCmd(sourceDeviceInfo);
    }
}
