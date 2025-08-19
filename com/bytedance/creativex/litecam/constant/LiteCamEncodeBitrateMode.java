package com.bytedance.creativex.litecam.constant;

import X.C1768520w0t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class LiteCamEncodeBitrateMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiteCamEncodeBitrateMode[] $VALUES;
    public static final C1768520w0t Companion;
    public static final LiteCamEncodeBitrateMode LITECAM_ENCODE_BITRATE_ABR;
    public static final LiteCamEncodeBitrateMode LITECAM_ENCODE_BITRATE_CRF;
    public static final LiteCamEncodeBitrateMode LITECAM_ENCODE_BITRATE_QP;
    public static final LiteCamEncodeBitrateMode LITECAM_ENCODE_BITRATE_VBR;

    public static EnumEntries<LiteCamEncodeBitrateMode> getEntries() {
        return $ENTRIES;
    }

    public static LiteCamEncodeBitrateMode[] values() {
        return (LiteCamEncodeBitrateMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0w0t] */
    static {
        LiteCamEncodeBitrateMode liteCamEncodeBitrateMode = new LiteCamEncodeBitrateMode("LITECAM_ENCODE_BITRATE_ABR", 0);
        LITECAM_ENCODE_BITRATE_ABR = liteCamEncodeBitrateMode;
        LiteCamEncodeBitrateMode liteCamEncodeBitrateMode2 = new LiteCamEncodeBitrateMode("LITECAM_ENCODE_BITRATE_CRF", 1);
        LITECAM_ENCODE_BITRATE_CRF = liteCamEncodeBitrateMode2;
        LiteCamEncodeBitrateMode liteCamEncodeBitrateMode3 = new LiteCamEncodeBitrateMode("LITECAM_ENCODE_BITRATE_QP", 2);
        LITECAM_ENCODE_BITRATE_QP = liteCamEncodeBitrateMode3;
        LiteCamEncodeBitrateMode liteCamEncodeBitrateMode4 = new LiteCamEncodeBitrateMode("LITECAM_ENCODE_BITRATE_VBR", 3);
        LITECAM_ENCODE_BITRATE_VBR = liteCamEncodeBitrateMode4;
        LiteCamEncodeBitrateMode[] liteCamEncodeBitrateModeArr = {liteCamEncodeBitrateMode, liteCamEncodeBitrateMode2, liteCamEncodeBitrateMode3, liteCamEncodeBitrateMode4};
        $VALUES = liteCamEncodeBitrateModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liteCamEncodeBitrateModeArr);
        Companion = new Object() { // from class: X.0w0t
        };
    }

    public static LiteCamEncodeBitrateMode valueOf(String str) {
        return (LiteCamEncodeBitrateMode) Enum.valueOf(LiteCamEncodeBitrateMode.class, str);
    }

    @JvmStatic
    public static final LiteCamEncodeBitrateMode fromOrdinal(int i) {
        Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return LITECAM_ENCODE_BITRATE_ABR;
                    }
                    return LITECAM_ENCODE_BITRATE_VBR;
                }
                return LITECAM_ENCODE_BITRATE_QP;
            }
            return LITECAM_ENCODE_BITRATE_CRF;
        }
        return LITECAM_ENCODE_BITRATE_ABR;
    }

    public LiteCamEncodeBitrateMode(String str, int i) {
    }
}
