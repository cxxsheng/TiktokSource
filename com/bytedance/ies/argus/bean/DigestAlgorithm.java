package com.bytedance.ies.argus.bean;

import X.C1524690pfc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class DigestAlgorithm {
    public static final /* synthetic */ DigestAlgorithm[] $VALUES;
    public static final C1524690pfc Companion;
    public static final DigestAlgorithm SHA256;
    public final byte value = 1;

    public static DigestAlgorithm valueOf(String str) {
        return (DigestAlgorithm) Enum.valueOf(DigestAlgorithm.class, str);
    }

    public static DigestAlgorithm[] values() {
        return (DigestAlgorithm[]) $VALUES.clone();
    }

    public final byte getValue() {
        return this.value;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0pfc] */
    static {
        DigestAlgorithm digestAlgorithm = new DigestAlgorithm();
        SHA256 = digestAlgorithm;
        $VALUES = new DigestAlgorithm[]{digestAlgorithm};
        Companion = new Object() { // from class: X.0pfc
        };
    }
}
