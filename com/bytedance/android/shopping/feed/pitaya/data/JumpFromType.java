package com.bytedance.android.shopping.feed.pitaya.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class JumpFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpFromType[] $VALUES;
    public static final JumpFromType GUESS_U_LIKE;
    public static final JumpFromType MAIN_CARD;
    public final String type;

    public static EnumEntries<JumpFromType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static JumpFromType[] values() {
        return (JumpFromType[]) $VALUES.clone();
    }

    static {
        JumpFromType jumpFromType = new JumpFromType("GUESS_U_LIKE", 0, "guess_u_like");
        GUESS_U_LIKE = jumpFromType;
        JumpFromType jumpFromType2 = new JumpFromType("MAIN_CARD", 1, "main_card");
        MAIN_CARD = jumpFromType2;
        JumpFromType[] jumpFromTypeArr = {jumpFromType, jumpFromType2};
        $VALUES = jumpFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpFromTypeArr);
    }

    public static JumpFromType valueOf(String str) {
        return (JumpFromType) Enum.valueOf(JumpFromType.class, str);
    }

    public JumpFromType(String str, int i, String str2) {
        this.type = str2;
    }
}
