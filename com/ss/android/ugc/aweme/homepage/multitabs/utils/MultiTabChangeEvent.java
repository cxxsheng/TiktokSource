package com.ss.android.ugc.aweme.homepage.multitabs.utils;

import X.C781740Uen;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface MultiTabChangeEvent {
    void LIZ(Reason reason, C781740Uen c781740Uen);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class Reason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason DATA_PROCESS_FINISH;
        public static final Reason HOT_SWITCH;
        public static final Reason MAIN_BOTTOM_TAB_CONFIG;
        public static final Reason MAIN_TAB_CONFIG;
        public static final Reason MAIN_TAB_PIN_TOP;
        public static final Reason MAIN_TOP_BOTTOM_REPLACE;
        public static final Reason OFFLINE_TAB;
        public static final Reason USER_LOGIN;
        public final String reason;

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public final String getReason() {
            return this.reason;
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static {
            Reason reason = new Reason("MAIN_TAB_CONFIG", 0, "manual_edit");
            MAIN_TAB_CONFIG = reason;
            Reason reason2 = new Reason("MAIN_TAB_PIN_TOP", 1, "edit_top");
            MAIN_TAB_PIN_TOP = reason2;
            Reason reason3 = new Reason("MAIN_BOTTOM_TAB_CONFIG", 2, "bottom_manual_edit");
            MAIN_BOTTOM_TAB_CONFIG = reason3;
            Reason reason4 = new Reason("MAIN_TOP_BOTTOM_REPLACE", 3, "top_bottom_edit_replace");
            MAIN_TOP_BOTTOM_REPLACE = reason4;
            Reason reason5 = new Reason("USER_LOGIN", 4, "user_login");
            USER_LOGIN = reason5;
            Reason reason6 = new Reason("DATA_PROCESS_FINISH", 5, "data_process_finish");
            DATA_PROCESS_FINISH = reason6;
            Reason reason7 = new Reason("HOT_SWITCH", 6, "hot_switch");
            HOT_SWITCH = reason7;
            Reason reason8 = new Reason("OFFLINE_TAB", 7, "offline_tab");
            OFFLINE_TAB = reason8;
            Reason[] reasonArr = {reason, reason2, reason3, reason4, reason5, reason6, reason7, reason8};
            $VALUES = reasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public Reason(String str, int i, String str2) {
            this.reason = str2;
        }
    }
}
