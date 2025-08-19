package com.bytedance.ruler.base.interfaces;

import java.util.List;

/* loaded from: classes.dex */
public abstract class Func {
    public final String LIZ;

    public abstract Object execute(List<? extends Object> list);

    public final String getSymbol() {
        return this.LIZ;
    }

    public Func(String str) {
        this.LIZ = str;
    }
}
