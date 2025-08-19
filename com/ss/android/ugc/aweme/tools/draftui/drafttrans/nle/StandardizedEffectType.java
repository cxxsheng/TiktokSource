package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class StandardizedEffectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StandardizedEffectType[] $VALUES;
    public static final StandardizedEffectType AUDIO;
    public static final StandardizedEffectType NORMAL;
    public final int type;

    public static EnumEntries<StandardizedEffectType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static StandardizedEffectType[] values() {
        return (StandardizedEffectType[]) $VALUES.clone();
    }

    static {
        StandardizedEffectType standardizedEffectType = new StandardizedEffectType("NORMAL", 0, 0);
        NORMAL = standardizedEffectType;
        StandardizedEffectType standardizedEffectType2 = new StandardizedEffectType("AUDIO", 1, 1);
        AUDIO = standardizedEffectType2;
        StandardizedEffectType[] standardizedEffectTypeArr = {standardizedEffectType, standardizedEffectType2};
        $VALUES = standardizedEffectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(standardizedEffectTypeArr);
    }

    public static StandardizedEffectType valueOf(String str) {
        return (StandardizedEffectType) Enum.valueOf(StandardizedEffectType.class, str);
    }

    public StandardizedEffectType(String str, int i, int i2) {
        this.type = i2;
    }
}
