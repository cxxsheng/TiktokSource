package com.ss.android.ugc.aweme.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JumpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpType[] $VALUES;
    public static final JumpType LOCAL_VIDEO;
    public static final JumpType REVIEW_VIDEO;

    public static EnumEntries<JumpType> getEntries() {
        return $ENTRIES;
    }

    public static JumpType[] values() {
        return (JumpType[]) $VALUES.clone();
    }

    static {
        JumpType jumpType = new JumpType("REVIEW_VIDEO", 0);
        REVIEW_VIDEO = jumpType;
        JumpType jumpType2 = new JumpType("LOCAL_VIDEO", 1);
        LOCAL_VIDEO = jumpType2;
        JumpType[] jumpTypeArr = {jumpType, jumpType2};
        $VALUES = jumpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpTypeArr);
    }

    public static JumpType valueOf(String str) {
        return (JumpType) Enum.valueOf(JumpType.class, str);
    }

    public JumpType(String str, int i) {
    }
}
