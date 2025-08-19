package com.lynx.tasm.behavior;

/* loaded from: classes46.dex */
public @interface LynxProp {
    String customType() default "__default_type__";

    boolean defaultBoolean() default false;

    double defaultDouble() default 0.0d;

    float defaultFloat() default 0.0f;

    int defaultInt() default 0;

    String name();
}
