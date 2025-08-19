package com.ss.ugc.aweme.creation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EnableMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnableMode[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final EnableMode ENABLEMOEE_FORCE_CLOSE;

    @SerializedName("2")
    public static final EnableMode ENABLEMOEE_FORCE_OPEN;

    @SerializedName("0")
    public static final EnableMode ENABLEMOEE_WITH_STATUS;
    public final int value;

    public static EnumEntries<EnableMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EnableMode[] values() {
        return (EnableMode[]) $VALUES.clone();
    }

    static {
        EnableMode enableMode = new EnableMode("ENABLEMOEE_WITH_STATUS", 0, 0);
        ENABLEMOEE_WITH_STATUS = enableMode;
        EnableMode enableMode2 = new EnableMode("ENABLEMOEE_FORCE_CLOSE", 1, 1);
        ENABLEMOEE_FORCE_CLOSE = enableMode2;
        EnableMode enableMode3 = new EnableMode("ENABLEMOEE_FORCE_OPEN", 2, 2);
        ENABLEMOEE_FORCE_OPEN = enableMode3;
        EnableMode[] enableModeArr = {enableMode, enableMode2, enableMode3};
        $VALUES = enableModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enableModeArr);
    }

    public static EnableMode valueOf(String str) {
        return (EnableMode) Enum.valueOf(EnableMode.class, str);
    }

    public EnableMode(String str, int i, int i2) {
        this.value = i2;
    }
}
