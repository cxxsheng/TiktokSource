package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class EnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterFrom[] $VALUES;
    public static final EnterFrom LITTLE_CLOUD = new EnterFrom("LITTLE_CLOUD", 0);
    public static final EnterFrom LOCAL_ALBUM = new EnterFrom("LOCAL_ALBUM", 1);
    public static final EnterFrom ALBUM_DETAIL = new EnterFrom("ALBUM_DETAIL", 2);

    public static final /* synthetic */ EnterFrom[] $values() {
        return new EnterFrom[]{LITTLE_CLOUD, LOCAL_ALBUM, ALBUM_DETAIL};
    }

    public static EnumEntries<EnterFrom> getEntries() {
        return $ENTRIES;
    }

    public static EnterFrom[] values() {
        return (EnterFrom[]) $VALUES.clone();
    }

    static {
        EnterFrom[] enterFromArr$values = $values();
        $VALUES = enterFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(enterFromArr$values);
    }

    public static EnterFrom valueOf(String str) {
        return (EnterFrom) Enum.valueOf(EnterFrom.class, str);
    }

    public EnterFrom(String str, int i) {
    }
}
