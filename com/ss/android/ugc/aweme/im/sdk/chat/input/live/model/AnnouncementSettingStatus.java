package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class AnnouncementSettingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnnouncementSettingStatus[] $VALUES;
    public static final AnnouncementSettingStatus Close;
    public static final AnnouncementSettingStatus Valid;
    public static final AnnouncementSettingStatus Verify;
    public final int value;

    public static EnumEntries<AnnouncementSettingStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnnouncementSettingStatus[] values() {
        return (AnnouncementSettingStatus[]) $VALUES.clone();
    }

    static {
        AnnouncementSettingStatus announcementSettingStatus = new AnnouncementSettingStatus("Valid", 0, 0);
        Valid = announcementSettingStatus;
        AnnouncementSettingStatus announcementSettingStatus2 = new AnnouncementSettingStatus("Close", 1, 1);
        Close = announcementSettingStatus2;
        AnnouncementSettingStatus announcementSettingStatus3 = new AnnouncementSettingStatus("Verify", 2, 2);
        Verify = announcementSettingStatus3;
        AnnouncementSettingStatus[] announcementSettingStatusArr = {announcementSettingStatus, announcementSettingStatus2, announcementSettingStatus3};
        $VALUES = announcementSettingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(announcementSettingStatusArr);
    }

    public static AnnouncementSettingStatus valueOf(String str) {
        return (AnnouncementSettingStatus) Enum.valueOf(AnnouncementSettingStatus.class, str);
    }

    public AnnouncementSettingStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
