package com.ss.android.ugc.aweme.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MomentPostType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPostType[] $VALUES;
    public static final MomentPostType DELETE;
    public static final MomentPostType PUBLISH;
    public final String value;

    public static EnumEntries<MomentPostType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MomentPostType[] values() {
        return (MomentPostType[]) $VALUES.clone();
    }

    static {
        MomentPostType momentPostType = new MomentPostType("PUBLISH", 0, "publish");
        PUBLISH = momentPostType;
        MomentPostType momentPostType2 = new MomentPostType("DELETE", 1, "delete");
        DELETE = momentPostType2;
        MomentPostType[] momentPostTypeArr = {momentPostType, momentPostType2};
        $VALUES = momentPostTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPostTypeArr);
    }

    public static MomentPostType valueOf(String str) {
        return (MomentPostType) Enum.valueOf(MomentPostType.class, str);
    }

    public MomentPostType(String str, int i, String str2) {
        this.value = str2;
    }
}
