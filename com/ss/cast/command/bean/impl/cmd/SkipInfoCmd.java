package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class SkipInfoCmd extends Cmd {
    public int skip;

    public int getSkip() {
        return this.skip;
    }

    public void setSkip(int i) {
        this.skip = i;
    }

    public SkipInfoCmd(int i) {
        super("SetSkipInfo");
        this.skip = i;
    }
}
