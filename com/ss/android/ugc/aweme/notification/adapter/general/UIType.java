package com.ss.android.ugc.aweme.notification.adapter.general;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UIType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UIType[] $VALUES;
    public static final UIType CAPSULE;
    public static final UIType POP;

    public static EnumEntries<UIType> getEntries() {
        return $ENTRIES;
    }

    public static UIType[] values() {
        return (UIType[]) $VALUES.clone();
    }

    static {
        UIType uIType = new UIType("CAPSULE", 0);
        CAPSULE = uIType;
        UIType uIType2 = new UIType("POP", 1);
        POP = uIType2;
        UIType[] uITypeArr = {uIType, uIType2};
        $VALUES = uITypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uITypeArr);
    }

    public static UIType valueOf(String str) {
        return (UIType) Enum.valueOf(UIType.class, str);
    }

    public UIType(String str, int i) {
    }
}
