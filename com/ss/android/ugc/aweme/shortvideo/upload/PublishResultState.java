package com.ss.android.ugc.aweme.shortvideo.upload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PublishResultState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishResultState[] $VALUES;
    public static final PublishResultState CANCEL;
    public static final PublishResultState FAILED;
    public static final PublishResultState SUCCESS;

    public static EnumEntries<PublishResultState> getEntries() {
        return $ENTRIES;
    }

    public static PublishResultState[] values() {
        return (PublishResultState[]) $VALUES.clone();
    }

    static {
        PublishResultState publishResultState = new PublishResultState("SUCCESS", 0);
        SUCCESS = publishResultState;
        PublishResultState publishResultState2 = new PublishResultState("FAILED", 1);
        FAILED = publishResultState2;
        PublishResultState publishResultState3 = new PublishResultState("CANCEL", 2);
        CANCEL = publishResultState3;
        PublishResultState[] publishResultStateArr = {publishResultState, publishResultState2, publishResultState3};
        $VALUES = publishResultStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishResultStateArr);
    }

    public static PublishResultState valueOf(String str) {
        return (PublishResultState) Enum.valueOf(PublishResultState.class, str);
    }

    public PublishResultState(String str, int i) {
    }
}
