package com.bytedance.android.livesdk.revenue.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevSkinConstants {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevSkinConstants[] $VALUES;
    public static final RevSkinConstants BackUpBorder;
    public static final RevSkinConstants Gift;
    public final int value;

    public static EnumEntries<RevSkinConstants> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RevSkinConstants[] values() {
        return (RevSkinConstants[]) $VALUES.clone();
    }

    static {
        RevSkinConstants revSkinConstants = new RevSkinConstants("Gift", 0, 3);
        Gift = revSkinConstants;
        RevSkinConstants revSkinConstants2 = new RevSkinConstants("BackUpBorder", 1, 12);
        BackUpBorder = revSkinConstants2;
        RevSkinConstants[] revSkinConstantsArr = {revSkinConstants, revSkinConstants2};
        $VALUES = revSkinConstantsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revSkinConstantsArr);
    }

    public static RevSkinConstants valueOf(String str) {
        return (RevSkinConstants) Enum.valueOf(RevSkinConstants.class, str);
    }

    public RevSkinConstants(String str, int i, int i2) {
        this.value = i2;
    }
}
