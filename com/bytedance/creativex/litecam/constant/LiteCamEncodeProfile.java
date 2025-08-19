package com.bytedance.creativex.litecam.constant;

import X.C1768480w0p;
import X.C1768500w0r;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class LiteCamEncodeProfile {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiteCamEncodeProfile[] $VALUES;
    public static final C1768500w0r Companion;
    public static final LiteCamEncodeProfile LITECAM_ENCODE_PROFILE_BASELINE;
    public static final LiteCamEncodeProfile LITECAM_ENCODE_PROFILE_HIGH;
    public static final LiteCamEncodeProfile LITECAM_ENCODE_PROFILE_MAIN;
    public static final LiteCamEncodeProfile LITECAM_ENCODE_PROFILE_UNKNOWN;

    public static EnumEntries<LiteCamEncodeProfile> getEntries() {
        return $ENTRIES;
    }

    public static LiteCamEncodeProfile[] values() {
        return (LiteCamEncodeProfile[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0w0r] */
    static {
        LiteCamEncodeProfile liteCamEncodeProfile = new LiteCamEncodeProfile("LITECAM_ENCODE_PROFILE_UNKNOWN", 0);
        LITECAM_ENCODE_PROFILE_UNKNOWN = liteCamEncodeProfile;
        LiteCamEncodeProfile liteCamEncodeProfile2 = new LiteCamEncodeProfile("LITECAM_ENCODE_PROFILE_BASELINE", 1);
        LITECAM_ENCODE_PROFILE_BASELINE = liteCamEncodeProfile2;
        LiteCamEncodeProfile liteCamEncodeProfile3 = new LiteCamEncodeProfile("LITECAM_ENCODE_PROFILE_MAIN", 2);
        LITECAM_ENCODE_PROFILE_MAIN = liteCamEncodeProfile3;
        LiteCamEncodeProfile liteCamEncodeProfile4 = new LiteCamEncodeProfile("LITECAM_ENCODE_PROFILE_HIGH", 3);
        LITECAM_ENCODE_PROFILE_HIGH = liteCamEncodeProfile4;
        LiteCamEncodeProfile[] liteCamEncodeProfileArr = {liteCamEncodeProfile, liteCamEncodeProfile2, liteCamEncodeProfile3, liteCamEncodeProfile4};
        $VALUES = liteCamEncodeProfileArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liteCamEncodeProfileArr);
        Companion = new Object() { // from class: X.0w0r
        };
    }

    public static LiteCamEncodeProfile valueOf(String str) {
        return (LiteCamEncodeProfile) Enum.valueOf(LiteCamEncodeProfile.class, str);
    }

    @JvmStatic
    public static final LiteCamEncodeProfile fromOrdinal(int i) {
        Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return LITECAM_ENCODE_PROFILE_HIGH;
                    }
                    return LITECAM_ENCODE_PROFILE_HIGH;
                }
                return LITECAM_ENCODE_PROFILE_MAIN;
            }
            return LITECAM_ENCODE_PROFILE_BASELINE;
        }
        return LITECAM_ENCODE_PROFILE_UNKNOWN;
    }

    @JvmStatic
    public static final int toIntValue(LiteCamEncodeProfile litecamEncodeProfile) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(litecamEncodeProfile, "litecamEncodeProfile");
        int i = C1768480w0p.LIZ[litecamEncodeProfile.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i != 3) {
                if (i == 4) {
                    return 3;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 2;
        }
        return 0;
    }

    public LiteCamEncodeProfile(String str, int i) {
    }
}
