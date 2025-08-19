package com.ss.android.ugc.aweme.ml.video.channel.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SessionPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionPlayState[] $VALUES;
    public static final SessionPlayState COMPLETED;
    public static final SessionPlayState PAUSED;
    public static final SessionPlayState PLAYING;
    public static final SessionPlayState START;
    public static final SessionPlayState UNKNOWN;

    public static EnumEntries<SessionPlayState> getEntries() {
        return $ENTRIES;
    }

    public static SessionPlayState[] values() {
        return (SessionPlayState[]) $VALUES.clone();
    }

    static {
        SessionPlayState sessionPlayState = new SessionPlayState("START", 0);
        START = sessionPlayState;
        SessionPlayState sessionPlayState2 = new SessionPlayState("PLAYING", 1);
        PLAYING = sessionPlayState2;
        SessionPlayState sessionPlayState3 = new SessionPlayState("PAUSED", 2);
        PAUSED = sessionPlayState3;
        SessionPlayState sessionPlayState4 = new SessionPlayState("COMPLETED", 3);
        COMPLETED = sessionPlayState4;
        SessionPlayState sessionPlayState5 = new SessionPlayState("UNKNOWN", 4);
        UNKNOWN = sessionPlayState5;
        SessionPlayState[] sessionPlayStateArr = {sessionPlayState, sessionPlayState2, sessionPlayState3, sessionPlayState4, sessionPlayState5};
        $VALUES = sessionPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionPlayStateArr);
    }

    public static SessionPlayState valueOf(String str) {
        return (SessionPlayState) Enum.valueOf(SessionPlayState.class, str);
    }

    public SessionPlayState(String str, int i) {
    }
}
