package com.ss.android.ugc.aweme.player.sdk.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CallbackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CallbackType[] $VALUES;
    public static final CallbackType SELF_THREAD;
    public static final CallbackType SUB_THREAD;
    public static final CallbackType UI_THREAD;

    public static EnumEntries<CallbackType> getEntries() {
        return $ENTRIES;
    }

    public static CallbackType[] values() {
        return (CallbackType[]) $VALUES.clone();
    }

    static {
        CallbackType callbackType = new CallbackType("UI_THREAD", 0);
        UI_THREAD = callbackType;
        CallbackType callbackType2 = new CallbackType("SELF_THREAD", 1);
        SELF_THREAD = callbackType2;
        CallbackType callbackType3 = new CallbackType("SUB_THREAD", 2);
        SUB_THREAD = callbackType3;
        CallbackType[] callbackTypeArr = {callbackType, callbackType2, callbackType3};
        $VALUES = callbackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(callbackTypeArr);
    }

    public static CallbackType valueOf(String str) {
        return (CallbackType) Enum.valueOf(CallbackType.class, str);
    }

    public CallbackType(String str, int i) {
    }
}
