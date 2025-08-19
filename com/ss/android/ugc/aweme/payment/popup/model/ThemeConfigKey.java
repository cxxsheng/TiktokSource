package com.ss.android.ugc.aweme.payment.popup.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ThemeConfigKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemeConfigKey[] $VALUES;
    public static final ThemeConfigKey entertainment_bill;
    public static final ThemeConfigKey playletCenter;
    public static final ThemeConfigKey playlet_category;
    public static final ThemeConfigKey playlet_conpon_package;
    public static final ThemeConfigKey playlet_red_envelope;
    public final String key;

    public static EnumEntries<ThemeConfigKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ThemeConfigKey[] values() {
        return (ThemeConfigKey[]) $VALUES.clone();
    }

    static {
        ThemeConfigKey themeConfigKey = new ThemeConfigKey("playletCenter", 0, "playlet_center");
        playletCenter = themeConfigKey;
        ThemeConfigKey themeConfigKey2 = new ThemeConfigKey("playlet_category", 1, "playlet_category");
        playlet_category = themeConfigKey2;
        ThemeConfigKey themeConfigKey3 = new ThemeConfigKey("entertainment_bill", 2, "entertainment_bill");
        entertainment_bill = themeConfigKey3;
        ThemeConfigKey themeConfigKey4 = new ThemeConfigKey("playlet_conpon_package", 3, "playlet_conpon_package");
        playlet_conpon_package = themeConfigKey4;
        ThemeConfigKey themeConfigKey5 = new ThemeConfigKey("playlet_red_envelope", 4, "playlet_red_envelope");
        playlet_red_envelope = themeConfigKey5;
        ThemeConfigKey[] themeConfigKeyArr = {themeConfigKey, themeConfigKey2, themeConfigKey3, themeConfigKey4, themeConfigKey5};
        $VALUES = themeConfigKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themeConfigKeyArr);
    }

    public static ThemeConfigKey valueOf(String str) {
        return (ThemeConfigKey) Enum.valueOf(ThemeConfigKey.class, str);
    }

    public ThemeConfigKey(String str, int i, String str2) {
        this.key = str2;
    }
}
