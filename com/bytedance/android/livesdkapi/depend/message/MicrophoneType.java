package com.bytedance.android.livesdkapi.depend.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class MicrophoneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MicrophoneType[] $VALUES;
    public static final MicrophoneType Golden;
    public static final MicrophoneType Silver;
    public static final MicrophoneType Unknown;

    public static EnumEntries<MicrophoneType> getEntries() {
        return $ENTRIES;
    }

    public static MicrophoneType[] values() {
        return (MicrophoneType[]) $VALUES.clone();
    }

    static {
        MicrophoneType microphoneType = new MicrophoneType("Unknown", 0);
        Unknown = microphoneType;
        MicrophoneType microphoneType2 = new MicrophoneType("Silver", 1);
        Silver = microphoneType2;
        MicrophoneType microphoneType3 = new MicrophoneType("Golden", 2);
        Golden = microphoneType3;
        MicrophoneType[] microphoneTypeArr = {microphoneType, microphoneType2, microphoneType3};
        $VALUES = microphoneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(microphoneTypeArr);
    }

    public static MicrophoneType valueOf(String str) {
        return (MicrophoneType) Enum.valueOf(MicrophoneType.class, str);
    }

    public MicrophoneType(String str, int i) {
    }
}
