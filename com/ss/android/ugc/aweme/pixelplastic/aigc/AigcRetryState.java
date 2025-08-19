package com.ss.android.ugc.aweme.pixelplastic.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcRetryState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcRetryState[] $VALUES;
    public static final AigcRetryState CAN_RETRY_AIGC_REQUEST;
    public static final AigcRetryState SDK_ERROR_NO_RETRY;
    public final int value;

    public static EnumEntries<AigcRetryState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcRetryState[] values() {
        return (AigcRetryState[]) $VALUES.clone();
    }

    static {
        AigcRetryState aigcRetryState = new AigcRetryState("CAN_RETRY_AIGC_REQUEST", 0, 1);
        CAN_RETRY_AIGC_REQUEST = aigcRetryState;
        AigcRetryState aigcRetryState2 = new AigcRetryState("SDK_ERROR_NO_RETRY", 1, 2);
        SDK_ERROR_NO_RETRY = aigcRetryState2;
        AigcRetryState[] aigcRetryStateArr = {aigcRetryState, aigcRetryState2};
        $VALUES = aigcRetryStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcRetryStateArr);
    }

    public static AigcRetryState valueOf(String str) {
        return (AigcRetryState) Enum.valueOf(AigcRetryState.class, str);
    }

    public AigcRetryState(String str, int i, int i2) {
        this.value = i2;
    }
}
