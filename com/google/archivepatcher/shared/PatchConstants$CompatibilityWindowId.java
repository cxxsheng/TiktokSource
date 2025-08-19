package com.google.archivepatcher.shared;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class PatchConstants$CompatibilityWindowId {
    public static final /* synthetic */ PatchConstants$CompatibilityWindowId[] $VALUES;
    public static final PatchConstants$CompatibilityWindowId DEFAULT_DEFLATE;
    public final byte patchValue = 0;

    static {
        PatchConstants$CompatibilityWindowId patchConstants$CompatibilityWindowId = new PatchConstants$CompatibilityWindowId();
        DEFAULT_DEFLATE = patchConstants$CompatibilityWindowId;
        $VALUES = new PatchConstants$CompatibilityWindowId[]{patchConstants$CompatibilityWindowId};
    }

    public static PatchConstants$CompatibilityWindowId[] values() {
        return (PatchConstants$CompatibilityWindowId[]) $VALUES.clone();
    }

    public static PatchConstants$CompatibilityWindowId fromPatchValue(byte b) {
        if (b != 0) {
            return null;
        }
        return DEFAULT_DEFLATE;
    }

    public static PatchConstants$CompatibilityWindowId valueOf(String str) {
        return (PatchConstants$CompatibilityWindowId) Enum.valueOf(PatchConstants$CompatibilityWindowId.class, str);
    }
}
