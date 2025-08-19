package com.bytedance.android.xr.business.effect.panel.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class GamePanelStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GamePanelStyle[] $VALUES;
    public static final GamePanelStyle COMBINED_PANEL;
    public static final GamePanelStyle SINGLE_PANEL;
    public final int value;

    public static EnumEntries<GamePanelStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GamePanelStyle[] values() {
        return (GamePanelStyle[]) $VALUES.clone();
    }

    static {
        GamePanelStyle gamePanelStyle = new GamePanelStyle("SINGLE_PANEL", 0, 0);
        SINGLE_PANEL = gamePanelStyle;
        GamePanelStyle gamePanelStyle2 = new GamePanelStyle("COMBINED_PANEL", 1, 1);
        COMBINED_PANEL = gamePanelStyle2;
        GamePanelStyle[] gamePanelStyleArr = {gamePanelStyle, gamePanelStyle2};
        $VALUES = gamePanelStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gamePanelStyleArr);
    }

    public static GamePanelStyle valueOf(String str) {
        return (GamePanelStyle) Enum.valueOf(GamePanelStyle.class, str);
    }

    public GamePanelStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
