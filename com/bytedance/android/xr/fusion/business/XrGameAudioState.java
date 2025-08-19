package com.bytedance.android.xr.fusion.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XrGameAudioState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrGameAudioState[] $VALUES;
    public static final XrGameAudioState LOADED;
    public static final XrGameAudioState PAUSE;
    public static final XrGameAudioState PLAYING;
    public static final XrGameAudioState RESUME;
    public static final XrGameAudioState STOP;
    public static final XrGameAudioState UNLOAD;
    public final int value;

    public static EnumEntries<XrGameAudioState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrGameAudioState[] values() {
        return (XrGameAudioState[]) $VALUES.clone();
    }

    static {
        XrGameAudioState xrGameAudioState = new XrGameAudioState("UNLOAD", 0, 0);
        UNLOAD = xrGameAudioState;
        XrGameAudioState xrGameAudioState2 = new XrGameAudioState("LOADED", 1, 1);
        LOADED = xrGameAudioState2;
        XrGameAudioState xrGameAudioState3 = new XrGameAudioState("PLAYING", 2, 2);
        PLAYING = xrGameAudioState3;
        XrGameAudioState xrGameAudioState4 = new XrGameAudioState("RESUME", 3, 3);
        RESUME = xrGameAudioState4;
        XrGameAudioState xrGameAudioState5 = new XrGameAudioState("PAUSE", 4, 4);
        PAUSE = xrGameAudioState5;
        XrGameAudioState xrGameAudioState6 = new XrGameAudioState("STOP", 5, 5);
        STOP = xrGameAudioState6;
        XrGameAudioState[] xrGameAudioStateArr = {xrGameAudioState, xrGameAudioState2, xrGameAudioState3, xrGameAudioState4, xrGameAudioState5, xrGameAudioState6};
        $VALUES = xrGameAudioStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrGameAudioStateArr);
    }

    public static XrGameAudioState valueOf(String str) {
        return (XrGameAudioState) Enum.valueOf(XrGameAudioState.class, str);
    }

    public XrGameAudioState(String str, int i, int i2) {
        this.value = i2;
    }
}
