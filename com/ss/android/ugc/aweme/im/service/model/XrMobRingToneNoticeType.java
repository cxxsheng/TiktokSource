package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XrMobRingToneNoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMobRingToneNoticeType[] $VALUES;
    public static final XrMobRingToneNoticeType COLD_START;
    public static final XrMobRingToneNoticeType LIKE_RINGTONE;
    public static final XrMobRingToneNoticeType TUID_SET;
    public final String value;

    public static EnumEntries<XrMobRingToneNoticeType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrMobRingToneNoticeType[] values() {
        return (XrMobRingToneNoticeType[]) $VALUES.clone();
    }

    static {
        XrMobRingToneNoticeType xrMobRingToneNoticeType = new XrMobRingToneNoticeType("COLD_START", 0, "cold_start");
        COLD_START = xrMobRingToneNoticeType;
        XrMobRingToneNoticeType xrMobRingToneNoticeType2 = new XrMobRingToneNoticeType("TUID_SET", 1, "tuid_set");
        TUID_SET = xrMobRingToneNoticeType2;
        XrMobRingToneNoticeType xrMobRingToneNoticeType3 = new XrMobRingToneNoticeType("LIKE_RINGTONE", 2, "like_ringtone");
        LIKE_RINGTONE = xrMobRingToneNoticeType3;
        XrMobRingToneNoticeType[] xrMobRingToneNoticeTypeArr = {xrMobRingToneNoticeType, xrMobRingToneNoticeType2, xrMobRingToneNoticeType3};
        $VALUES = xrMobRingToneNoticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMobRingToneNoticeTypeArr);
    }

    public static XrMobRingToneNoticeType valueOf(String str) {
        return (XrMobRingToneNoticeType) Enum.valueOf(XrMobRingToneNoticeType.class, str);
    }

    public XrMobRingToneNoticeType(String str, int i, String str2) {
        this.value = str2;
    }
}
