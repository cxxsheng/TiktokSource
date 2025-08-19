package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ConfType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfType[] $VALUES;
    public static final ConfType CONVSETTING;
    public static final ConfType DYNAMIC_STRATEGY_ACB;
    public static final ConfType DYNAMIC_STRATEGY_PANEL;
    public static final ConfType MENU;
    public static final ConfType MENU_NEW;
    public static final ConfType PANEL;
    public static final ConfType PANEL_NEW;
    public static final ConfType SERVICE_ACB;
    public final int type;

    public static EnumEntries<ConfType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ConfType[] values() {
        return (ConfType[]) $VALUES.clone();
    }

    static {
        ConfType confType = new ConfType("PANEL", 0, 1);
        PANEL = confType;
        ConfType confType2 = new ConfType("MENU", 1, 2);
        MENU = confType2;
        ConfType confType3 = new ConfType("CONVSETTING", 2, 3);
        CONVSETTING = confType3;
        ConfType confType4 = new ConfType("MENU_NEW", 3, 4);
        MENU_NEW = confType4;
        ConfType confType5 = new ConfType("PANEL_NEW", 4, 5);
        PANEL_NEW = confType5;
        ConfType confType6 = new ConfType("SERVICE_ACB", 5, 6);
        SERVICE_ACB = confType6;
        ConfType confType7 = new ConfType("DYNAMIC_STRATEGY_ACB", 6, 7);
        DYNAMIC_STRATEGY_ACB = confType7;
        ConfType confType8 = new ConfType("DYNAMIC_STRATEGY_PANEL", 7, 8);
        DYNAMIC_STRATEGY_PANEL = confType8;
        ConfType[] confTypeArr = {confType, confType2, confType3, confType4, confType5, confType6, confType7, confType8};
        $VALUES = confTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(confTypeArr);
    }

    public static ConfType valueOf(String str) {
        return (ConfType) Enum.valueOf(ConfType.class, str);
    }

    public ConfType(String str, int i, int i2) {
        this.type = i2;
    }
}
