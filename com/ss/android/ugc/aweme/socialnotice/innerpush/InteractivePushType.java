package com.ss.android.ugc.aweme.socialnotice.innerpush;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InteractivePushType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractivePushType[] $VALUES;
    public static final InteractivePushType TYPE_AVATAR_CHANGE;
    public static final InteractivePushType TYPE_DEFAULT;
    public static final InteractivePushType TYPE_MATE_APPLY_NOTICE;
    public static final InteractivePushType TYPE_VISITOR_AUTHORIZATION;
    public final int type;

    public static EnumEntries<InteractivePushType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InteractivePushType[] values() {
        return (InteractivePushType[]) $VALUES.clone();
    }

    static {
        InteractivePushType interactivePushType = new InteractivePushType("TYPE_DEFAULT", 0, 0);
        TYPE_DEFAULT = interactivePushType;
        InteractivePushType interactivePushType2 = new InteractivePushType("TYPE_AVATAR_CHANGE", 1, 1);
        TYPE_AVATAR_CHANGE = interactivePushType2;
        InteractivePushType interactivePushType3 = new InteractivePushType("TYPE_VISITOR_AUTHORIZATION", 2, 2);
        TYPE_VISITOR_AUTHORIZATION = interactivePushType3;
        InteractivePushType interactivePushType4 = new InteractivePushType("TYPE_MATE_APPLY_NOTICE", 3, 3);
        TYPE_MATE_APPLY_NOTICE = interactivePushType4;
        InteractivePushType[] interactivePushTypeArr = {interactivePushType, interactivePushType2, interactivePushType3, interactivePushType4};
        $VALUES = interactivePushTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactivePushTypeArr);
    }

    public static InteractivePushType valueOf(String str) {
        return (InteractivePushType) Enum.valueOf(InteractivePushType.class, str);
    }

    public InteractivePushType(String str, int i, int i2) {
        this.type = i2;
    }
}
