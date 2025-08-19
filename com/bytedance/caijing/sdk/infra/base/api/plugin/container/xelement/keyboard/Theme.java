package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Theme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Theme[] $VALUES;
    public static final Theme LIGHT = new Theme("LIGHT", 0, "light");
    public static final Theme NIGHT = new Theme("NIGHT", 1, "night");
    public final String theme;

    public static final /* synthetic */ Theme[] $values() {
        return new Theme[]{LIGHT, NIGHT};
    }

    public static EnumEntries<Theme> getEntries() {
        return $ENTRIES;
    }

    public final String getTheme() {
        return this.theme;
    }

    public static Theme[] values() {
        return (Theme[]) $VALUES.clone();
    }

    static {
        Theme[] themeArr$values = $values();
        $VALUES = themeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(themeArr$values);
    }

    public static Theme valueOf(String str) {
        return (Theme) Enum.valueOf(Theme.class, str);
    }

    public Theme(String str, int i, String str2) {
        this.theme = str2;
    }
}
