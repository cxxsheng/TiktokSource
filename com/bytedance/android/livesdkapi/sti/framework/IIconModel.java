package com.bytedance.android.livesdkapi.sti.framework;

import X.C1627450sLM;
import X.InterfaceC1627420sLJ;
import X.InterfaceC1627490sLQ;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IIconModel<STATE> extends InterfaceC1627420sLJ {
    STATE LIZ();

    void LIZIZ();

    InterfaceC1627490sLQ LJIIIIZZ(STATE state);

    void LJIIL(IconServiceImpl iconServiceImpl);

    int LJIILJJIL();

    void LJIJ(int i);

    C1627450sLM LJIJJ(STATE state, STATE state2);

    boolean LJJ();

    long LJJIFFI();

    void LJJII(STATE state, STATE state2, InterfaceC1627490sLQ interfaceC1627490sLQ);

    String LJJIII();

    int getIconHeight();

    int getIconWidth();

    void onAppear();

    void onClick();

    void onDestroy();

    void onEntryEvent(C1627450sLM c1627450sLM, EntryEvent entryEvent);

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
