package com.bytedance.ott.sourceui.api.plugin.loader;

import com.bytedance.ott.cast.entity.play.PlayState;

/* loaded from: classes44.dex */
public @interface DefaultValueWith {
    boolean boolValue() default false;

    double doubleValue() default 0.0d;

    float floatValue() default 0.0f;

    int intValue() default 0;

    String jsonObjectValue() default "";

    long longValue() default 0;

    PlayState playStateValue() default PlayState.UNKNOWN;

    String stringValue() default "";
}
