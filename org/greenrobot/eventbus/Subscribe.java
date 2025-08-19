package org.greenrobot.eventbus;

/* loaded from: classes46.dex */
public @interface Subscribe {
    int priority() default 0;

    boolean sticky() default false;

    ThreadMode threadMode() default ThreadMode.POSTING;
}
