package com.ss.android.ugc.aweme.poi.virgo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class VirgoCharacterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VirgoCharacterType[] $VALUES;
    public static final VirgoCharacterType IES;
    public static final VirgoCharacterType Opti;
    public static final VirgoCharacterType Pitaya;
    public static final VirgoCharacterType Smart;

    public static EnumEntries<VirgoCharacterType> getEntries() {
        return $ENTRIES;
    }

    public static VirgoCharacterType[] values() {
        return (VirgoCharacterType[]) $VALUES.clone();
    }

    static {
        VirgoCharacterType virgoCharacterType = new VirgoCharacterType("Opti", 0);
        Opti = virgoCharacterType;
        VirgoCharacterType virgoCharacterType2 = new VirgoCharacterType("IES", 1);
        IES = virgoCharacterType2;
        VirgoCharacterType virgoCharacterType3 = new VirgoCharacterType("Pitaya", 2);
        Pitaya = virgoCharacterType3;
        VirgoCharacterType virgoCharacterType4 = new VirgoCharacterType("Smart", 3);
        Smart = virgoCharacterType4;
        VirgoCharacterType[] virgoCharacterTypeArr = {virgoCharacterType, virgoCharacterType2, virgoCharacterType3, virgoCharacterType4};
        $VALUES = virgoCharacterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(virgoCharacterTypeArr);
    }

    public static VirgoCharacterType valueOf(String str) {
        return (VirgoCharacterType) Enum.valueOf(VirgoCharacterType.class, str);
    }

    public VirgoCharacterType(String str, int i) {
    }
}
