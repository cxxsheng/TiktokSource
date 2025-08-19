package com.ss.android.ugc.aweme.apibean.miniluna.idl;

import X.C0PHW;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class PlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayType[] $VALUES;
    public static final PlayType AUDIO;
    public static final C0PHW Companion;
    public static final PlayType VIDEO;
    public final String value;

    public static EnumEntries<PlayType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlayType[] values() {
        return (PlayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PHW] */
    static {
        PlayType playType = new PlayType("AUDIO", 0, "audio");
        AUDIO = playType;
        PlayType playType2 = new PlayType("VIDEO", 1, UGCMonitor.TYPE_VIDEO);
        VIDEO = playType2;
        PlayType[] playTypeArr = {playType, playType2};
        $VALUES = playTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playTypeArr);
        Companion = new Object() { // from class: X.0PHW
        };
    }

    public static PlayType valueOf(String str) {
        return (PlayType) Enum.valueOf(PlayType.class, str);
    }

    public PlayType(String str, int i, String str2) {
        this.value = str2;
    }
}
