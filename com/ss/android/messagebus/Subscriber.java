package com.ss.android.messagebus;

/* loaded from: classes3.dex */
public @interface Subscriber {
    ThreadMode mode() default ThreadMode.UI;

    String tag() default "default_tag";
}
