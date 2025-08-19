package com.bytedance.android.livesdkapi.gamestickerv2.config;

import X.C2361151HOc;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class ComponentMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentMode[] $VALUES;
    public static final ComponentMode BATTLE;
    public static final C2361151HOc Companion;
    public static final ComponentMode H5;
    public static final ComponentMode LYNX;
    public static final ComponentMode TEMPLATE_01;
    public static final ComponentMode UNKNOWN;
    public String value;

    public static EnumEntries<ComponentMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ComponentMode[] values() {
        return (ComponentMode[]) $VALUES.clone();
    }

    static {
        ComponentMode componentMode = new ComponentMode("UNKNOWN", 0, "unknown");
        UNKNOWN = componentMode;
        ComponentMode componentMode2 = new ComponentMode("H5", 1, "h5");
        H5 = componentMode2;
        ComponentMode componentMode3 = new ComponentMode("LYNX", 2, "lynx");
        LYNX = componentMode3;
        ComponentMode componentMode4 = new ComponentMode("BATTLE", 3, "battle");
        BATTLE = componentMode4;
        ComponentMode componentMode5 = new ComponentMode("TEMPLATE_01", 4, "template_01");
        TEMPLATE_01 = componentMode5;
        ComponentMode[] componentModeArr = {componentMode, componentMode2, componentMode3, componentMode4, componentMode5};
        $VALUES = componentModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentModeArr);
        Companion = new C2361151HOc();
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    public static ComponentMode valueOf(String str) {
        return (ComponentMode) Enum.valueOf(ComponentMode.class, str);
    }

    public ComponentMode(String str, int i, String str2) {
        this.value = str2;
    }
}
