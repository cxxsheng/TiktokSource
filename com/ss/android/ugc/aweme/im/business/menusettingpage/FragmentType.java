package com.ss.android.ugc.aweme.im.business.menusettingpage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class FragmentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FragmentType[] $VALUES;
    public static final FragmentType MAIN;
    public static final FragmentType PREVIEW;
    public final int tpye;

    public static EnumEntries<FragmentType> getEntries() {
        return $ENTRIES;
    }

    public final int getTpye() {
        return this.tpye;
    }

    public static FragmentType[] values() {
        return (FragmentType[]) $VALUES.clone();
    }

    static {
        FragmentType fragmentType = new FragmentType("MAIN", 0, 1);
        MAIN = fragmentType;
        FragmentType fragmentType2 = new FragmentType("PREVIEW", 1, 2);
        PREVIEW = fragmentType2;
        FragmentType[] fragmentTypeArr = {fragmentType, fragmentType2};
        $VALUES = fragmentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fragmentTypeArr);
    }

    public static FragmentType valueOf(String str) {
        return (FragmentType) Enum.valueOf(FragmentType.class, str);
    }

    public FragmentType(String str, int i, int i2) {
        this.tpye = i2;
    }
}
