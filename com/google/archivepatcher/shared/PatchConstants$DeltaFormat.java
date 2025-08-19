package com.google.archivepatcher.shared;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum PatchConstants$DeltaFormat {
    BSDIFF((byte) 0, true),
    FILE_BY_FILE((byte) 1, false),
    HDIFF((byte) 2, true);

    public final byte patchValue;
    public final boolean supportsMultiEntryDelta;

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeltaFormat{patchValue=");
        sb.append((int) this.patchValue);
        sb.append(", supportsMultiEntryDelta=");
        sb.append(this.supportsMultiEntryDelta);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static PatchConstants$DeltaFormat fromPatchValue(byte b) {
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    return HDIFF;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown patch value ");
                sb.append((int) b);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return FILE_BY_FILE;
        }
        return BSDIFF;
    }

    PatchConstants$DeltaFormat(byte b, boolean z) {
        this.patchValue = b;
        this.supportsMultiEntryDelta = z;
    }
}
