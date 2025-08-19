package com.bytedance.android.livesdk.revenue.room;

import X.C17NH;
import X.C17NI;
import X.C17O1;
import X.C658270Pl8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RevLiveMode implements C17NH {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevLiveMode[] $VALUES;
    public static final RevLiveMode ACQUAINTANCE;
    public static final RevLiveMode AUDIO;
    public static final C17NI Companion;
    public static final RevLiveMode MEDIA;
    public static final RevLiveMode OFFICIAL_ACTIVITY;
    public static final RevLiveMode SCREEN_RECORD;
    public static final RevLiveMode THIRD_PARTY;
    public static final RevLiveMode UNDEFINED;
    public static final RevLiveMode VIDEO;
    public static final Function1<RevLiveMode, C17NH> mapper;

    public static EnumEntries<RevLiveMode> getEntries() {
        return $ENTRIES;
    }

    public int getIndex() {
        return ordinal();
    }

    public static RevLiveMode[] values() {
        return (RevLiveMode[]) $VALUES.clone();
    }

    @Override // X.C17NH
    public boolean isStreamingBackground() {
        return mapper.invoke(this).isStreamingBackground();
    }

    @Override // X.C17NH
    public boolean isUsingCamera() {
        return mapper.invoke(this).isUsingCamera();
    }

    @Override // X.C17NH
    public String getLogStreamingType() {
        String logStreamingType = mapper.invoke(this).getLogStreamingType();
        Intrinsics.checkNotNullExpressionValue(logStreamingType, "getLogStreamingType(...)");
        return logStreamingType;
    }

    @Override // X.C17NH
    public String getSceneName() {
        String sceneName = mapper.invoke(this).getSceneName();
        Intrinsics.checkNotNullExpressionValue(sceneName, "getSceneName(...)");
        return sceneName;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.17NI] */
    static {
        RevLiveMode revLiveMode = new RevLiveMode("VIDEO", 0);
        VIDEO = revLiveMode;
        RevLiveMode revLiveMode2 = new RevLiveMode("AUDIO", 1);
        AUDIO = revLiveMode2;
        RevLiveMode revLiveMode3 = new RevLiveMode("THIRD_PARTY", 2);
        THIRD_PARTY = revLiveMode3;
        RevLiveMode revLiveMode4 = new RevLiveMode("SCREEN_RECORD", 3);
        SCREEN_RECORD = revLiveMode4;
        RevLiveMode revLiveMode5 = new RevLiveMode("MEDIA", 4);
        MEDIA = revLiveMode5;
        RevLiveMode revLiveMode6 = new RevLiveMode("OFFICIAL_ACTIVITY", 5);
        OFFICIAL_ACTIVITY = revLiveMode6;
        RevLiveMode revLiveMode7 = new RevLiveMode("ACQUAINTANCE", 6);
        ACQUAINTANCE = revLiveMode7;
        RevLiveMode revLiveMode8 = new RevLiveMode("UNDEFINED", 7);
        UNDEFINED = revLiveMode8;
        RevLiveMode[] revLiveModeArr = {revLiveMode, revLiveMode2, revLiveMode3, revLiveMode4, revLiveMode5, revLiveMode6, revLiveMode7, revLiveMode8};
        $VALUES = revLiveModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revLiveModeArr);
        Companion = new Object() { // from class: X.17NI
        };
        mapper = new RevLiveMode$Companion$mapper$1(C658270Pl8.LIZ(C17O1.class));
    }

    public static RevLiveMode valueOf(String str) {
        return (RevLiveMode) Enum.valueOf(RevLiveMode.class, str);
    }

    public RevLiveMode(String str, int i) {
    }
}
