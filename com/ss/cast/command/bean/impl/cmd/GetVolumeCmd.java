package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class GetVolumeCmd extends Cmd {
    public int volume;

    public int getVolume() {
        return this.volume;
    }

    public void setVolume(int i) {
        this.volume = i;
    }

    public GetVolumeCmd(int i) {
        super("GetVolume");
        this.volume = i;
    }
}
