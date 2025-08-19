package com.google.gson.annotations;

/* loaded from: classes21.dex */
public @interface JsonAdapter {
    boolean nullSafe() default true;

    Class<?> value();
}
