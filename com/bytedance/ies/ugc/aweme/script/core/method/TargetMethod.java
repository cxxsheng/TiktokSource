package com.bytedance.ies.ugc.aweme.script.core.method;

/* loaded from: classes.dex */
public abstract class TargetMethod implements IMethod {
    public final String name;
    public final Object target;

    public String name() {
        return this.name;
    }

    public Object target() {
        return this.target;
    }

    public TargetMethod(String str, Object obj) {
        this.name = str;
        this.target = obj;
    }
}
