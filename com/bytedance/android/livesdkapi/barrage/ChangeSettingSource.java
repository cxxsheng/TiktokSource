package com.bytedance.android.livesdkapi.barrage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ChangeSettingSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeSettingSource[] $VALUES;
    public static final ChangeSettingSource PREVIEW_LONG_PRESS_PANEL;
    public static final ChangeSettingSource SETTING_PANEL_ALPHA;
    public static final ChangeSettingSource SETTING_PANEL_CLOSE;
    public static final ChangeSettingSource SETTING_PANEL_FONT_SIZE;
    public static final ChangeSettingSource SETTING_PANEL_LINE;
    public static final ChangeSettingSource SETTING_PANEL_RESET;
    public static final ChangeSettingSource SETTING_PANEL_SPEED;
    public final String desc;
    public final boolean isBaseSetting;

    public static EnumEntries<ChangeSettingSource> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean isBaseSetting() {
        return this.isBaseSetting;
    }

    public static ChangeSettingSource[] values() {
        return (ChangeSettingSource[]) $VALUES.clone();
    }

    static {
        ChangeSettingSource changeSettingSource = new ChangeSettingSource("PREVIEW_LONG_PRESS_PANEL", 0, "预览流长按面板打开", false);
        PREVIEW_LONG_PRESS_PANEL = changeSettingSource;
        ChangeSettingSource changeSettingSource2 = new ChangeSettingSource("SETTING_PANEL_RESET", 1, "设置面板重置", false);
        SETTING_PANEL_RESET = changeSettingSource2;
        ChangeSettingSource changeSettingSource3 = new ChangeSettingSource("SETTING_PANEL_CLOSE", 2, "设置面板关闭", false);
        SETTING_PANEL_CLOSE = changeSettingSource3;
        ChangeSettingSource changeSettingSource4 = new ChangeSettingSource("SETTING_PANEL_LINE", 3, "设置面板显示区域行", true);
        SETTING_PANEL_LINE = changeSettingSource4;
        ChangeSettingSource changeSettingSource5 = new ChangeSettingSource("SETTING_PANEL_ALPHA", 4, "设置面板不透明度", true);
        SETTING_PANEL_ALPHA = changeSettingSource5;
        ChangeSettingSource changeSettingSource6 = new ChangeSettingSource("SETTING_PANEL_SPEED", 5, "设置面板移动速度", true);
        SETTING_PANEL_SPEED = changeSettingSource6;
        ChangeSettingSource changeSettingSource7 = new ChangeSettingSource("SETTING_PANEL_FONT_SIZE", 6, "设置面板字体大小", true);
        SETTING_PANEL_FONT_SIZE = changeSettingSource7;
        ChangeSettingSource[] changeSettingSourceArr = {changeSettingSource, changeSettingSource2, changeSettingSource3, changeSettingSource4, changeSettingSource5, changeSettingSource6, changeSettingSource7};
        $VALUES = changeSettingSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeSettingSourceArr);
    }

    public static ChangeSettingSource valueOf(String str) {
        return (ChangeSettingSource) Enum.valueOf(ChangeSettingSource.class, str);
    }

    public ChangeSettingSource(String str, int i, String str2, boolean z) {
        this.desc = str2;
        this.isBaseSetting = z;
    }
}
