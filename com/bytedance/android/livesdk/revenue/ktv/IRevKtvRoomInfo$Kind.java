package com.bytedance.android.livesdk.revenue.ktv;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IRevKtvRoomInfo$Kind {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IRevKtvRoomInfo$Kind[] $VALUES;
    public static final IRevKtvRoomInfo$Kind CountDown;
    public static final IRevKtvRoomInfo$Kind Idle;
    public static final IRevKtvRoomInfo$Kind Paused;
    public static final IRevKtvRoomInfo$Kind Singing;

    public static EnumEntries<IRevKtvRoomInfo$Kind> getEntries() {
        return $ENTRIES;
    }

    public static IRevKtvRoomInfo$Kind[] values() {
        return (IRevKtvRoomInfo$Kind[]) $VALUES.clone();
    }

    static {
        IRevKtvRoomInfo$Kind iRevKtvRoomInfo$Kind = new IRevKtvRoomInfo$Kind("Idle", 0);
        Idle = iRevKtvRoomInfo$Kind;
        IRevKtvRoomInfo$Kind iRevKtvRoomInfo$Kind2 = new IRevKtvRoomInfo$Kind("CountDown", 1);
        CountDown = iRevKtvRoomInfo$Kind2;
        IRevKtvRoomInfo$Kind iRevKtvRoomInfo$Kind3 = new IRevKtvRoomInfo$Kind("Singing", 2);
        Singing = iRevKtvRoomInfo$Kind3;
        IRevKtvRoomInfo$Kind iRevKtvRoomInfo$Kind4 = new IRevKtvRoomInfo$Kind("Paused", 3);
        Paused = iRevKtvRoomInfo$Kind4;
        IRevKtvRoomInfo$Kind[] iRevKtvRoomInfo$KindArr = {iRevKtvRoomInfo$Kind, iRevKtvRoomInfo$Kind2, iRevKtvRoomInfo$Kind3, iRevKtvRoomInfo$Kind4};
        $VALUES = iRevKtvRoomInfo$KindArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iRevKtvRoomInfo$KindArr);
    }

    public static IRevKtvRoomInfo$Kind valueOf(String str) {
        return (IRevKtvRoomInfo$Kind) Enum.valueOf(IRevKtvRoomInfo$Kind.class, str);
    }

    public IRevKtvRoomInfo$Kind(String str, int i) {
    }
}
