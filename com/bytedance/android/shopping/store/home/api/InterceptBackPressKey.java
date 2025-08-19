package com.bytedance.android.shopping.store.home.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class InterceptBackPressKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterceptBackPressKey[] $VALUES;
    public static final InterceptBackPressKey LEAVE_RED_PACK_KEY;
    public static final InterceptBackPressKey MALLKEY;
    public static final InterceptBackPressKey MALLPOPUPKEY;
    public final String type;

    public static EnumEntries<InterceptBackPressKey> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static InterceptBackPressKey[] values() {
        return (InterceptBackPressKey[]) $VALUES.clone();
    }

    static {
        InterceptBackPressKey interceptBackPressKey = new InterceptBackPressKey("MALLPOPUPKEY", 0, "brand_ad_popup");
        MALLPOPUPKEY = interceptBackPressKey;
        InterceptBackPressKey interceptBackPressKey2 = new InterceptBackPressKey("MALLKEY", 1, "brand_ad_justjump");
        MALLKEY = interceptBackPressKey2;
        InterceptBackPressKey interceptBackPressKey3 = new InterceptBackPressKey("LEAVE_RED_PACK_KEY", 2, "leave_red_pack");
        LEAVE_RED_PACK_KEY = interceptBackPressKey3;
        InterceptBackPressKey[] interceptBackPressKeyArr = {interceptBackPressKey, interceptBackPressKey2, interceptBackPressKey3};
        $VALUES = interceptBackPressKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptBackPressKeyArr);
    }

    public static InterceptBackPressKey valueOf(String str) {
        return (InterceptBackPressKey) Enum.valueOf(InterceptBackPressKey.class, str);
    }

    public InterceptBackPressKey(String str, int i, String str2) {
        this.type = str2;
    }
}
