package com.bytedance.android.livesdkapi.paramtransfer.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LiveEntranceTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveEntranceTag[] $VALUES;
    public static final LiveEntranceTag TAG_DRAWER_IN_ROOM;
    public static final LiveEntranceTag TAG_JUMP_IN_ROOM;

    public static EnumEntries<LiveEntranceTag> getEntries() {
        return $ENTRIES;
    }

    public static LiveEntranceTag[] values() {
        return (LiveEntranceTag[]) $VALUES.clone();
    }

    static {
        LiveEntranceTag liveEntranceTag = new LiveEntranceTag("TAG_JUMP_IN_ROOM", 0);
        TAG_JUMP_IN_ROOM = liveEntranceTag;
        LiveEntranceTag liveEntranceTag2 = new LiveEntranceTag("TAG_DRAWER_IN_ROOM", 1);
        TAG_DRAWER_IN_ROOM = liveEntranceTag2;
        LiveEntranceTag[] liveEntranceTagArr = {liveEntranceTag, liveEntranceTag2};
        $VALUES = liveEntranceTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveEntranceTagArr);
    }

    public static LiveEntranceTag valueOf(String str) {
        return (LiveEntranceTag) Enum.valueOf(LiveEntranceTag.class, str);
    }

    public LiveEntranceTag(String str, int i) {
    }
}
