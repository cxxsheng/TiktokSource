package com.bytedance.ies.argus.bean;

import X.C1524700pfd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class EncryptAlgorithm {
    public static final /* synthetic */ EncryptAlgorithm[] $VALUES;
    public static final C1524700pfd Companion;
    public static final EncryptAlgorithm RSA;
    public final byte value = 16;

    public static EncryptAlgorithm valueOf(String str) {
        return (EncryptAlgorithm) Enum.valueOf(EncryptAlgorithm.class, str);
    }

    public static EncryptAlgorithm[] values() {
        return (EncryptAlgorithm[]) $VALUES.clone();
    }

    public final byte getValue() {
        return this.value;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0pfd] */
    static {
        EncryptAlgorithm encryptAlgorithm = new EncryptAlgorithm();
        RSA = encryptAlgorithm;
        $VALUES = new EncryptAlgorithm[]{encryptAlgorithm};
        Companion = new Object() { // from class: X.0pfd
        };
    }
}
