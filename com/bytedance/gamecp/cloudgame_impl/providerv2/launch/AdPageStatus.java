package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AdPageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdPageStatus[] $VALUES;
    public static final AdPageStatus CLOSE;
    public static final AdPageStatus PLAYING;
    public static final AdPageStatus PLAYING_COUNT_DOWN;

    public static EnumEntries<AdPageStatus> getEntries() {
        return $ENTRIES;
    }

    public static AdPageStatus[] values() {
        return (AdPageStatus[]) $VALUES.clone();
    }

    static {
        AdPageStatus adPageStatus = new AdPageStatus("CLOSE", 0);
        CLOSE = adPageStatus;
        AdPageStatus adPageStatus2 = new AdPageStatus("PLAYING", 1);
        PLAYING = adPageStatus2;
        AdPageStatus adPageStatus3 = new AdPageStatus("PLAYING_COUNT_DOWN", 2);
        PLAYING_COUNT_DOWN = adPageStatus3;
        AdPageStatus[] adPageStatusArr = {adPageStatus, adPageStatus2, adPageStatus3};
        $VALUES = adPageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adPageStatusArr);
    }

    public static AdPageStatus valueOf(String str) {
        return (AdPageStatus) Enum.valueOf(AdPageStatus.class, str);
    }

    public AdPageStatus(String str, int i) {
    }
}
