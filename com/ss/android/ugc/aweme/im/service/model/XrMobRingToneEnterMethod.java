package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class XrMobRingToneEnterMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMobRingToneEnterMethod[] $VALUES;
    public static final XrMobRingToneEnterMethod CALL_RINGTONE_SET_CELL;
    public static final XrMobRingToneEnterMethod CALL_RING_TONE_SET_PANEL;
    public static final XrMobRingToneEnterMethod CLICK_CALL_RINGTONE_SET_PANEL_SET_MINE;
    public static final XrMobRingToneEnterMethod CLICK_CALL_RINGTONE_SET_PANEL_USE_SAME;
    public static final XrMobRingToneEnterMethod COLD_START_NOTICE;
    public static final XrMobRingToneEnterMethod LIKE_RINGTONE_NOTICE;
    public static final XrMobRingToneEnterMethod RINGTONE_BANNER;
    public static final XrMobRingToneEnterMethod SETTING_CALL_RINGTONE_SET;
    public static final XrMobRingToneEnterMethod TUID_SET_NOTICE;
    public final String value;

    public static EnumEntries<XrMobRingToneEnterMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrMobRingToneEnterMethod[] values() {
        return (XrMobRingToneEnterMethod[]) $VALUES.clone();
    }

    static {
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod = new XrMobRingToneEnterMethod("COLD_START_NOTICE", 0, "cold_start_notice");
        COLD_START_NOTICE = xrMobRingToneEnterMethod;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod2 = new XrMobRingToneEnterMethod("TUID_SET_NOTICE", 1, "tuid_set_notice");
        TUID_SET_NOTICE = xrMobRingToneEnterMethod2;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod3 = new XrMobRingToneEnterMethod("LIKE_RINGTONE_NOTICE", 2, "like_ringtone_notice");
        LIKE_RINGTONE_NOTICE = xrMobRingToneEnterMethod3;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod4 = new XrMobRingToneEnterMethod("RINGTONE_BANNER", 3, "ringtone_banner");
        RINGTONE_BANNER = xrMobRingToneEnterMethod4;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod5 = new XrMobRingToneEnterMethod("CALL_RING_TONE_SET_PANEL", 4, "CALL_RING_TONE_SET_PANEL");
        CALL_RING_TONE_SET_PANEL = xrMobRingToneEnterMethod5;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod6 = new XrMobRingToneEnterMethod("SETTING_CALL_RINGTONE_SET", 5, "SETTING_CALL_RINGTONE_SET");
        SETTING_CALL_RINGTONE_SET = xrMobRingToneEnterMethod6;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod7 = new XrMobRingToneEnterMethod("CLICK_CALL_RINGTONE_SET_PANEL_SET_MINE", 6, "click_call_ringtone_set_panel_set_mine");
        CLICK_CALL_RINGTONE_SET_PANEL_SET_MINE = xrMobRingToneEnterMethod7;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod8 = new XrMobRingToneEnterMethod("CLICK_CALL_RINGTONE_SET_PANEL_USE_SAME", 7, "click_call_ringtone_set_panel_use_same");
        CLICK_CALL_RINGTONE_SET_PANEL_USE_SAME = xrMobRingToneEnterMethod8;
        XrMobRingToneEnterMethod xrMobRingToneEnterMethod9 = new XrMobRingToneEnterMethod("CALL_RINGTONE_SET_CELL", 8, "call_ringtone_set_cell");
        CALL_RINGTONE_SET_CELL = xrMobRingToneEnterMethod9;
        XrMobRingToneEnterMethod[] xrMobRingToneEnterMethodArr = {xrMobRingToneEnterMethod, xrMobRingToneEnterMethod2, xrMobRingToneEnterMethod3, xrMobRingToneEnterMethod4, xrMobRingToneEnterMethod5, xrMobRingToneEnterMethod6, xrMobRingToneEnterMethod7, xrMobRingToneEnterMethod8, xrMobRingToneEnterMethod9};
        $VALUES = xrMobRingToneEnterMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMobRingToneEnterMethodArr);
    }

    public static XrMobRingToneEnterMethod valueOf(String str) {
        return (XrMobRingToneEnterMethod) Enum.valueOf(XrMobRingToneEnterMethod.class, str);
    }

    public XrMobRingToneEnterMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
