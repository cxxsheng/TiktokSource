package com.bytedance.android.livesdk.revenue.service.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LivePlayerEffectLogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePlayerEffectLogLevel[] $VALUES;
    public static final LivePlayerEffectLogLevel LevelDebug;
    public static final LivePlayerEffectLogLevel LevelError;
    public static final LivePlayerEffectLogLevel LevelInfo;
    public static final LivePlayerEffectLogLevel LevelNone;
    public static final LivePlayerEffectLogLevel LevelVerbose;
    public static final LivePlayerEffectLogLevel LevelWarn;

    public static EnumEntries<LivePlayerEffectLogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LivePlayerEffectLogLevel[] values() {
        return (LivePlayerEffectLogLevel[]) $VALUES.clone();
    }

    static {
        LivePlayerEffectLogLevel livePlayerEffectLogLevel = new LivePlayerEffectLogLevel("LevelVerbose", 0);
        LevelVerbose = livePlayerEffectLogLevel;
        LivePlayerEffectLogLevel livePlayerEffectLogLevel2 = new LivePlayerEffectLogLevel("LevelDebug", 1);
        LevelDebug = livePlayerEffectLogLevel2;
        LivePlayerEffectLogLevel livePlayerEffectLogLevel3 = new LivePlayerEffectLogLevel("LevelInfo", 2);
        LevelInfo = livePlayerEffectLogLevel3;
        LivePlayerEffectLogLevel livePlayerEffectLogLevel4 = new LivePlayerEffectLogLevel("LevelWarn", 3);
        LevelWarn = livePlayerEffectLogLevel4;
        LivePlayerEffectLogLevel livePlayerEffectLogLevel5 = new LivePlayerEffectLogLevel("LevelError", 4);
        LevelError = livePlayerEffectLogLevel5;
        LivePlayerEffectLogLevel livePlayerEffectLogLevel6 = new LivePlayerEffectLogLevel("LevelNone", 5);
        LevelNone = livePlayerEffectLogLevel6;
        LivePlayerEffectLogLevel[] livePlayerEffectLogLevelArr = {livePlayerEffectLogLevel, livePlayerEffectLogLevel2, livePlayerEffectLogLevel3, livePlayerEffectLogLevel4, livePlayerEffectLogLevel5, livePlayerEffectLogLevel6};
        $VALUES = livePlayerEffectLogLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePlayerEffectLogLevelArr);
    }

    public static LivePlayerEffectLogLevel valueOf(String str) {
        return (LivePlayerEffectLogLevel) Enum.valueOf(LivePlayerEffectLogLevel.class, str);
    }

    public LivePlayerEffectLogLevel(String str, int i) {
    }
}
