package com.ss.android.ugc.aweme.base.card;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes15.dex */
public final class CardLifeCycle extends QViewModel {
    public final QArchLiveData<CARD_LIFE_STATE> a = new QArchLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CARD_LIFE_STATE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CARD_LIFE_STATE[] $VALUES;
        public static final CARD_LIFE_STATE CARD_ATTACH;
        public static final CARD_LIFE_STATE CARD_DETACH;

        public static EnumEntries<CARD_LIFE_STATE> getEntries() {
            return $ENTRIES;
        }

        public static CARD_LIFE_STATE[] values() {
            return (CARD_LIFE_STATE[]) $VALUES.clone();
        }

        static {
            CARD_LIFE_STATE card_life_state = new CARD_LIFE_STATE("CARD_ATTACH", 0);
            CARD_ATTACH = card_life_state;
            CARD_LIFE_STATE card_life_state2 = new CARD_LIFE_STATE("CARD_DETACH", 1);
            CARD_DETACH = card_life_state2;
            CARD_LIFE_STATE[] card_life_stateArr = {card_life_state, card_life_state2};
            $VALUES = card_life_stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(card_life_stateArr);
        }

        public static CARD_LIFE_STATE valueOf(String str) {
            return (CARD_LIFE_STATE) Enum.valueOf(CARD_LIFE_STATE.class, str);
        }

        public CARD_LIFE_STATE(String str, int i) {
        }
    }
}
