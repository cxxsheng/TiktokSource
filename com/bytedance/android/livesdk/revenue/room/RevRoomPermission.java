package com.bytedance.android.livesdk.revenue.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RevRoomPermission {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevRoomPermission[] $VALUES;
    public static final RevRoomPermission GiftVote;

    public static EnumEntries<RevRoomPermission> getEntries() {
        return $ENTRIES;
    }

    public static RevRoomPermission[] values() {
        return (RevRoomPermission[]) $VALUES.clone();
    }

    static {
        RevRoomPermission revRoomPermission = new RevRoomPermission();
        GiftVote = revRoomPermission;
        RevRoomPermission[] revRoomPermissionArr = {revRoomPermission};
        $VALUES = revRoomPermissionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revRoomPermissionArr);
    }

    public static RevRoomPermission valueOf(String str) {
        return (RevRoomPermission) Enum.valueOf(RevRoomPermission.class, str);
    }
}
