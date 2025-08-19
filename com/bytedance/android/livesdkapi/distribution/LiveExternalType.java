package com.bytedance.android.livesdkapi.distribution;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LiveExternalType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveExternalType[] $VALUES;
    public static final LiveExternalType Multi;
    public static final LiveExternalType Single;
    public final String type;

    public static EnumEntries<LiveExternalType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static LiveExternalType[] values() {
        return (LiveExternalType[]) $VALUES.clone();
    }

    static {
        LiveExternalType liveExternalType = new LiveExternalType("Single", 0, "single");
        Single = liveExternalType;
        LiveExternalType liveExternalType2 = new LiveExternalType("Multi", 1, "multi");
        Multi = liveExternalType2;
        LiveExternalType[] liveExternalTypeArr = {liveExternalType, liveExternalType2};
        $VALUES = liveExternalTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveExternalTypeArr);
    }

    public static LiveExternalType valueOf(String str) {
        return (LiveExternalType) Enum.valueOf(LiveExternalType.class, str);
    }

    public LiveExternalType(String str, int i, String str2) {
        this.type = str2;
    }
}
