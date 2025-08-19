package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class SeekCmd extends Cmd {
    public long position;

    public SeekCmd(long j) {
        super("Seek");
        this.position = j;
    }
}
