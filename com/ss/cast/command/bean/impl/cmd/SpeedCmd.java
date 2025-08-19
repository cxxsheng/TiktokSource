package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class SpeedCmd extends Cmd {
    public float speed;

    public SpeedCmd(float f) {
        super("SetSpeed");
        this.speed = f;
    }
}
