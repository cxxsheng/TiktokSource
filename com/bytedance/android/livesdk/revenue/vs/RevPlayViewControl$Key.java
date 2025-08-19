package com.bytedance.android.livesdk.revenue.vs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevPlayViewControl$Key {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevPlayViewControl$Key[] $VALUES;
    public static final RevPlayViewControl$Key GiftTray;

    public static EnumEntries<RevPlayViewControl$Key> getEntries() {
        return $ENTRIES;
    }

    public static RevPlayViewControl$Key[] values() {
        return (RevPlayViewControl$Key[]) $VALUES.clone();
    }

    static {
        RevPlayViewControl$Key revPlayViewControl$Key = new RevPlayViewControl$Key();
        GiftTray = revPlayViewControl$Key;
        RevPlayViewControl$Key[] revPlayViewControl$KeyArr = {revPlayViewControl$Key};
        $VALUES = revPlayViewControl$KeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revPlayViewControl$KeyArr);
    }

    public static RevPlayViewControl$Key valueOf(String str) {
        return (RevPlayViewControl$Key) Enum.valueOf(RevPlayViewControl$Key.class, str);
    }
}
