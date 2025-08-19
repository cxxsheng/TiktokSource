package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class SwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchType[] $VALUES;
    public static final SwitchType PAGE;
    public static final SwitchType TAB;
    public final String code;

    public static EnumEntries<SwitchType> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public static SwitchType[] values() {
        return (SwitchType[]) $VALUES.clone();
    }

    static {
        SwitchType switchType = new SwitchType("PAGE", 0, "page");
        PAGE = switchType;
        SwitchType switchType2 = new SwitchType("TAB", 1, "tab");
        TAB = switchType2;
        SwitchType[] switchTypeArr = {switchType, switchType2};
        $VALUES = switchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchTypeArr);
    }

    public static SwitchType valueOf(String str) {
        return (SwitchType) Enum.valueOf(SwitchType.class, str);
    }

    public SwitchType(String str, int i, String str2) {
        this.code = str2;
    }
}
