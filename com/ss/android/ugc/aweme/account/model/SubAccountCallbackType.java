package com.ss.android.ugc.aweme.account.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SubAccountCallbackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubAccountCallbackType[] $VALUES;
    public static final SubAccountCallbackType ADD_ACCOUNT_BTN;
    public static final SubAccountCallbackType DIALOG_DISABLE;
    public static final SubAccountCallbackType DIALOG_MANUAL_CLOSE;
    public final int type;

    public static EnumEntries<SubAccountCallbackType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SubAccountCallbackType[] values() {
        return (SubAccountCallbackType[]) $VALUES.clone();
    }

    static {
        SubAccountCallbackType subAccountCallbackType = new SubAccountCallbackType("DIALOG_DISABLE", 0, 1);
        DIALOG_DISABLE = subAccountCallbackType;
        SubAccountCallbackType subAccountCallbackType2 = new SubAccountCallbackType("ADD_ACCOUNT_BTN", 1, 2);
        ADD_ACCOUNT_BTN = subAccountCallbackType2;
        SubAccountCallbackType subAccountCallbackType3 = new SubAccountCallbackType("DIALOG_MANUAL_CLOSE", 2, 3);
        DIALOG_MANUAL_CLOSE = subAccountCallbackType3;
        SubAccountCallbackType[] subAccountCallbackTypeArr = {subAccountCallbackType, subAccountCallbackType2, subAccountCallbackType3};
        $VALUES = subAccountCallbackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subAccountCallbackTypeArr);
    }

    public static SubAccountCallbackType valueOf(String str) {
        return (SubAccountCallbackType) Enum.valueOf(SubAccountCallbackType.class, str);
    }

    public SubAccountCallbackType(String str, int i, int i2) {
        this.type = i2;
    }
}
