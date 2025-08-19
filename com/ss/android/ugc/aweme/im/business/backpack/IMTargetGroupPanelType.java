package com.ss.android.ugc.aweme.im.business.backpack;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class IMTargetGroupPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMTargetGroupPanelType[] $VALUES;
    public static final IMTargetGroupPanelType CREATE_GROUP;
    public static final IMTargetGroupPanelType F2F;
    public static final IMTargetGroupPanelType SELECT_GROUP;
    public final String value;

    public static EnumEntries<IMTargetGroupPanelType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static IMTargetGroupPanelType[] values() {
        return (IMTargetGroupPanelType[]) $VALUES.clone();
    }

    static {
        IMTargetGroupPanelType iMTargetGroupPanelType = new IMTargetGroupPanelType("F2F", 0, "f2f");
        F2F = iMTargetGroupPanelType;
        IMTargetGroupPanelType iMTargetGroupPanelType2 = new IMTargetGroupPanelType("CREATE_GROUP", 1, "create_group");
        CREATE_GROUP = iMTargetGroupPanelType2;
        IMTargetGroupPanelType iMTargetGroupPanelType3 = new IMTargetGroupPanelType("SELECT_GROUP", 2, "select_group");
        SELECT_GROUP = iMTargetGroupPanelType3;
        IMTargetGroupPanelType[] iMTargetGroupPanelTypeArr = {iMTargetGroupPanelType, iMTargetGroupPanelType2, iMTargetGroupPanelType3};
        $VALUES = iMTargetGroupPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMTargetGroupPanelTypeArr);
    }

    public static IMTargetGroupPanelType valueOf(String str) {
        return (IMTargetGroupPanelType) Enum.valueOf(IMTargetGroupPanelType.class, str);
    }

    public IMTargetGroupPanelType(String str, int i, String str2) {
        this.value = str2;
    }
}
