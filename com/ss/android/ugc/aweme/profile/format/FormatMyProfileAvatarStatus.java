package com.ss.android.ugc.aweme.profile.format;

import X.C21606719aQ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class FormatMyProfileAvatarStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatMyProfileAvatarStatus[] $VALUES;
    public static final FormatMyProfileAvatarStatus ACTIVE;
    public static final FormatMyProfileAvatarStatus ACTIVING;
    public static final C21606719aQ Companion;
    public static final FormatMyProfileAvatarStatus INACTIVE;
    public static final FormatMyProfileAvatarStatus INVALID;
    public static final FormatMyProfileAvatarStatus UNKOWN;
    public final int code;

    @JvmStatic
    public static final FormatMyProfileAvatarStatus fromCode(int i) {
        Companion.getClass();
        return C21606719aQ.LIZ(i);
    }

    public static EnumEntries<FormatMyProfileAvatarStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static FormatMyProfileAvatarStatus[] values() {
        return (FormatMyProfileAvatarStatus[]) $VALUES.clone();
    }

    static {
        FormatMyProfileAvatarStatus formatMyProfileAvatarStatus = new FormatMyProfileAvatarStatus("UNKOWN", 0, 0);
        UNKOWN = formatMyProfileAvatarStatus;
        FormatMyProfileAvatarStatus formatMyProfileAvatarStatus2 = new FormatMyProfileAvatarStatus("INACTIVE", 1, 1);
        INACTIVE = formatMyProfileAvatarStatus2;
        FormatMyProfileAvatarStatus formatMyProfileAvatarStatus3 = new FormatMyProfileAvatarStatus("ACTIVING", 2, 2);
        ACTIVING = formatMyProfileAvatarStatus3;
        FormatMyProfileAvatarStatus formatMyProfileAvatarStatus4 = new FormatMyProfileAvatarStatus("ACTIVE", 3, 3);
        ACTIVE = formatMyProfileAvatarStatus4;
        FormatMyProfileAvatarStatus formatMyProfileAvatarStatus5 = new FormatMyProfileAvatarStatus("INVALID", 4, -1);
        INVALID = formatMyProfileAvatarStatus5;
        FormatMyProfileAvatarStatus[] formatMyProfileAvatarStatusArr = {formatMyProfileAvatarStatus, formatMyProfileAvatarStatus2, formatMyProfileAvatarStatus3, formatMyProfileAvatarStatus4, formatMyProfileAvatarStatus5};
        $VALUES = formatMyProfileAvatarStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatMyProfileAvatarStatusArr);
        Companion = new C21606719aQ();
    }

    public static FormatMyProfileAvatarStatus valueOf(String str) {
        return (FormatMyProfileAvatarStatus) Enum.valueOf(FormatMyProfileAvatarStatus.class, str);
    }

    public FormatMyProfileAvatarStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
