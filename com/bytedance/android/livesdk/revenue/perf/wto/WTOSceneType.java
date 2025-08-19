package com.bytedance.android.livesdk.revenue.perf.wto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WTOSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOSceneType[] $VALUES;
    public static final WTOSceneType COMMON;
    public static final WTOSceneType CURRENT;
    public static final WTOSceneType PRELOAD;
    public final String tag;

    public static EnumEntries<WTOSceneType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOSceneType[] values() {
        return (WTOSceneType[]) $VALUES.clone();
    }

    static {
        WTOSceneType wTOSceneType = new WTOSceneType("CURRENT", 0, "CURRENT");
        CURRENT = wTOSceneType;
        WTOSceneType wTOSceneType2 = new WTOSceneType("PRELOAD", 1, "PRELOAD");
        PRELOAD = wTOSceneType2;
        WTOSceneType wTOSceneType3 = new WTOSceneType("COMMON", 2, "COMMON");
        COMMON = wTOSceneType3;
        WTOSceneType[] wTOSceneTypeArr = {wTOSceneType, wTOSceneType2, wTOSceneType3};
        $VALUES = wTOSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOSceneTypeArr);
    }

    public static WTOSceneType valueOf(String str) {
        return (WTOSceneType) Enum.valueOf(WTOSceneType.class, str);
    }

    public WTOSceneType(String str, int i, String str2) {
        this.tag = str2;
    }
}
