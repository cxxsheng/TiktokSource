package com.ss.ugc.android.editor.core.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class SettingsKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SettingsKey[] $VALUES;
    public static final SettingsKey CUSTOM_CANVAS_RATIO_LIST;
    public static final SettingsKey DOUYIN_EDIT_MODE;
    public static final SettingsKey EFFECT_APPLY_GLOBAL;
    public static final SettingsKey ENABLE_ACCESSIBILITY;
    public static final SettingsKey ENABLE_CLICK_WHEN_DISABLE_FUNCTION_ITEM;
    public static final SettingsKey ENABLE_DRAFT_BOX;
    public static final SettingsKey ENABLE_EFFECT_AMAZING;
    public static final SettingsKey ENABLE_LOCAL_STICKER;
    public static final SettingsKey ENABLE_LOG;
    public static final SettingsKey ENABLE_RECORDING_CHANGE_VOICE;
    public static final SettingsKey FILE_PROVIDER_AUTHORITY;
    public static final SettingsKey FIXED_CANVAS_RATIO;
    public static final SettingsKey FREEZE_FRAME_TIME;
    public static final SettingsKey IS_DEFAULT_SAVE_IN_ALBUM;
    public static final SettingsKey IS_LOOP_PLAY_VIDEO;
    public static final SettingsKey MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS;
    public static final SettingsKey PICTURE_TRACK_TIME;
    public static final SettingsKey WATER_MARK_PATH;

    public static EnumEntries<SettingsKey> getEntries() {
        return $ENTRIES;
    }

    public static SettingsKey[] values() {
        return (SettingsKey[]) $VALUES.clone();
    }

    static {
        SettingsKey settingsKey = new SettingsKey("ENABLE_LOG", 0);
        ENABLE_LOG = settingsKey;
        SettingsKey settingsKey2 = new SettingsKey("ENABLE_DRAFT_BOX", 1);
        ENABLE_DRAFT_BOX = settingsKey2;
        SettingsKey settingsKey3 = new SettingsKey("IS_DEFAULT_SAVE_IN_ALBUM", 2);
        IS_DEFAULT_SAVE_IN_ALBUM = settingsKey3;
        SettingsKey settingsKey4 = new SettingsKey("IS_LOOP_PLAY_VIDEO", 3);
        IS_LOOP_PLAY_VIDEO = settingsKey4;
        SettingsKey settingsKey5 = new SettingsKey("FREEZE_FRAME_TIME", 4);
        FREEZE_FRAME_TIME = settingsKey5;
        SettingsKey settingsKey6 = new SettingsKey("PICTURE_TRACK_TIME", 5);
        PICTURE_TRACK_TIME = settingsKey6;
        SettingsKey settingsKey7 = new SettingsKey("ENABLE_EFFECT_AMAZING", 6);
        ENABLE_EFFECT_AMAZING = settingsKey7;
        SettingsKey settingsKey8 = new SettingsKey("EFFECT_APPLY_GLOBAL", 7);
        EFFECT_APPLY_GLOBAL = settingsKey8;
        SettingsKey settingsKey9 = new SettingsKey("FILE_PROVIDER_AUTHORITY", 8);
        FILE_PROVIDER_AUTHORITY = settingsKey9;
        SettingsKey settingsKey10 = new SettingsKey("CUSTOM_CANVAS_RATIO_LIST", 9);
        CUSTOM_CANVAS_RATIO_LIST = settingsKey10;
        SettingsKey settingsKey11 = new SettingsKey("FIXED_CANVAS_RATIO", 10);
        FIXED_CANVAS_RATIO = settingsKey11;
        SettingsKey settingsKey12 = new SettingsKey("WATER_MARK_PATH", 11);
        WATER_MARK_PATH = settingsKey12;
        SettingsKey settingsKey13 = new SettingsKey("ENABLE_LOCAL_STICKER", 12);
        ENABLE_LOCAL_STICKER = settingsKey13;
        SettingsKey settingsKey14 = new SettingsKey("ENABLE_RECORDING_CHANGE_VOICE", 13);
        ENABLE_RECORDING_CHANGE_VOICE = settingsKey14;
        SettingsKey settingsKey15 = new SettingsKey("DOUYIN_EDIT_MODE", 14);
        DOUYIN_EDIT_MODE = settingsKey15;
        SettingsKey settingsKey16 = new SettingsKey("ENABLE_CLICK_WHEN_DISABLE_FUNCTION_ITEM", 15);
        ENABLE_CLICK_WHEN_DISABLE_FUNCTION_ITEM = settingsKey16;
        SettingsKey settingsKey17 = new SettingsKey("MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS", 16);
        MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS = settingsKey17;
        SettingsKey settingsKey18 = new SettingsKey("ENABLE_ACCESSIBILITY", 17);
        ENABLE_ACCESSIBILITY = settingsKey18;
        SettingsKey[] settingsKeyArr = {settingsKey, settingsKey2, settingsKey3, settingsKey4, settingsKey5, settingsKey6, settingsKey7, settingsKey8, settingsKey9, settingsKey10, settingsKey11, settingsKey12, settingsKey13, settingsKey14, settingsKey15, settingsKey16, settingsKey17, settingsKey18};
        $VALUES = settingsKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(settingsKeyArr);
    }

    public static SettingsKey valueOf(String str) {
        return (SettingsKey) Enum.valueOf(SettingsKey.class, str);
    }

    public SettingsKey(String str, int i) {
    }
}
