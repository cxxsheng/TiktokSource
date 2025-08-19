package com.ss.android.ugc.aweme.services.composer.feature;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ComponentLoadMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentLoadMode[] $VALUES;
    public final int value;

    @SerializedName("0")
    public static final ComponentLoadMode INCREASE = new ComponentLoadMode("INCREASE", 0, 0);

    @SerializedName(ProfileManager.VERSION)
    public static final ComponentLoadMode DECREASE = new ComponentLoadMode("DECREASE", 1, 1);

    public static final /* synthetic */ ComponentLoadMode[] $values() {
        return new ComponentLoadMode[]{INCREASE, DECREASE};
    }

    public static EnumEntries<ComponentLoadMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ComponentLoadMode[] values() {
        return (ComponentLoadMode[]) $VALUES.clone();
    }

    static {
        ComponentLoadMode[] componentLoadModeArr$values = $values();
        $VALUES = componentLoadModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(componentLoadModeArr$values);
    }

    public static ComponentLoadMode valueOf(String str) {
        return (ComponentLoadMode) Enum.valueOf(ComponentLoadMode.class, str);
    }

    public ComponentLoadMode(String str, int i, int i2) {
        this.value = i2;
    }
}
