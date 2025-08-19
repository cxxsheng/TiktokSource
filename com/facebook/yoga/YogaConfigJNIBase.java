package com.facebook.yoga;

import X.AbstractC1882400yyZ;

/* loaded from: classes32.dex */
public abstract class YogaConfigJNIBase extends AbstractC1882400yyZ {
    public final long LIZ;

    public YogaConfigJNIBase() {
        this(YogaNative.jni_YGConfigNewJNI());
    }

    public YogaConfigJNIBase(long j) {
        if (j != 0) {
            this.LIZ = j;
            return;
        }
        throw new IllegalStateException("Failed to allocate native memory");
    }
}
