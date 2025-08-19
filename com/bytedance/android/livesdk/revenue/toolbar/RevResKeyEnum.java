package com.bytedance.android.livesdk.revenue.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevResKeyEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevResKeyEnum[] $VALUES;
    public static final RevResKeyEnum GUIDE_ANIM_ICON;
    public static final RevResKeyEnum INTRO_CARD_HIDE_ANIM;
    public static final RevResKeyEnum INTRO_CARD_SHOW_ANIM;
    public static final RevResKeyEnum STATIC_ICON;
    public final String key;

    public static EnumEntries<RevResKeyEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static RevResKeyEnum[] values() {
        return (RevResKeyEnum[]) $VALUES.clone();
    }

    static {
        RevResKeyEnum revResKeyEnum = new RevResKeyEnum("STATIC_ICON", 0, "static");
        STATIC_ICON = revResKeyEnum;
        RevResKeyEnum revResKeyEnum2 = new RevResKeyEnum("GUIDE_ANIM_ICON", 1, "guide_anim");
        GUIDE_ANIM_ICON = revResKeyEnum2;
        RevResKeyEnum revResKeyEnum3 = new RevResKeyEnum("INTRO_CARD_SHOW_ANIM", 2, "intro_card_show_anim");
        INTRO_CARD_SHOW_ANIM = revResKeyEnum3;
        RevResKeyEnum revResKeyEnum4 = new RevResKeyEnum("INTRO_CARD_HIDE_ANIM", 3, "intro_card_hide_anim");
        INTRO_CARD_HIDE_ANIM = revResKeyEnum4;
        RevResKeyEnum[] revResKeyEnumArr = {revResKeyEnum, revResKeyEnum2, revResKeyEnum3, revResKeyEnum4};
        $VALUES = revResKeyEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revResKeyEnumArr);
    }

    public static RevResKeyEnum valueOf(String str) {
        return (RevResKeyEnum) Enum.valueOf(RevResKeyEnum.class, str);
    }

    public RevResKeyEnum(String str, int i, String str2) {
        this.key = str2;
    }
}
