package com.ss.android.ugc.pendant.normalize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class NormalizedConstants$Mob$BarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalizedConstants$Mob$BarType[] $VALUES;
    public static final NormalizedConstants$Mob$BarType ACQUISITION;
    public static final NormalizedConstants$Mob$BarType CAPSULE;
    public static final NormalizedConstants$Mob$BarType NOTICE;
    public final String type;

    public static EnumEntries<NormalizedConstants$Mob$BarType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static NormalizedConstants$Mob$BarType[] values() {
        return (NormalizedConstants$Mob$BarType[]) $VALUES.clone();
    }

    static {
        NormalizedConstants$Mob$BarType normalizedConstants$Mob$BarType = new NormalizedConstants$Mob$BarType("ACQUISITION", 0, "acquisition");
        ACQUISITION = normalizedConstants$Mob$BarType;
        NormalizedConstants$Mob$BarType normalizedConstants$Mob$BarType2 = new NormalizedConstants$Mob$BarType("NOTICE", 1, "notice");
        NOTICE = normalizedConstants$Mob$BarType2;
        NormalizedConstants$Mob$BarType normalizedConstants$Mob$BarType3 = new NormalizedConstants$Mob$BarType("CAPSULE", 2, "capsule");
        CAPSULE = normalizedConstants$Mob$BarType3;
        NormalizedConstants$Mob$BarType[] normalizedConstants$Mob$BarTypeArr = {normalizedConstants$Mob$BarType, normalizedConstants$Mob$BarType2, normalizedConstants$Mob$BarType3};
        $VALUES = normalizedConstants$Mob$BarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalizedConstants$Mob$BarTypeArr);
    }

    public static NormalizedConstants$Mob$BarType valueOf(String str) {
        return (NormalizedConstants$Mob$BarType) Enum.valueOf(NormalizedConstants$Mob$BarType.class, str);
    }

    public NormalizedConstants$Mob$BarType(String str, int i, String str2) {
        this.type = str2;
    }
}
