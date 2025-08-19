package com.bytedance.android.livesdk.room.state;

import X.C04NP;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LiveSdkState implements C04NP {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveSdkState[] $VALUES;
    public static final LiveSdkState SDK_START_LOAD;
    public static final LiveSdkState SDK_START_LOAD_FINISH;
    public static final LiveSdkState SDK_UN_INSTALL;
    public final String des;

    public LiveSdkState() {
        throw null;
    }

    public static EnumEntries<LiveSdkState> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static LiveSdkState[] values() {
        return (LiveSdkState[]) $VALUES.clone();
    }

    static {
        LiveSdkState liveSdkState = new LiveSdkState("SDK_START_LOAD", 0, null, 1, null);
        SDK_START_LOAD = liveSdkState;
        LiveSdkState liveSdkState2 = new LiveSdkState("SDK_START_LOAD_FINISH", 1, null, 1, null);
        SDK_START_LOAD_FINISH = liveSdkState2;
        LiveSdkState liveSdkState3 = new LiveSdkState("SDK_UN_INSTALL", 2, null, 1, null);
        SDK_UN_INSTALL = liveSdkState3;
        LiveSdkState[] liveSdkStateArr = {liveSdkState, liveSdkState2, liveSdkState3};
        $VALUES = liveSdkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveSdkStateArr);
    }

    public static LiveSdkState valueOf(String str) {
        return (LiveSdkState) Enum.valueOf(LiveSdkState.class, str);
    }

    public LiveSdkState(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this.des = (i2 & 1) != 0 ? "" : str2;
    }
}
