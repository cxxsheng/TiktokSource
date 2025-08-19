package com.bytedance.android.livesdk.revenue.sti;

import X.C1627780sLt;
import X.C1627830sLy;
import X.InterfaceC21071517Re;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IRevIconModel<STATE> {
    STATE LIZ();

    void LIZIZ();

    InterfaceC21071517Re LJIIIIZZ(STATE state);

    int LJIILJJIL();

    void LJIJ(int i);

    C1627830sLy LJIJJ(STATE state, STATE state2);

    void LJJ(C1627780sLt c1627780sLt);

    void LJJIFFI(STATE state, STATE state2, InterfaceC21071517Re interfaceC21071517Re);

    int getIconHeight();

    int getIconWidth();

    void onAppear();

    void onClick();

    void onDestroy();

    void onEntryEvent(C1627830sLy c1627830sLy, EntryEvent entryEvent);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EntryEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EntryEvent[] $VALUES;
        public static final EntryEvent End;
        public static final EntryEvent Skip;
        public static final EntryEvent Start;

        public static EnumEntries<EntryEvent> getEntries() {
            return $ENTRIES;
        }

        public static EntryEvent[] values() {
            return (EntryEvent[]) $VALUES.clone();
        }

        static {
            EntryEvent entryEvent = new EntryEvent("Start", 0);
            Start = entryEvent;
            EntryEvent entryEvent2 = new EntryEvent("End", 1);
            End = entryEvent2;
            EntryEvent entryEvent3 = new EntryEvent("Skip", 2);
            Skip = entryEvent3;
            EntryEvent[] entryEventArr = {entryEvent, entryEvent2, entryEvent3};
            $VALUES = entryEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(entryEventArr);
        }

        public static EntryEvent valueOf(String str) {
            return (EntryEvent) Enum.valueOf(EntryEvent.class, str);
        }

        public EntryEvent(String str, int i) {
        }
    }
}
