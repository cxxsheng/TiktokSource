package com.bytedance.ecg_engine.sdk.internal;

import X.InterfaceC2212781BcH;
import java.security.SecureRandom;
import java.util.Random;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class AndroidFriendlyRandomHolder implements InterfaceC2212781BcH<Random> {
    public static final /* synthetic */ AndroidFriendlyRandomHolder[] $VALUES;
    public static final AndroidFriendlyRandomHolder INSTANCE;
    public static final Random random;

    @Override // X.InterfaceC2212781BcH
    public Random get() {
        return random;
    }

    public static AndroidFriendlyRandomHolder[] values() {
        return (AndroidFriendlyRandomHolder[]) $VALUES.clone();
    }

    static {
        AndroidFriendlyRandomHolder androidFriendlyRandomHolder = new AndroidFriendlyRandomHolder();
        INSTANCE = androidFriendlyRandomHolder;
        $VALUES = new AndroidFriendlyRandomHolder[]{androidFriendlyRandomHolder};
        random = new SecureRandom();
    }

    public static AndroidFriendlyRandomHolder valueOf(String str) {
        return (AndroidFriendlyRandomHolder) Enum.valueOf(AndroidFriendlyRandomHolder.class, str);
    }
}
