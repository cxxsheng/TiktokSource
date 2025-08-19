package com.bytedance.ug.sdk.luckydog.api.ab;

/* loaded from: classes37.dex */
public @interface ABService {
    ABServiceEffectTime effectTime() default ABServiceEffectTime.ColdLaunch;

    ABServiceType serviceType();
}
