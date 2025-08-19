package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class JumpMallMethodType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpMallMethodType[] $VALUES;
    public static final JumpMallMethodType CLICK_BUBBLE;
    public static final JumpMallMethodType CLICK_GUIDE_TAB;
    public static final JumpMallMethodType OTHERS;
    public final String jumpType;

    public static EnumEntries<JumpMallMethodType> getEntries() {
        return $ENTRIES;
    }

    public final String getJumpType() {
        return this.jumpType;
    }

    public static JumpMallMethodType[] values() {
        return (JumpMallMethodType[]) $VALUES.clone();
    }

    static {
        JumpMallMethodType jumpMallMethodType = new JumpMallMethodType("CLICK_GUIDE_TAB", 0, "click_guide_tab");
        CLICK_GUIDE_TAB = jumpMallMethodType;
        JumpMallMethodType jumpMallMethodType2 = new JumpMallMethodType("CLICK_BUBBLE", 1, "click_bubble");
        CLICK_BUBBLE = jumpMallMethodType2;
        JumpMallMethodType jumpMallMethodType3 = new JumpMallMethodType("OTHERS", 2, "others");
        OTHERS = jumpMallMethodType3;
        JumpMallMethodType[] jumpMallMethodTypeArr = {jumpMallMethodType, jumpMallMethodType2, jumpMallMethodType3};
        $VALUES = jumpMallMethodTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpMallMethodTypeArr);
    }

    public static JumpMallMethodType valueOf(String str) {
        return (JumpMallMethodType) Enum.valueOf(JumpMallMethodType.class, str);
    }

    public JumpMallMethodType(String str, int i, String str2) {
        this.jumpType = str2;
    }
}
