package com.ss.android.ugc.aweme.services.composer.feature;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class EnableMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnableMode[] $VALUES;
    public final int value;

    @SerializedName("0")
    public static final EnableMode ENABLEMOEE_WITH_STATUS = new EnableMode("ENABLEMOEE_WITH_STATUS", 0, 0);

    @SerializedName(ProfileManager.VERSION)
    public static final EnableMode ENABLEMOEE_FORCE_CLOSE = new EnableMode("ENABLEMOEE_FORCE_CLOSE", 1, 1);

    @SerializedName("2")
    public static final EnableMode ENABLEMOEE_FORCE_OPEN = new EnableMode("ENABLEMOEE_FORCE_OPEN", 2, 2);

    public static final /* synthetic */ EnableMode[] $values() {
        return new EnableMode[]{ENABLEMOEE_WITH_STATUS, ENABLEMOEE_FORCE_CLOSE, ENABLEMOEE_FORCE_OPEN};
    }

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
        EnableMode[] enableModeArr$values = $values();
        $VALUES = enableModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(enableModeArr$values);
    }

    public static EnableMode valueOf(String str) {
        return (EnableMode) Enum.valueOf(EnableMode.class, str);
    }

    public EnableMode(String str, int i, int i2) {
        this.value = i2;
    }
}
