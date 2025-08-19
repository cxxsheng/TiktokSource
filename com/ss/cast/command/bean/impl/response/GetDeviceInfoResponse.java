package com.ss.cast.command.bean.impl.response;

import com.byted.cast.common.bean.SinkDeviceInfo;
import com.ss.cast.command.bean.api.BaseCmdResponse;
import com.ss.cast.command.bean.impl.cmd.SinkDeviceInfoCmd;

/* loaded from: classes43.dex */
public class GetDeviceInfoResponse extends BaseCmdResponse<SinkDeviceInfoCmd> {
    public GetDeviceInfoResponse(String str, int i, String str2, SinkDeviceInfo sinkDeviceInfo) {
        super(str, i, str2);
        this.body = new SinkDeviceInfoCmd(sinkDeviceInfo);
    }
}
