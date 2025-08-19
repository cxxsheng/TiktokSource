package com.bytedance.ies.ugc.nunki.pythia;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JudgeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JudgeType[] $VALUES;
    public static final JudgeType INSTANT;
    public static final JudgeType RECENT;
    public static final JudgeType STABLE;
    public final int value;

    public static EnumEntries<JudgeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static JudgeType[] values() {
        return (JudgeType[]) $VALUES.clone();
    }

    static {
        JudgeType judgeType = new JudgeType("INSTANT", 0, 1);
        INSTANT = judgeType;
        JudgeType judgeType2 = new JudgeType("RECENT", 1, 2);
        RECENT = judgeType2;
        JudgeType judgeType3 = new JudgeType("STABLE", 2, 3);
        STABLE = judgeType3;
        JudgeType[] judgeTypeArr = {judgeType, judgeType2, judgeType3};
        $VALUES = judgeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(judgeTypeArr);
    }

    public static JudgeType valueOf(String str) {
        return (JudgeType) Enum.valueOf(JudgeType.class, str);
    }

    public JudgeType(String str, int i, int i2) {
        this.value = i2;
    }
}
