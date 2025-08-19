package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PushSettingOpenState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PushSettingOpenState[] $VALUES;
    public static final PushSettingOpenState CLOSE_ALL;
    public static final PushSettingOpenState GROUP_ONLY;
    public static final PushSettingOpenState OPEN_ALL;
    public static final PushSettingOpenState PRIVATE_ONLY;

    public static EnumEntries<PushSettingOpenState> getEntries() {
        return $ENTRIES;
    }

    public static PushSettingOpenState[] values() {
        return (PushSettingOpenState[]) $VALUES.clone();
    }

    static {
        PushSettingOpenState pushSettingOpenState = new PushSettingOpenState("CLOSE_ALL", 0);
        CLOSE_ALL = pushSettingOpenState;
        PushSettingOpenState pushSettingOpenState2 = new PushSettingOpenState("PRIVATE_ONLY", 1);
        PRIVATE_ONLY = pushSettingOpenState2;
        PushSettingOpenState pushSettingOpenState3 = new PushSettingOpenState("GROUP_ONLY", 2);
        GROUP_ONLY = pushSettingOpenState3;
        PushSettingOpenState pushSettingOpenState4 = new PushSettingOpenState("OPEN_ALL", 3);
        OPEN_ALL = pushSettingOpenState4;
        PushSettingOpenState[] pushSettingOpenStateArr = {pushSettingOpenState, pushSettingOpenState2, pushSettingOpenState3, pushSettingOpenState4};
        $VALUES = pushSettingOpenStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pushSettingOpenStateArr);
    }

    public static PushSettingOpenState valueOf(String str) {
        return (PushSettingOpenState) Enum.valueOf(PushSettingOpenState.class, str);
    }

    public PushSettingOpenState(String str, int i) {
    }
}
