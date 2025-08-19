package com.ss.android.ugc.asve.constant;

import X.C1765800vwV;
import X.C1765810vwW;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class AS_ENCODE_PROFILE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AS_ENCODE_PROFILE[] $VALUES;
    public static final AS_ENCODE_PROFILE AS_ENCODE_PROFILE_BASELINE;
    public static final AS_ENCODE_PROFILE AS_ENCODE_PROFILE_HIGH;
    public static final AS_ENCODE_PROFILE AS_ENCODE_PROFILE_MAIN;
    public static final AS_ENCODE_PROFILE AS_ENCODE_PROFILE_UNKNOWN;
    public static final C1765810vwW Companion;

    public static EnumEntries<AS_ENCODE_PROFILE> getEntries() {
        return $ENTRIES;
    }

    public static AS_ENCODE_PROFILE[] values() {
        return (AS_ENCODE_PROFILE[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0vwW] */
    static {
        AS_ENCODE_PROFILE as_encode_profile = new AS_ENCODE_PROFILE("AS_ENCODE_PROFILE_UNKNOWN", 0);
        AS_ENCODE_PROFILE_UNKNOWN = as_encode_profile;
        AS_ENCODE_PROFILE as_encode_profile2 = new AS_ENCODE_PROFILE("AS_ENCODE_PROFILE_BASELINE", 1);
        AS_ENCODE_PROFILE_BASELINE = as_encode_profile2;
        AS_ENCODE_PROFILE as_encode_profile3 = new AS_ENCODE_PROFILE("AS_ENCODE_PROFILE_MAIN", 2);
        AS_ENCODE_PROFILE_MAIN = as_encode_profile3;
        AS_ENCODE_PROFILE as_encode_profile4 = new AS_ENCODE_PROFILE("AS_ENCODE_PROFILE_HIGH", 3);
        AS_ENCODE_PROFILE_HIGH = as_encode_profile4;
        AS_ENCODE_PROFILE[] as_encode_profileArr = {as_encode_profile, as_encode_profile2, as_encode_profile3, as_encode_profile4};
        $VALUES = as_encode_profileArr;
        $ENTRIES = EnumEntriesKt.enumEntries(as_encode_profileArr);
        Companion = new Object() { // from class: X.0vwW
        };
    }

    public static AS_ENCODE_PROFILE valueOf(String str) {
        return (AS_ENCODE_PROFILE) Enum.valueOf(AS_ENCODE_PROFILE.class, str);
    }

    @JvmStatic
    public static final AS_ENCODE_PROFILE fromOrdinal(int i) {
        Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return AS_ENCODE_PROFILE_UNKNOWN;
                    }
                    return AS_ENCODE_PROFILE_HIGH;
                }
                return AS_ENCODE_PROFILE_MAIN;
            }
            return AS_ENCODE_PROFILE_BASELINE;
        }
        return AS_ENCODE_PROFILE_UNKNOWN;
    }

    @JvmStatic
    public static final int toIntValue(AS_ENCODE_PROFILE asEncodeProfile) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(asEncodeProfile, "asEncodeProfile");
        int i = C1765800vwV.LIZ[asEncodeProfile.ordinal()];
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

    public AS_ENCODE_PROFILE(String str, int i) {
    }
}
