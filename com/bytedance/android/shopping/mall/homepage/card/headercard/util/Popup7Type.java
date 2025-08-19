package com.bytedance.android.shopping.mall.homepage.card.headercard.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class Popup7Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Popup7Type[] $VALUES;
    public static final Popup7Type Seckill;
    public static final Popup7Type Subsidy;
    public final String value;

    public static EnumEntries<Popup7Type> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Popup7Type[] values() {
        return (Popup7Type[]) $VALUES.clone();
    }

    static {
        Popup7Type popup7Type = new Popup7Type("Seckill", 0, "seckill");
        Seckill = popup7Type;
        Popup7Type popup7Type2 = new Popup7Type("Subsidy", 1, "subsidy");
        Subsidy = popup7Type2;
        Popup7Type[] popup7TypeArr = {popup7Type, popup7Type2};
        $VALUES = popup7TypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popup7TypeArr);
    }

    public static Popup7Type valueOf(String str) {
        return (Popup7Type) Enum.valueOf(Popup7Type.class, str);
    }

    public Popup7Type(String str, int i, String str2) {
        this.value = str2;
    }
}
