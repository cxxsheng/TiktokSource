package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class StretchModeCmd extends Cmd {
    public int stretch;

    public StretchModeCmd(int i) {
        super("SetStretchMode");
        this.stretch = i;
    }
}
