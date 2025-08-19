package com.bytedance.ruler.baseecom.interfaces;

import java.util.List;

/* loaded from: classes21.dex */
public abstract class Func {
    public final String LIZ;

    public abstract Object execute(IExprContext iExprContext, List<? extends Object> list);

    public final String getSymbol() {
        return this.LIZ;
    }

    public Func(String str) {
        this.LIZ = str;
    }
}
