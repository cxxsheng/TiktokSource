package com.ss.ugc.android.editor.base.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class FragmentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FragmentType[] $VALUES;
    public static final FragmentType FADE;
    public static final FragmentType SPEED;
    public static final FragmentType TRANSITION;
    public static final FragmentType VOLUME;

    public static EnumEntries<FragmentType> getEntries() {
        return $ENTRIES;
    }

    public static FragmentType[] values() {
        return (FragmentType[]) $VALUES.clone();
    }

    static {
        FragmentType fragmentType = new FragmentType("FADE", 0);
        FADE = fragmentType;
        FragmentType fragmentType2 = new FragmentType("SPEED", 1);
        SPEED = fragmentType2;
        FragmentType fragmentType3 = new FragmentType("TRANSITION", 2);
        TRANSITION = fragmentType3;
        FragmentType fragmentType4 = new FragmentType("VOLUME", 3);
        VOLUME = fragmentType4;
        FragmentType[] fragmentTypeArr = {fragmentType, fragmentType2, fragmentType3, fragmentType4};
        $VALUES = fragmentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fragmentTypeArr);
    }

    public static FragmentType valueOf(String str) {
        return (FragmentType) Enum.valueOf(FragmentType.class, str);
    }

    public FragmentType(String str, int i) {
    }
}
