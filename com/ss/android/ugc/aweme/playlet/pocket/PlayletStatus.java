package com.ss.android.ugc.aweme.playlet.pocket;

import X.C1696520u8l;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PlayletStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletStatus[] $VALUES;
    public static final PlayletStatus BLACKLISTED;
    public static final C1696520u8l Companion;
    public static final PlayletStatus NORMAL;
    public static final PlayletStatus OFFLINE;

    public static EnumEntries<PlayletStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlayletStatus[] values() {
        return (PlayletStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0u8l] */
    static {
        PlayletStatus playletStatus = new PlayletStatus("NORMAL", 0);
        NORMAL = playletStatus;
        PlayletStatus playletStatus2 = new PlayletStatus("OFFLINE", 1);
        OFFLINE = playletStatus2;
        PlayletStatus playletStatus3 = new PlayletStatus("BLACKLISTED", 2);
        BLACKLISTED = playletStatus3;
        PlayletStatus[] playletStatusArr = {playletStatus, playletStatus2, playletStatus3};
        $VALUES = playletStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletStatusArr);
        Companion = new Object() { // from class: X.0u8l
        };
    }

    public static PlayletStatus valueOf(String str) {
        return (PlayletStatus) Enum.valueOf(PlayletStatus.class, str);
    }

    public PlayletStatus(String str, int i) {
    }
}
