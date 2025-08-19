package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class SetVolumeCmd extends Cmd {
    public int volume;

    public SetVolumeCmd(int i) {
        super("SetVolume");
        this.volume = i;
    }
}
