package com.ss.android.ugc.aweme.poi.model.feed;

/* loaded from: classes32.dex */
public enum TagRateFreqLimitActionType {
    TAG_RATE_FREQ_LIMIT_ACTION_TYPE_UNKNOWN(0),
    TAG_RATE_FREQ_LIMIT_ACTION_TYPE_CLOSE(1),
    TAG_RATE_FREQ_LIMIT_ACTION_TYPE_IGNORE(2),
    TAG_RATE_FREQ_LIMIT_ACTION_TYPE_AFTER_IGNORE(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TagRateFreqLimitActionType(int i) {
        this.value = i;
    }
}
