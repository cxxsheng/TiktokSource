package com.ss.android.ugc.aweme.innerpush.api.banner;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class MobExtraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobExtraType[] $VALUES;
    public static final MobExtraType GENERAL = new MobExtraType("GENERAL", 0);
    public static final MobExtraType SHOW = new MobExtraType("SHOW", 1);
    public static final MobExtraType CLICK = new MobExtraType("CLICK", 2);
    public static final MobExtraType CLICK_DETAIL = new MobExtraType("CLICK_DETAIL", 3);
    public static final MobExtraType CLICK_OTHERS = new MobExtraType("CLICK_OTHERS", 4);
    public static final MobExtraType SLIDE_UP = new MobExtraType("SLIDE_UP", 5);
    public static final MobExtraType CLOSE = new MobExtraType("CLOSE", 6);

    public static final /* synthetic */ MobExtraType[] $values() {
        return new MobExtraType[]{GENERAL, SHOW, CLICK, CLICK_DETAIL, CLICK_OTHERS, SLIDE_UP, CLOSE};
    }

    public static EnumEntries<MobExtraType> getEntries() {
        return $ENTRIES;
    }

    public static MobExtraType[] values() {
        return (MobExtraType[]) $VALUES.clone();
    }

    static {
        MobExtraType[] mobExtraTypeArr$values = $values();
        $VALUES = mobExtraTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mobExtraTypeArr$values);
    }

    public static MobExtraType valueOf(String str) {
        return (MobExtraType) Enum.valueOf(MobExtraType.class, str);
    }

    public MobExtraType(String str, int i) {
    }
}
