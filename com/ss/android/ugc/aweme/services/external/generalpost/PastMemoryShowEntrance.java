package com.ss.android.ugc.aweme.services.external.generalpost;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class PastMemoryShowEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PastMemoryShowEntrance[] $VALUES;
    public final int type;
    public static final PastMemoryShowEntrance Push = new PastMemoryShowEntrance("Push", 0, 1);
    public static final PastMemoryShowEntrance FeedCard = new PastMemoryShowEntrance("FeedCard", 1, 2);
    public static final PastMemoryShowEntrance Edit = new PastMemoryShowEntrance("Edit", 2, 3);
    public static final PastMemoryShowEntrance Skylight = new PastMemoryShowEntrance("Skylight", 3, 4);
    public static final PastMemoryShowEntrance PersonalHomepage = new PastMemoryShowEntrance("PersonalHomepage", 4, 5);
    public static final PastMemoryShowEntrance Anchor = new PastMemoryShowEntrance("Anchor", 5, 6);

    public static final /* synthetic */ PastMemoryShowEntrance[] $values() {
        return new PastMemoryShowEntrance[]{Push, FeedCard, Edit, Skylight, PersonalHomepage, Anchor};
    }

    public static EnumEntries<PastMemoryShowEntrance> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PastMemoryShowEntrance[] values() {
        return (PastMemoryShowEntrance[]) $VALUES.clone();
    }

    static {
        PastMemoryShowEntrance[] pastMemoryShowEntranceArr$values = $values();
        $VALUES = pastMemoryShowEntranceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pastMemoryShowEntranceArr$values);
    }

    public static PastMemoryShowEntrance valueOf(String str) {
        return (PastMemoryShowEntrance) Enum.valueOf(PastMemoryShowEntrance.class, str);
    }

    public PastMemoryShowEntrance(String str, int i, int i2) {
        this.type = i2;
    }
}
