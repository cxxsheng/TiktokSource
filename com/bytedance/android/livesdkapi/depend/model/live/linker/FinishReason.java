package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C302200BmB;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class FinishReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FinishReason[] $VALUES;
    public static final FinishReason AGAIN;
    public static final FinishReason COND_LIMIT;
    public static final FinishReason CUT_SHORT;
    public static final C302200BmB Companion;
    public static final FinishReason FALLBACK;
    public static final FinishReason LINKMIC_CLOSE;
    public static final FinishReason LIVE_CLOSE;
    public static final FinishReason NORMAL;
    public static final FinishReason PLAY_MODE_CONTROL;
    public static final FinishReason SCENE_CHANGED;
    public static final FinishReason UNKNOWN;
    public final int value;

    public static EnumEntries<FinishReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FinishReason[] values() {
        return (FinishReason[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0BmB] */
    static {
        FinishReason finishReason = new FinishReason("UNKNOWN", 0, 0);
        UNKNOWN = finishReason;
        FinishReason finishReason2 = new FinishReason("NORMAL", 1, 1);
        NORMAL = finishReason2;
        FinishReason finishReason3 = new FinishReason("CUT_SHORT", 2, 2);
        CUT_SHORT = finishReason3;
        FinishReason finishReason4 = new FinishReason("FALLBACK", 3, 3);
        FALLBACK = finishReason4;
        FinishReason finishReason5 = new FinishReason("SCENE_CHANGED", 4, 4);
        SCENE_CHANGED = finishReason5;
        FinishReason finishReason6 = new FinishReason("COND_LIMIT", 5, 5);
        COND_LIMIT = finishReason6;
        FinishReason finishReason7 = new FinishReason("LINKMIC_CLOSE", 6, 6);
        LINKMIC_CLOSE = finishReason7;
        FinishReason finishReason8 = new FinishReason("LIVE_CLOSE", 7, 7);
        LIVE_CLOSE = finishReason8;
        FinishReason finishReason9 = new FinishReason("PLAY_MODE_CONTROL", 8, 8);
        PLAY_MODE_CONTROL = finishReason9;
        FinishReason finishReason10 = new FinishReason("AGAIN", 9, 100);
        AGAIN = finishReason10;
        FinishReason[] finishReasonArr = {finishReason, finishReason2, finishReason3, finishReason4, finishReason5, finishReason6, finishReason7, finishReason8, finishReason9, finishReason10};
        $VALUES = finishReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(finishReasonArr);
        Companion = new Object() { // from class: X.0BmB
        };
    }

    public static FinishReason valueOf(String str) {
        return (FinishReason) Enum.valueOf(FinishReason.class, str);
    }

    public FinishReason(String str, int i, int i2) {
        this.value = i2;
    }
}
