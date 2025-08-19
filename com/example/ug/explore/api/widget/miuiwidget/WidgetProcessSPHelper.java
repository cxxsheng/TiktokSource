package com.example.ug.explore.api.widget.miuiwidget;

import X.C441100HBh;
import X.C441110HBi;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class WidgetProcessSPHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(134));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes19.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State APP_WIDGET_DETAIL;
        public static final State BASE_ABILITY_IMAGE_OPTIMIZE_EXP;
        public static final State FEED_WIDGET_FIRST_CLICK_CHAT;
        public static final State FEED_WIDGET_FIRST_UPDATE;
        public static final State FEED_WIDGET_OAID;
        public static final State GUEST_MODE;
        public static final State HTTP_COMMON_PARAMS;
        public static final State LAST_REQUEST_TIME;
        public static final State LIVE_PLUGIN_STATE;
        public static final State LOGIN_STATE;
        public static final State MALL_MIUI_WIDGET_FIRST_UPDATE;
        public static final State MALL_MIUI_WIDGET_LAST_CLICK_TARGET;
        public static final State MALL_MIUI_WIDGET_LAST_ENTER_INSTALL_TIME;
        public static final State MALL_MIUI_WIDGET_LAST_SESSION;
        public static final State MALL_MIUI_WIDGET_LAST_SHOW_FROM;
        public static final State MALL_MIUI_WIDGET_LAST_SHOW_TIME;
        public static final State MALL_MIUI_WIDGET_LAST_SHOW_TIME_WITH_RULES;
        public static final State MALL_MIUI_WIDGET_LAST_SLOTS_CLICK_TIME;
        public static final State MALL_MIUI_WIDGET_SHOW_COUNT;
        public static final State MALL_MIUI_WIDGET_SHOW_FROM;
        public static final State MALL_WIDGET_PERIOD;
        public static final State PERSONAL_RECOMMEND_STATE;
        public static final State SDK_VERSION;
        public static final State SEARCH_ENABLE_UPDATE_BY_CLICKED;
        public static final State SEARCH_UPDATE_INTERVAL;
        public static final State SEARCH_WIDGET_GUESS_WORDS_CACHE;
        public static final State SEARCH_WIDGET_STRATEGY;
        public static final State SEARCH_WIDGET_WORDS_TO_GUESS;
        public static final State SYSTEM_GUIDE_STRATEGY;
        public static final State TASK_PAGE_MIUI_WIDGET_COIN_STATUS;
        public static final State TASK_PAGE_MIUI_WIDGET_COIN_STYLE;
        public static final State TASK_PAGE_MIUI_WIDGET_COIN_TYPE;
        public static final State TASK_PAGE_MIUI_WIDGET_INSTALL_TIME;
        public static final State TASK_PAGE_MIUI_WIDGET_LAST_REFRESH_TIME;
        public static final State TASK_PAGE_MIUI_WIDGET_LAST_REQUEST_TIME;
        public static final State TASK_PAGE_MIUI_WIDGET_REFRESH_INTERVAL;
        public static final State TEEN_MODE;
        public static final State XX_TT_TOKEN;
        public final String value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("LOGIN_STATE", 0, "login_state");
            LOGIN_STATE = state;
            State state2 = new State("TEEN_MODE", 1, "teen_mode_state");
            TEEN_MODE = state2;
            State state3 = new State("GUEST_MODE", 2, "guest_mode_state");
            GUEST_MODE = state3;
            State state4 = new State("PERSONAL_RECOMMEND_STATE", 3, "personal_recommend_on");
            PERSONAL_RECOMMEND_STATE = state4;
            State state5 = new State("LIVE_PLUGIN_STATE", 4, "live_plugin_state");
            LIVE_PLUGIN_STATE = state5;
            State state6 = new State("LAST_REQUEST_TIME", 5, "last_request_time");
            LAST_REQUEST_TIME = state6;
            State state7 = new State("SYSTEM_GUIDE_STRATEGY", 6, "system_guide_strategy");
            SYSTEM_GUIDE_STRATEGY = state7;
            State state8 = new State("APP_WIDGET_DETAIL", 7, "app_widget_detail");
            APP_WIDGET_DETAIL = state8;
            State state9 = new State("SEARCH_WIDGET_STRATEGY", 8, "search_widget_strategy");
            SEARCH_WIDGET_STRATEGY = state9;
            State state10 = new State("SEARCH_UPDATE_INTERVAL", 9, "search_update_interval");
            SEARCH_UPDATE_INTERVAL = state10;
            State state11 = new State("SEARCH_ENABLE_UPDATE_BY_CLICKED", 10, "search_enable_update_by_clicked");
            SEARCH_ENABLE_UPDATE_BY_CLICKED = state11;
            State state12 = new State("SEARCH_WIDGET_GUESS_WORDS_CACHE", 11, "search_widget_guess_words_cache");
            SEARCH_WIDGET_GUESS_WORDS_CACHE = state12;
            State state13 = new State("SEARCH_WIDGET_WORDS_TO_GUESS", 12, "search_widget_words_to_guess");
            SEARCH_WIDGET_WORDS_TO_GUESS = state13;
            State state14 = new State("HTTP_COMMON_PARAMS", 13, "http_common_params");
            HTTP_COMMON_PARAMS = state14;
            State state15 = new State("XX_TT_TOKEN", 14, "xx_tt_token");
            XX_TT_TOKEN = state15;
            State state16 = new State("SDK_VERSION", 15, "sdk_version");
            SDK_VERSION = state16;
            State state17 = new State("TASK_PAGE_MIUI_WIDGET_REFRESH_INTERVAL", 16, "task_page_miui_widget_refresh_interval");
            TASK_PAGE_MIUI_WIDGET_REFRESH_INTERVAL = state17;
            State state18 = new State("TASK_PAGE_MIUI_WIDGET_LAST_REFRESH_TIME", 17, "task_page_miui_widget_last_refresh_time");
            TASK_PAGE_MIUI_WIDGET_LAST_REFRESH_TIME = state18;
            State state19 = new State("TASK_PAGE_MIUI_WIDGET_INSTALL_TIME", 18, "task_page_miui_widget_install_time");
            TASK_PAGE_MIUI_WIDGET_INSTALL_TIME = state19;
            State state20 = new State("TASK_PAGE_MIUI_WIDGET_COIN_STATUS", 19, "task_page_miui_widget_coin_status");
            TASK_PAGE_MIUI_WIDGET_COIN_STATUS = state20;
            State state21 = new State("TASK_PAGE_MIUI_WIDGET_COIN_TYPE", 20, "task_page_miui_widget_coin_type");
            TASK_PAGE_MIUI_WIDGET_COIN_TYPE = state21;
            State state22 = new State("TASK_PAGE_MIUI_WIDGET_COIN_STYLE", 21, "task_page_miui_widget_coin_style");
            TASK_PAGE_MIUI_WIDGET_COIN_STYLE = state22;
            State state23 = new State("TASK_PAGE_MIUI_WIDGET_LAST_REQUEST_TIME", 22, "task_page_miui_widget_last_request_time");
            TASK_PAGE_MIUI_WIDGET_LAST_REQUEST_TIME = state23;
            State state24 = new State("BASE_ABILITY_IMAGE_OPTIMIZE_EXP", 23, "base_ability_image_optimize_exp");
            BASE_ABILITY_IMAGE_OPTIMIZE_EXP = state24;
            State state25 = new State("MALL_MIUI_WIDGET_FIRST_UPDATE", 24, "mall_miui_widget_first_update");
            MALL_MIUI_WIDGET_FIRST_UPDATE = state25;
            State state26 = new State("MALL_MIUI_WIDGET_LAST_ENTER_INSTALL_TIME", 25, "mall_miui_widget_last_enter_install_time");
            MALL_MIUI_WIDGET_LAST_ENTER_INSTALL_TIME = state26;
            State state27 = new State("MALL_MIUI_WIDGET_LAST_SESSION", 26, "mall_miui_widget_last_session");
            MALL_MIUI_WIDGET_LAST_SESSION = state27;
            State state28 = new State("MALL_MIUI_WIDGET_SHOW_FROM", 27, "mall_miui_widget_show_from");
            MALL_MIUI_WIDGET_SHOW_FROM = state28;
            State state29 = new State("MALL_MIUI_WIDGET_LAST_SHOW_FROM", 28, "mall_miui_widget_last_show_from");
            MALL_MIUI_WIDGET_LAST_SHOW_FROM = state29;
            State state30 = new State("MALL_MIUI_WIDGET_LAST_CLICK_TARGET", 29, "mall_miui_widget_last_click_target");
            MALL_MIUI_WIDGET_LAST_CLICK_TARGET = state30;
            State state31 = new State("MALL_MIUI_WIDGET_LAST_SLOTS_CLICK_TIME", 30, "mall_miui_widget_last_slots_click_time");
            MALL_MIUI_WIDGET_LAST_SLOTS_CLICK_TIME = state31;
            State state32 = new State("MALL_MIUI_WIDGET_LAST_SHOW_TIME", 31, " ");
            MALL_MIUI_WIDGET_LAST_SHOW_TIME = state32;
            State state33 = new State("MALL_MIUI_WIDGET_LAST_SHOW_TIME_WITH_RULES", 32, "mall_miui_widget_last_show_time_with_rules");
            MALL_MIUI_WIDGET_LAST_SHOW_TIME_WITH_RULES = state33;
            State state34 = new State("MALL_MIUI_WIDGET_SHOW_COUNT", 33, "mall_miui_widget_show_count");
            MALL_MIUI_WIDGET_SHOW_COUNT = state34;
            State state35 = new State("MALL_WIDGET_PERIOD", 34, "mall_widget_period");
            MALL_WIDGET_PERIOD = state35;
            State state36 = new State("FEED_WIDGET_OAID", 35, "feed_widget_oaid");
            FEED_WIDGET_OAID = state36;
            State state37 = new State("FEED_WIDGET_FIRST_UPDATE", 36, "feed_widget_first_update");
            FEED_WIDGET_FIRST_UPDATE = state37;
            State state38 = new State("FEED_WIDGET_FIRST_CLICK_CHAT", 37, "feed_widget_first_click_chat");
            FEED_WIDGET_FIRST_CLICK_CHAT = state38;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12, state13, state14, state15, state16, state17, state18, state19, state20, state21, state22, state23, state24, state25, state26, state27, state28, state29, state30, state31, state32, state33, state34, state35, state36, state37, state38};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static C441110HBi LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C441110HBi) value;
    }

    public static boolean LIZ(State status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return LIZJ().LIZIZ(LJI(status.getValue()), false);
    }

    public static String LIZIZ(State status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return LIZJ().LJ(LJI(status.getValue()), "");
    }

    public static String LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(State status, boolean z) {
        Intrinsics.checkNotNullParameter(status, "status");
        C441100HBh c441100HBhLIZ = LIZJ().LIZ();
        c441100HBhLIZ.LIZIZ(LJI(status.getValue()), z);
        c441100HBhLIZ.LIZ();
    }

    public static void LJ(State status, long j) {
        Intrinsics.checkNotNullParameter(status, "status");
        C441100HBh c441100HBhLIZ = LIZJ().LIZ();
        c441100HBhLIZ.LIZJ(j, LJI(status.getValue()));
        c441100HBhLIZ.LIZ();
    }

    public static void LJFF(State status, String value) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(value, "value");
        C441100HBh c441100HBhLIZ = LIZJ().LIZ();
        c441100HBhLIZ.LIZIZ.put(LJI(status.getValue()), value);
        c441100HBhLIZ.LIZ();
    }
}
