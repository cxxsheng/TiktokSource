package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StreamInterceptState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StreamInterceptState[] $VALUES;
    public static final StreamInterceptState AllPass;
    public static final StreamInterceptState AllStop;
    public static final StreamInterceptState Control;

    public static EnumEntries<StreamInterceptState> getEntries() {
        return $ENTRIES;
    }

    public static StreamInterceptState[] values() {
        return (StreamInterceptState[]) $VALUES.clone();
    }

    static {
        StreamInterceptState streamInterceptState = new StreamInterceptState("Control", 0);
        Control = streamInterceptState;
        StreamInterceptState streamInterceptState2 = new StreamInterceptState("AllStop", 1);
        AllStop = streamInterceptState2;
        StreamInterceptState streamInterceptState3 = new StreamInterceptState("AllPass", 2);
        AllPass = streamInterceptState3;
        StreamInterceptState[] streamInterceptStateArr = {streamInterceptState, streamInterceptState2, streamInterceptState3};
        $VALUES = streamInterceptStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(streamInterceptStateArr);
    }

    public static StreamInterceptState valueOf(String str) {
        return (StreamInterceptState) Enum.valueOf(StreamInterceptState.class, str);
    }

    public StreamInterceptState(String str, int i) {
    }
}
