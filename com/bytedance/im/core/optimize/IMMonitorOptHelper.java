package com.bytedance.im.core.optimize;

import X.InterfaceC20422714ow;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.optimize.IMMonitorOptHelper;
import com.bytedance.im.core.proto.IMCMD;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMMonitorOptHelper {
    public static final Map<IMCMD, InterfaceC20422714ow> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put(IMCMD.ADD_CONVERSATION_PARTICIPANTS, new InterfaceC20422714ow() { // from class: X.14pF
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "add_participants";
            }
        });
        map.put(IMCMD.CREATE_CONVERSATION_V2, new InterfaceC20422714ow() { // from class: X.14pB
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "create_conversation";
            }
        });
        map.put(IMCMD.GET_CONVERSATION_INFO_V2, new InterfaceC20422714ow() { // from class: X.14pd
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_conversation_info";
            }
        });
        map.put(IMCMD.GET_CONVERSATION_INFO_LIST_V2, new InterfaceC20422714ow() { // from class: X.14pE
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_conversation_info_list";
            }
        });
        map.put(IMCMD.GET_CONVERSATION_INFO_LIST_BY_FAVORITE_V2, new InterfaceC20422714ow() { // from class: X.14pL
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_favorite_conversation_list";
            }
        });
        map.put(IMCMD.GET_CONVERSATION_INFO_LIST_BY_TOP_V2, new InterfaceC20422714ow() { // from class: X.14pN
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_top_conversation_list";
            }
        });
        map.put(IMCMD.GET_MESSAGES_BY_USER, new InterfaceC20422714ow() { // from class: X.14pP
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_msg_by_user";
            }
        });
        map.put(IMCMD.GET_STRANGER_CONVERSATION_LIST, new InterfaceC20422714ow() { // from class: X.14pT
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_stranger_conversation_list";
            }
        });
        map.put(IMCMD.GET_STRANGER_MESSAGES_IN_CONVERSATION, new InterfaceC20422714ow() { // from class: X.14pV
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_stranger_msg_list";
            }
        });
        map.put(IMCMD.LEAVE_CONVERSATION, new InterfaceC20422714ow() { // from class: X.14pW
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "leave";
            }
        });
        map.put(IMCMD.GET_MESSAGES_BY_CONVERSATION, new InterfaceC20422714ow() { // from class: X.14pC
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "load_history";
            }
        });
        map.put(IMCMD.CONVERSATION_PARTICIPANTS_LIST, new InterfaceC20422714ow() { // from class: X.14pn
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "load_member";
            }
        });
        map.put(IMCMD.REMOVE_CONVERSATION_PARTICIPANTS, new InterfaceC20422714ow() { // from class: X.14pR
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "remove_member";
            }
        });
        map.put(IMCMD.ADD_CONVERSATION_BOTS, new InterfaceC20422714ow() { // from class: X.14pX
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "add_bots";
            }
        });
        map.put(IMCMD.REMOVE_CONVERSATION_BOTS, new InterfaceC20422714ow() { // from class: X.14pY
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "remove_bots";
            }
        });
        map.put(IMCMD.UPDATE_CONVERSATION_BOT, new InterfaceC20422714ow() { // from class: X.14pa
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "update_bot_permission";
            }
        });
        map.put(IMCMD.SEND_MESSAGE, new InterfaceC20422714ow() { // from class: X.14pc
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "message_send";
            }
        });
        map.put(IMCMD.SET_CONVERSATION_CORE_INFO, new InterfaceC20422714ow() { // from class: X.14pe
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "update_core";
            }
        });
        map.put(IMCMD.SET_CONVERSATION_SETTING_INFO, new InterfaceC20422714ow() { // from class: X.14pg
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "update_setting";
            }
        });
        map.put(IMCMD.UPDATE_CONVERSATION_PARTICIPANT, new InterfaceC20422714ow() { // from class: X.14pH
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "update_member";
            }
        });
        map.put(IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO, new InterfaceC20422714ow() { // from class: X.14pK
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "update_core_ext";
            }
        });
        map.put(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO, new InterfaceC20422714ow() { // from class: X.14pM
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "update_setting_ext";
            }
        });
        map.put(IMCMD.DISSOLVE_CONVERSATION, new InterfaceC20422714ow() { // from class: X.14pO
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "dissolve";
            }
        });
        map.put(IMCMD.SET_MESSAGE_PROPERTY, new InterfaceC20422714ow() { // from class: X.14pQ
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "message_set_property_send";
            }
        });
        map.put(IMCMD.GET_CONVERSATION_PARTICIPANTS_READ_INDEX_V3, new InterfaceC20422714ow() { // from class: X.14pS
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "get_conversation_participants_read_index";
            }
        });
        map.put(IMCMD.GET_CONVERSATION_PARTICIPANTS_MIN_INDEX_V3, new InterfaceC20422714ow() { // from class: X.14pU
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "get_conversation_participants_min_index";
            }
        });
        map.put(IMCMD.GET_MEDIA_UPLOAD_TOKEN, new InterfaceC20422714ow() { // from class: X.14pq
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "upload";
                iMEventMonitorBuilder.LIZIZ = "get_upload_token";
            }
        });
        map.put(IMCMD.GET_MEDIA_URLS, new InterfaceC20422714ow() { // from class: X.14pr
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "upload";
                iMEventMonitorBuilder.LIZIZ = "get_media_urls";
            }
        });
        map.put(IMCMD.BROADCAST_USER_COUNTER, new InterfaceC20422714ow() { // from class: X.14pZ
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "get_user_count";
            }
        });
        map.put(IMCMD.BROADCAST_SEND_MESSAGE, new InterfaceC20422714ow() { // from class: X.14pb
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "broadcast_send_msg";
            }
        });
        map.put(IMCMD.BROADCAST_RECV_MESSAGE, new InterfaceC20422714ow() { // from class: X.14pf
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "broadcast_recv_msg";
            }
        });
        map.put(IMCMD.GET_USER_CONVERSATION_LIST, new InterfaceC20422714ow() { // from class: X.14ph
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "get_user_conversation_list";
            }
        });
        map.put(IMCMD.BATCH_UPDATE_CONVERSATION_PARTICIPANT, new InterfaceC20422714ow() { // from class: X.14pi
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "conversation";
                iMEventMonitorBuilder.LIZIZ = "batch_update_participant";
            }
        });
        map.put(IMCMD.CALL_VOIP, new InterfaceC20422714ow() { // from class: X.14pj
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "rtc_call";
            }
        });
        map.put(IMCMD.CREATE_VOIP, new InterfaceC20422714ow() { // from class: X.14pk
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "rtc_create";
            }
        });
        map.put(IMCMD.UPDATE_VOIP, new InterfaceC20422714ow() { // from class: X.14pl
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "rtc_update";
            }
        });
        map.put(IMCMD.MARK_STRANGER_CONVERSATION_READ, new InterfaceC20422714ow() { // from class: X.14pm
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "stranger_mark_read";
            }
        });
        map.put(IMCMD.MARK_ALL_STRANGER_CONVERSATIONS_READ, new InterfaceC20422714ow() { // from class: X.14po
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "stranger_mark_all_read";
            }
        });
        map.put(IMCMD.DELETE_ALL_STRANGER_CONVERSATIONS, new InterfaceC20422714ow() { // from class: X.14pp
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "stranger_delete_all_conversations";
            }
        });
        map.put(IMCMD.GET_RECENT_MESSAGE, new InterfaceC20422714ow() { // from class: X.14pD
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_recent_msg";
            }
        });
        map.put(IMCMD.GET_CMD_MESSAGE, new InterfaceC20422714ow() { // from class: X.14pG
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_cmd_msg";
            }
        });
        map.put(IMCMD.GET_MESSAGE_INFO_BY_INDEX_V2_RANGE, new InterfaceC20422714ow() { // from class: X.14pI
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_msg_by_index_v2_range";
            }
        });
        map.put(IMCMD.GET_MESSAGE_BY_INIT, new InterfaceC20422714ow() { // from class: X.14pJ
            @Override // X.InterfaceC20422714ow
            public final void LIZ(IMEventMonitorBuilder iMEventMonitorBuilder) {
                Map<IMCMD, InterfaceC20422714ow> map2 = IMMonitorOptHelper.LIZ;
                iMEventMonitorBuilder.LIZ = "core";
                iMEventMonitorBuilder.LIZIZ = "get_message_by_init";
            }
        });
    }
}
