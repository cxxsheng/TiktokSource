package com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RelationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelationType[] $VALUES;
    public static final RelationType CONSTRAINT_CHILD;
    public static final RelationType INDEPENDENT;

    public static EnumEntries<RelationType> getEntries() {
        return $ENTRIES;
    }

    public static RelationType[] values() {
        return (RelationType[]) $VALUES.clone();
    }

    static {
        RelationType relationType = new RelationType("INDEPENDENT", 0);
        INDEPENDENT = relationType;
        RelationType relationType2 = new RelationType("CONSTRAINT_CHILD", 1);
        CONSTRAINT_CHILD = relationType2;
        RelationType[] relationTypeArr = {relationType, relationType2};
        $VALUES = relationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relationTypeArr);
    }

    public static RelationType valueOf(String str) {
        return (RelationType) Enum.valueOf(RelationType.class, str);
    }

    public RelationType(String str, int i) {
    }
}
