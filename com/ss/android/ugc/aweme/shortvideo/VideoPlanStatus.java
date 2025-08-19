package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VideoPlanStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoPlanStatus[] $VALUES;
    public static final VideoPlanStatus APPLYING;
    public static final VideoPlanStatus DEFAULT;
    public static final VideoPlanStatus JOINED;
    public static final VideoPlanStatus NOT_JOINED;
    public final int value;

    public static EnumEntries<VideoPlanStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoPlanStatus[] values() {
        return (VideoPlanStatus[]) $VALUES.clone();
    }

    static {
        VideoPlanStatus videoPlanStatus = new VideoPlanStatus("DEFAULT", 0, 0);
        DEFAULT = videoPlanStatus;
        VideoPlanStatus videoPlanStatus2 = new VideoPlanStatus("JOINED", 1, 1);
        JOINED = videoPlanStatus2;
        VideoPlanStatus videoPlanStatus3 = new VideoPlanStatus("APPLYING", 2, 2);
        APPLYING = videoPlanStatus3;
        VideoPlanStatus videoPlanStatus4 = new VideoPlanStatus("NOT_JOINED", 3, 3);
        NOT_JOINED = videoPlanStatus4;
        VideoPlanStatus[] videoPlanStatusArr = {videoPlanStatus, videoPlanStatus2, videoPlanStatus3, videoPlanStatus4};
        $VALUES = videoPlanStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoPlanStatusArr);
    }

    public static VideoPlanStatus valueOf(String str) {
        return (VideoPlanStatus) Enum.valueOf(VideoPlanStatus.class, str);
    }

    public VideoPlanStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
