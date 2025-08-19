package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class PushState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PushState[] $VALUES;
    public static final PushState HOME;
    public static final PushState NONE;
    public static final PushState SECONDARY;

    public static EnumEntries<PushState> getEntries() {
        return $ENTRIES;
    }

    public static PushState[] values() {
        return (PushState[]) $VALUES.clone();
    }

    static {
        PushState pushState = new PushState("NONE", 0);
        NONE = pushState;
        PushState pushState2 = new PushState("HOME", 1);
        HOME = pushState2;
        PushState pushState3 = new PushState("SECONDARY", 2);
        SECONDARY = pushState3;
        PushState[] pushStateArr = {pushState, pushState2, pushState3};
        $VALUES = pushStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pushStateArr);
    }

    public static PushState valueOf(String str) {
        return (PushState) Enum.valueOf(PushState.class, str);
    }

    public PushState(String str, int i) {
    }
}
