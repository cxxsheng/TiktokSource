package com.ss.cast.command.bean.impl.response;

import com.byted.cast.common.bean.StatusInfo;
import com.ss.cast.command.bean.api.BaseCmdResponse;
import com.ss.cast.command.bean.impl.cmd.GetStatusInfoCmd;

/* loaded from: classes43.dex */
public class GetStatusInfoResponse extends BaseCmdResponse<GetStatusInfoCmd> {
    public GetStatusInfoResponse(String str, int i, String str2, StatusInfo statusInfo) {
        super(str, i, str2);
        this.body = new GetStatusInfoCmd(statusInfo);
    }
}
