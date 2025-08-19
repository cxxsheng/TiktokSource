package com.bytedance.android.livesdkapi.room.handler.viewinterface.sti;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class IExternalEntryEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IExternalEntryEvent[] $VALUES;
    public static final IExternalEntryEvent End;
    public static final IExternalEntryEvent Skip;
    public static final IExternalEntryEvent Start;

    public static EnumEntries<IExternalEntryEvent> getEntries() {
        return $ENTRIES;
    }

    public static IExternalEntryEvent[] values() {
        return (IExternalEntryEvent[]) $VALUES.clone();
    }

    static {
        IExternalEntryEvent iExternalEntryEvent = new IExternalEntryEvent("Start", 0);
        Start = iExternalEntryEvent;
        IExternalEntryEvent iExternalEntryEvent2 = new IExternalEntryEvent("End", 1);
        End = iExternalEntryEvent2;
        IExternalEntryEvent iExternalEntryEvent3 = new IExternalEntryEvent("Skip", 2);
        Skip = iExternalEntryEvent3;
        IExternalEntryEvent[] iExternalEntryEventArr = {iExternalEntryEvent, iExternalEntryEvent2, iExternalEntryEvent3};
        $VALUES = iExternalEntryEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iExternalEntryEventArr);
    }

    public static IExternalEntryEvent valueOf(String str) {
        return (IExternalEntryEvent) Enum.valueOf(IExternalEntryEvent.class, str);
    }

    public IExternalEntryEvent(String str, int i) {
    }
}
