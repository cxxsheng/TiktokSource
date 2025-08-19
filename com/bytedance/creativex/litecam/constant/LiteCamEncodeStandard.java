package com.bytedance.creativex.litecam.constant;

import X.C1768490w0q;
import X.C1768510w0s;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class LiteCamEncodeStandard {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiteCamEncodeStandard[] $VALUES;
    public static final C1768510w0s Companion;
    public static final LiteCamEncodeStandard LITECAM_ENCODE_STANDARD_ByteVC1;
    public static final LiteCamEncodeStandard LITECAM_ENCODE_STANDARD_H264;
    public static final LiteCamEncodeStandard LITECAM_ENCODE_STANDARD_MPEG4;

    public static EnumEntries<LiteCamEncodeStandard> getEntries() {
        return $ENTRIES;
    }

    public static LiteCamEncodeStandard[] values() {
        return (LiteCamEncodeStandard[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0w0s] */
    static {
        LiteCamEncodeStandard liteCamEncodeStandard = new LiteCamEncodeStandard("LITECAM_ENCODE_STANDARD_H264", 0);
        LITECAM_ENCODE_STANDARD_H264 = liteCamEncodeStandard;
        LiteCamEncodeStandard liteCamEncodeStandard2 = new LiteCamEncodeStandard("LITECAM_ENCODE_STANDARD_ByteVC1", 1);
        LITECAM_ENCODE_STANDARD_ByteVC1 = liteCamEncodeStandard2;
        LiteCamEncodeStandard liteCamEncodeStandard3 = new LiteCamEncodeStandard("LITECAM_ENCODE_STANDARD_MPEG4", 2);
        LITECAM_ENCODE_STANDARD_MPEG4 = liteCamEncodeStandard3;
        LiteCamEncodeStandard[] liteCamEncodeStandardArr = {liteCamEncodeStandard, liteCamEncodeStandard2, liteCamEncodeStandard3};
        $VALUES = liteCamEncodeStandardArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liteCamEncodeStandardArr);
        Companion = new Object() { // from class: X.0w0s
        };
    }

    public static LiteCamEncodeStandard valueOf(String str) {
        return (LiteCamEncodeStandard) Enum.valueOf(LiteCamEncodeStandard.class, str);
    }

    @JvmStatic
    public static final LiteCamEncodeStandard fromOrdinal(int i) {
        Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return LITECAM_ENCODE_STANDARD_H264;
                }
                return LITECAM_ENCODE_STANDARD_MPEG4;
            }
            return LITECAM_ENCODE_STANDARD_ByteVC1;
        }
        return LITECAM_ENCODE_STANDARD_H264;
    }

    @JvmStatic
    public static final int toIntValue(LiteCamEncodeStandard liteCamEncodeStandard) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(liteCamEncodeStandard, "liteCamEncodeStandard");
        int i = C1768490w0q.LIZ[liteCamEncodeStandard.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 0;
    }

    public LiteCamEncodeStandard(String str, int i) {
    }
}
