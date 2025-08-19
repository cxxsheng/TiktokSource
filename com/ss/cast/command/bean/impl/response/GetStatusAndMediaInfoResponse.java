package com.ss.cast.command.bean.impl.response;

import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.StatusInfo;
import com.ss.cast.command.bean.api.BaseCmdResponse;
import com.ss.cast.command.bean.impl.cmd.GetStatusAndMediaInfoCmd;

/* loaded from: classes43.dex */
public class GetStatusAndMediaInfoResponse extends BaseCmdResponse<GetStatusAndMediaInfoCmd> {
    public GetStatusAndMediaInfoResponse(String str, int i, String str2, StatusInfo statusInfo, MediaInfo mediaInfo) {
        super(str, i, str2);
        this.body = new GetStatusAndMediaInfoCmd(statusInfo, mediaInfo);
    }
}
