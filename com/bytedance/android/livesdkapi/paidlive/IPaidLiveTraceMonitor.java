package com.bytedance.android.livesdkapi.paidlive;

import X.C07V7;
import X.C0ZV8;
import X.C2386281IMt;
import X.C2386291IMu;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

/* loaded from: classes16.dex */
public interface IPaidLiveTraceMonitor {
    public static final C0ZV8 LIZ = C0ZV8.LIZ;

    @Target(allowedTargets = {AnnotationTarget.PROPERTY})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes49.dex */
    public @interface PRIORITY {
        public static final C2386281IMt Companion = new Object() { // from class: X.1IMt
        };

        String priority();
    }

    @Target(allowedTargets = {AnnotationTarget.PROPERTY})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes49.dex */
    public @interface SCENE {
        public static final C2386291IMu Companion = new Object() { // from class: X.1IMu
        };

        String scene();
    }

    /* loaded from: classes34.dex */
    public @interface SERVICE {
        public static final C07V7 Companion = C07V7.LIZ;
        public static final String PAIDLIVE_ANCHOR_ENTRANCE_CLICK = "paidlive_anchor_entrance_click";
        public static final String PAIDLIVE_ANCHOR_ENTRANCE_SHOW = "paidlive_anchor_entrance_show";
        public static final String PAIDLIVE_ANCHOR_RECALL_SHOW = "paidlive_anchor_recall_show";
        public static final String PAIDLIVE_ANCHOR_TICKET_INFO_UPDATE = "paidlive_anchor_ticket_info_update";
        public static final String PAIDLIVE_ANCHOR_TICKET_SCHEMA_ENTER = "paidlive_anchor_ticket_schema_enter";
        public static final String PAIDLIVE_ANCHOR_VISIBLITY_CHANGE_TO_PAID = "paidlive_anchor_visiblity_change_to_paid";
        public static final String PAIDLIVE_AUDIENCE_CALL_DELIVERY_API = "paidlive_audience_call_delivery_api";
        public static final String PAIDLIVE_AUDIENCE_CALL_PING_API_ZERO = "paidlive_audience_call_ping_api_zero";
        public static final String PAIDLIVE_AUDIENCE_CLIENT_STATUS_CHECK_START = "paidlive_audience_client_status_check_start";
        public static final String PAIDLIVE_AUDIENCE_CLIENT_STATUS_ERROR = "paidlive_audience_client_status_error";
        public static final String PAIDLIVE_AUDIENCE_DELIVERY_BUTTON_CLICK = "paidlive_audience_delivery_button_click";
        public static final String PAIDLIVE_AUDIENCE_DO_OPEN_TICKET_PANEL = "paidlive_audience_do_open_ticket_panel";
        public static final String PAIDLIVE_AUDIENCE_FLAG_SECURE_STATUS_CHECK = "paidlive_audience_flag_secure_status_check";
        public static final String PAIDLIVE_AUDIENCE_MASK_VIEW_SHOW = "paidlive_audience_mask_view_show";
        public static final String PAIDLIVE_AUDIENCE_MASK_VIEW_VISIBLE_CHECK = "paidlive_audience_mask_view_visible_check";
        public static final String PAIDLIVE_AUDIENCE_MUTE_STATUS_CHECK = "paidlive_audience_mute_status_check";
        public static final String PAIDLIVE_AUDIENCE_MUTE_STATUS_CHECK_START = "paidlive_audience_mute_status_check_start";
        public static final String PAIDLIVE_AUDIENCE_PLAYER_BIND = "paidlive_audience_player_bind";
        public static final String PAIDLIVE_AUDIENCE_PLAYER_FIRST_FRAME = "paidlive_audience_player_first_frame";
        public static final String PAIDLIVE_AUDIENCE_RET_TYPE_UPDATE = "paidlive_audience_ret_type_update";
        public static final String PAIDLIVE_AUDIENCE_ROOM_AUTH_MONITOR = "paidlive_audience_room_auth_monitor";
        public static final String PAIDLIVE_AUDIENCE_START_TEMP_WATCH = "paidlive_audience_start_temp_watch";
        public static final String PAIDLIVE_AUDIENCE_TEMP_WATCH_END = "paidlive_audience_temp_watch_end";
        public static final String PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK = "paidlive_audience_ticket_button_click";
        public static final String PAIDLIVE_AUDIENCE_TRY_WATCH_CARD_SHOW = "paidlive_audience_try_watch_card_show";
        public static final String PAIDLIVE_CARD_CHECK_ERROR = "paidlive_card_check_error";
        public static final String PAIDLIVE_DEBUG_WINDOW_SHOW = "paidlive_debug_window_show";
        public static final String PAIDLIVE_REFRESH_CHECK_STREAM_VALID = "paidlive_refresh_check_stream_valid";
        public static final String PAIDLIVE_REFRESH_REQUEST_FAIL = "paidlive_refresh_request_fail";
        public static final String PAIDLIVE_REFRESH_REQUEST_SUCCESS = "paidlive_refresh_request_success";
        public static final String PAIDLIVE_REFRESH_STREAM_FAIL = "paidlive_refresh_stream_fail";
        public static final String PAIDLIVE_REFRESH_STREAM_MASK_SHOW = "paidlive_refresh_stream_mask_show";
        public static final String PAIDLIVE_REFRESH_STREAM_START = "paidlive_refresh_stream_start";
        public static final String PAIDLIVE_REFRESH_STREAM_STATUS_VERIFY = "paidlive_refresh_stream_status_verify";
        public static final String PAIDLIVE_REFRESH_STREAM_SUCCESS = "paidlive_refresh_stream_success";
        public static final String PAIDLIVE_REFRESH_SWITCH_STREAM_DATA = "paidlive_refresh_switch_stream_data";
        public static final String PAIDLIVE_REFRESH_TIMER_END = "paidlive_refresh_timer_end";
        public static final String PAIDLIVE_REFRESH_TIMER_START = "paidlive_refresh_timer_start";
        public static final String PAIDLIVE_REPLAY_FLAG_SECURE_STATE = "paidlive_replay_flag_secure_state";
        public static final String PAIDLIVE_REPLAY_TEMP_WATCH_COUNT_DOWN = "paidlive_replay_temp_watch_count_down";
        public static final String PAIDLIVE_REPLAY_TEMP_WATCH_END_CLICK = "PAIDLIVE_REPLAY_TEMP_WATCH_END_CLICK";
        public static final String PAIDLIVE_REPLAY_TEMP_WATCH_END_DISMISS = "paidlive_replay_temp_watch_end_dismiss";
        public static final String PAIDLIVE_REPLAY_TEMP_WATCH_END_SHOW = "PAIDLIVE_REPLAY_TEMP_WATCH_END_SHOW";
        public static final String PAIDLIVE_REPLAY_TEMP_WATCH_START = "paidlive_replay_temp_watch_start";
        public static final String PAIDLIVE_REPLAY_TICKET_PAY_STATUS_CHANGE = "PAIDLIVE_REPLAY_TICKET_PAY_STATUS_CHANGE";
        public static final String PAIDLIVE_REPLAY_TICKET_PING_STATUS_UPDATE = "PAIDLIVE_REPLAY_TICKET_PING_STATUS_UPDATE";
        public static final String PAIDLIVE_REPLAY_TICKET_WIDGET_LOAD_STATE = "paidlive_replay_ticket_widget_load_state";
        public static final String PAIDLIVE_SCOPE_CHECK_ALL = "paidlive_scope_check_all";
        public static final String PAIDLIVE_SCOPE_CHECK_ERROR = "paidlive_scope_check_error";
        public static final String PAIDLIVE_TICKET_EXPLAIN_CARD_CLICK = "paidlive_ticket_explain_card_click";
        public static final String PAIDLIVE_TICKET_EXPLAIN_CARD_SHOW_STATUS = "paidlive_ticket_explain_card_show_status";
        public static final String PAIDLIVE_TICKET_GRAP_BUTTON_SHOW = "paidlive_ticket_grap_button_show";
        public static final String PAIDLIVE_TICKET_RECEIVE_TICKET_PAGE_SHOW = "paidlive_ticket_receive_ticket_page_show";
        public static final String PAIDLIVE_TICKET_TICKET_SALE_STATE_CHANGE = "paidlive_ticket_ticket_sale_state_change";
        public static final String PAIDLIVE_TICKET_TOOLBAR_CLICK = "paidlive_ticket_toolbar_click";
        public static final String PAIDLIVE_TICKET_TOOLBAR_SHOW_STATUS = "paidlive_ticket_toolbar_show_status";
        public static final String PAIDLIVE_TICKET_USER_INFO_PULL_ERROR = "paidlive_ticket_user_info_pull_error";
    }

    void trace(@SERVICE String str, Map<String, String> map, Map<String, String> map2, String str2, String str3);

    /* loaded from: classes34.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void trace$default(IPaidLiveTraceMonitor iPaidLiveTraceMonitor, String str, Map map, Map map2, String str2, String str3, int i, Object obj) {
            String str4 = str2;
            Map linkedHashMap = map2;
            Map linkedHashMap2 = map;
            if (obj == null) {
                if ((i & 2) != 0) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                if ((i & 4) != 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                String str5 = null;
                if ((i & 8) != 0) {
                    str4 = null;
                }
                if ((i & 16) == 0) {
                    str5 = str3;
                }
                iPaidLiveTraceMonitor.trace(str, linkedHashMap2, linkedHashMap, str4, str5);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trace");
        }
    }
}
