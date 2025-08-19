package com.bytedance.express.command;

/* loaded from: classes.dex */
public final class Instruction {
    public final int i;
    public Object v;

    public final int getI() {
        return this.i;
    }

    public final Object getV() {
        return this.v;
    }

    public final void setV(Object obj) {
        this.v = obj;
    }

    public Instruction(int i, Object obj) {
        this.i = i;
        this.v = obj;
    }
}
