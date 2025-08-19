package com.bytedance.ug.sdk.luckydog.api.ab;

/* loaded from: classes37.dex */
public @interface ABScheme {
    boolean isDefault() default false;

    ABSchemeType schemeType();
}
