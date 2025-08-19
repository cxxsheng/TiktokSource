package com.ss.android.ugc.aweme.services.composer.feature.album;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MultiMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiMode[] $VALUES;
    public final int value;

    @SerializedName("0")
    public static final MultiMode MULTI_MODE_DEFAULT = new MultiMode("MULTI_MODE_DEFAULT", 0, 0);

    @SerializedName(ProfileManager.VERSION)
    public static final MultiMode MULTI_MODE_SINGLE = new MultiMode("MULTI_MODE_SINGLE", 1, 1);

    @SerializedName("2")
    public static final MultiMode MULTI_MODE_MULTI = new MultiMode("MULTI_MODE_MULTI", 2, 2);

    public static final /* synthetic */ MultiMode[] $values() {
        return new MultiMode[]{MULTI_MODE_DEFAULT, MULTI_MODE_SINGLE, MULTI_MODE_MULTI};
    }

    public static EnumEntries<MultiMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MultiMode[] values() {
        return (MultiMode[]) $VALUES.clone();
    }

    static {
        MultiMode[] multiModeArr$values = $values();
        $VALUES = multiModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(multiModeArr$values);
    }

    public static MultiMode valueOf(String str) {
        return (MultiMode) Enum.valueOf(MultiMode.class, str);
    }

    public MultiMode(String str, int i, int i2) {
        this.value = i2;
    }
}
