package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class SetInheritConfigCmd extends Cmd {
    public int inheritConfig;

    public SetInheritConfigCmd(int i) {
        super("SetInheritConfig");
        this.inheritConfig = i;
    }
}
