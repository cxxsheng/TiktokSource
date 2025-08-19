package com.bytedance.push.settings.annotation;

import com.bytedance.push.settings.Migration;

/* loaded from: classes3.dex */
public @interface Settings {
    Class<? extends Migration>[] migrations() default {};

    String storageKey();

    boolean supportMultiProcess() default false;
}
