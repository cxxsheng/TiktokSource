package com.ss.cast.command.bean.impl.response;

import com.ss.cast.command.bean.api.BaseCmdResponse;
import com.ss.cast.command.bean.impl.cmd.GetVolumeCmd;

/* loaded from: classes43.dex */
public class GetVolumeResponse extends BaseCmdResponse<GetVolumeCmd> {
    public GetVolumeResponse(String str, int i, String str2, int i2) {
        super(str, i, str2);
        this.body = new GetVolumeCmd(i2);
    }
}
