package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.PlayDramaIdCmd;

/* loaded from: classes43.dex */
public class PlayDramaIdRequest extends BaseCmd<PlayDramaIdCmd> {
    public PlayDramaIdRequest(String str, String str2, String str3) {
        super(str);
        this.body = new PlayDramaIdCmd(str2, str3);
    }
}
