package com.squareup.wire;

/* loaded from: classes21.dex */
public @interface WireFieldNoEnum {
    String adapter();

    String keyAdapter() default "";

    int label() default 1;

    boolean redacted() default false;

    int tag();
}
