package com.bytedance.android.livesdk.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LiveScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveScope[] $VALUES;
    public static final LiveScope LIVE;
    public static final LiveScope ROOM;
    public static final LiveScope SESSION;
    public final String des;

    public static EnumEntries<LiveScope> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static LiveScope[] values() {
        return (LiveScope[]) $VALUES.clone();
    }

    static {
        LiveScope liveScope = new LiveScope("LIVE", 0, "直播维度");
        LIVE = liveScope;
        LiveScope liveScope2 = new LiveScope("SESSION", 1, "内流维度");
        SESSION = liveScope2;
        LiveScope liveScope3 = new LiveScope("ROOM", 2, "单直播间维度");
        ROOM = liveScope3;
        LiveScope[] liveScopeArr = {liveScope, liveScope2, liveScope3};
        $VALUES = liveScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveScopeArr);
    }

    public static LiveScope valueOf(String str) {
        return (LiveScope) Enum.valueOf(LiveScope.class, str);
    }

    public LiveScope(String str, int i, String str2) {
        this.des = str2;
    }
}
