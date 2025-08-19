package com.ss.android.ugc.aweme.setting.search;

import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SettingSearchRootSectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SettingSearchRootSectionType[] $VALUES;
    public static final SettingSearchRootSectionType ABOUT;
    public static final SettingSearchRootSectionType ACCOUNT;
    public static final SettingSearchRootSectionType GENERAL;
    public final String value;

    public static EnumEntries<SettingSearchRootSectionType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SettingSearchRootSectionType[] values() {
        return (SettingSearchRootSectionType[]) $VALUES.clone();
    }

    static {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117efb);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        SettingSearchRootSectionType settingSearchRootSectionType = new SettingSearchRootSectionType("ACCOUNT", 0, strLJFF);
        ACCOUNT = settingSearchRootSectionType;
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f117efc);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        SettingSearchRootSectionType settingSearchRootSectionType2 = new SettingSearchRootSectionType("GENERAL", 1, strLJFF2);
        GENERAL = settingSearchRootSectionType2;
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f117efa);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        SettingSearchRootSectionType settingSearchRootSectionType3 = new SettingSearchRootSectionType("ABOUT", 2, strLJFF3);
        ABOUT = settingSearchRootSectionType3;
        SettingSearchRootSectionType[] settingSearchRootSectionTypeArr = {settingSearchRootSectionType, settingSearchRootSectionType2, settingSearchRootSectionType3};
        $VALUES = settingSearchRootSectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(settingSearchRootSectionTypeArr);
    }

    public static SettingSearchRootSectionType valueOf(String str) {
        return (SettingSearchRootSectionType) Enum.valueOf(SettingSearchRootSectionType.class, str);
    }

    public SettingSearchRootSectionType(String str, int i, String str2) {
        this.value = str2;
    }
}
