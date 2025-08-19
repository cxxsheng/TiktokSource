package com.bytedance.helios.binder;

import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class HideApiCallSwitch {
    public static final HideApiCallSwitch INSTANCE = new HideApiCallSwitch();
    public static boolean skipHiddenApiExemption;

    @JvmStatic
    public static /* synthetic */ void skipHiddenApiExemption$annotations() {
    }

    public static final boolean getSkipHiddenApiExemption() {
        return skipHiddenApiExemption;
    }

    @JvmStatic
    public static final boolean skipHiddenApiExemption() {
        return skipHiddenApiExemption;
    }

    public static final void setSkipHiddenApiExemption(boolean z) {
        skipHiddenApiExemption = z;
    }
}
