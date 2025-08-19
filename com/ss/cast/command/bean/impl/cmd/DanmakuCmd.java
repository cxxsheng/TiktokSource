package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.DanmakuBean;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class DanmakuCmd extends Cmd {
    public DanmakuBean danmaku;

    public DanmakuCmd(DanmakuBean danmakuBean) {
        super("SetDanmaku");
        this.danmaku = danmakuBean;
    }
}
