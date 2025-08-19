package com.ss.android.ugc.aweme.shortvideo.record;

import X.C0RA8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class BuiltinCaptureSessionKey implements C0RA8<BuiltinCaptureSessionKey> {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuiltinCaptureSessionKey[] $VALUES;
    public static final BuiltinCaptureSessionKey DEFAULT_SESSION;

    public static EnumEntries<BuiltinCaptureSessionKey> getEntries() {
        return $ENTRIES;
    }

    public static BuiltinCaptureSessionKey[] values() {
        return (BuiltinCaptureSessionKey[]) $VALUES.clone();
    }

    static {
        BuiltinCaptureSessionKey builtinCaptureSessionKey = new BuiltinCaptureSessionKey();
        DEFAULT_SESSION = builtinCaptureSessionKey;
        BuiltinCaptureSessionKey[] builtinCaptureSessionKeyArr = {builtinCaptureSessionKey};
        $VALUES = builtinCaptureSessionKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(builtinCaptureSessionKeyArr);
    }

    public static BuiltinCaptureSessionKey valueOf(String str) {
        return (BuiltinCaptureSessionKey) Enum.valueOf(BuiltinCaptureSessionKey.class, str);
    }
}
