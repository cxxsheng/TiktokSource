package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public enum IMCMD implements WireEnum {
    IMCMD_NOT_USED(0),
    SEND_MESSAGE(100),
    GET_MESSAGES_BY_USER(CameraPositionSearchWaitTime.DEFAULT),
    GET_MESSAGES_BY_USER_INIT(201),
    REPORT_GET_MESSAGES_CURSOR(202),
    GET_MESSAGES_BY_USER_INIT_V2(203),
    CHECK_MESSAGES_BY_USER(210),
    GET_MESSAGE_INFO_BY_SERVER_ID(211),
    GET_MESSAGES_INFO_BY_SERVER_ID_LIST(212),
    GET_CONVERSATION_LIST(300),
    GET_MESSAGES_BY_CONVERSATION(301),
    GET_MESSAGES_CHECKINFO_IN_CONVERSATION(302),
    GET_CONVERSATION_MESSAGES_BY_TIME(310),
    SEND_ONLINE(400),
    SEND_OFFLINE(401),
    SEND_CLIENT_FOREGROUND(402),
    SEND_CLIENT_BACKGROUND(403),
    SEND_USER_ACTION(410),
    SEND_INPUT_STATUS(411),
    NEW_MSG_NOTIFY(LivePhotoEditExperiments.DEFAULT),
    MARK_READ_NOTIFY(501),
    CONVERSATION_INFO_UPDATED_NOTIFY(502),
    NEW_P2P_MSG_NOTIFY(BuildConfig.VERSION_CODE),
    NEW_BROADCAST_MSG_NOTIFY(505),
    NEW_BROADCAST_CMD_MSG_NOTIFY(506),
    NEW_PREVIEW_MSG_NOTIFY(507),
    NEW_FRIEND_MSG_NOTIFY(508),
    NEW_CSB_MSG_NOTIFY(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR),
    NEW_MASS_CHAT_MSG_NOTIFY(550),
    GET_CONVERSATION_INFO(600),
    SET_CONVERSATION_INFO(601),
    CREATE_CONVERSATION(602),
    MARK_CONVERSATION_DELETE(603),
    MARK_CONVERSATION_READ(604),
    GET_CONVERSATION_INFO_LIST(607),
    GET_CONVERSATION_INFO_V2(608),
    CREATE_CONVERSATION_V2(609),
    GET_CONVERSATION_INFO_LIST_V2(610),
    GET_CONVERSATION_INFO_LIST_BY_FAVORITE_V2(611),
    GET_CONVERSATION_INFO_LIST_BY_TOP_V2(612),
    BATCH_MARK_CONVERSATION_READ(613),
    DISSOLVE_CONVERSATION(614),
    GET_CONVERSATIONS_CHECKINFO(615),
    CREATE_SUB_CONVERSATION(616),
    GET_SUB_CONVERSATION(617),
    GET_SUB_CONVERSATION_LIST(618),
    BATCH_MARK_CONVERSATION_DELETE(619),
    CLEAR_CONVERSATION_MESSAGE_V2(620),
    LOAD_DELETED_CONVERSATION(621),
    CLEAR_DELETED_CONVERSATION(622),
    RESTORE_DELETED_CONVERSATION(623),
    CONVERSATION_PARTICIPANTS_LIST(605),
    ADD_CONVERSATION_PARTICIPANTS(650),
    REMOVE_CONVERSATION_PARTICIPANTS(651),
    LEAVE_CONVERSATION(652),
    CONVERSATION_SET_ROLE(653),
    MGET_CONVERSATION_PARTICIPANTS(654),
    UPDATE_CONVERSATION_PARTICIPANT(655),
    BATCH_UPDATE_CONVERSATION_PARTICIPANT(656),
    ADD_CONVERSATION_BOTS(670),
    REMOVE_CONVERSATION_BOTS(671),
    UPDATE_CONVERSATION_BOT(672),
    DELETE_MESSAGE(701),
    RECALL_MESSAGE(702),
    REACTION_MESSAGE(703),
    SYNC_MESSAGE(704),
    SET_MESSAGE_PROPERTY(705),
    GET_GROUP_INFO(801),
    SET_GROUP_INFO(802),
    GET_GROUP_INFO_LIST(803),
    GET_CONVERSATION_CORE_INFO(901),
    SET_CONVERSATION_CORE_INFO(902),
    GET_CONVERSATION_CORE_INFO_LIST(903),
    UPSERT_CONVERSATION_CORE_EXT_INFO(904),
    GET_CONVERSATION_SETTING_INFO(920),
    SET_CONVERSATION_SETTING_INFO(921),
    UPSERT_CONVERSATION_SETTING_EXT_INFO(922),
    BATCH_UPSERT_CONVERSATION_SETTING_EXT_INFO(924),
    GET_STRANGER_CONVERSATION_LIST(1001),
    GET_STRANGER_MESSAGES_IN_CONVERSATION(1002),
    DELETE_STRANGER_MESSAGE(1003),
    DELETE_STRANGER_CONVERSATION(1004),
    DELETE_ALL_STRANGER_CONVERSATIONS(1005),
    MARK_STRANGER_CONVERSATION_READ(1006),
    MARK_ALL_STRANGER_CONVERSATIONS_READ(1007),
    GET_STRANGER_UNREAD_COUNT(1008),
    BATCH_DELETE_STRANGER_CONVERSATION(1009),
    STRANGER_NEW_MSG_NOTIFY(1099),
    GET_CONVERSATION_PARTICIPANTS_READ_INDEX_V3(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL),
    GET_CONVERSATION_PARTICIPANTS_MIN_INDEX_V3(2001),
    MARK_CONVERSATION_READ_V3(2002),
    GET_MEDIA_UPLOAD_TOKEN(2003),
    GET_MEDIA_URLS(2004),
    GET_TICKET(2005),
    GET_USER_CONVERSATION_LIST(2006),
    BROADCAST_SEND_MESSAGE(2007),
    BROADCAST_RECV_MESSAGE(2008),
    BROADCAST_USER_COUNTER(2009),
    CLIENT_ACK(2010),
    CREATE_VOIP(2011),
    CALL_VOIP(2012),
    UPDATE_VOIP(2013),
    HEARTBEAT_CHANNEL(2014),
    PROFILE_GET_INFO(2015),
    REPORT_CLIENT_METRICS(2016),
    GET_CONFIGS(2017),
    UNREAD_COUNT_REPORT(2018),
    BLOCK_MEMBERS(2019),
    BLOCK_CONVERSATION(2020),
    MODIFY_MESSAGE_EXT(2021),
    GET_CONVERSATION_AUDIT_SWITCH(2022),
    UPDATE_CONVERSATION_AUDIT_SWITCH(2023),
    SEND_CONVERSATION_APPLY(2024),
    ACK_CONVERSATION_APPLY(2025),
    GET_CONVERSATION_APPLY(2026),
    GET_CONVERSATION_AUDIT_LIST(2027),
    GET_CONVERSATION_AUDIT_UNREAD(2028),
    CLEAR_CONVERSATION_AUDIT_UNREAD(2029),
    GET_UNREAD_COUNT(2030),
    SEND_MESSAGE_P2P(2031),
    GET_BLOCKLIST(2032),
    SET_BLOCKLIST(2033),
    CHECK_IN_BLOCKLIST(2034),
    GET_MESSAGE_INFO_BY_INDEX_V2(2035),
    MARK_MESSAGE(2036),
    PULL_MARK_MESSAGE(2037),
    BATCH_GAT_CONVERSATION_PARTICIPANTS_READINDEX(2038),
    GET_RECENT_MESSAGE(2039),
    GET_CMD_MESSAGE(2040),
    GET_MESSAGE_INFO_BY_INDEX_V2_RANGE(2041),
    BATCH_GET_CONVERSATION_AUDIT_UNREAD(2042),
    GET_MESSAGE_BY_INIT(2043),
    PREVIEWER_GET_MESSAGES_BY_CONVERSATION(2044),
    PREVIEWER_GET_CONVERSATION_INFO_LIST(2045),
    SEND_FRIEND_APPLY(2046),
    GET_FRIEND_APPLY_LIST(2047),
    GET_FRIEND_RECEIVE_APPLY_LIST(2048),
    REPLY_FRIEND_APPLY(2049),
    GET_FRIEND_LIST(2050),
    DELETE_FRIEND(2051),
    PROFILE_BATCH_GET_INFO(2052),
    PROFILE_SEARCH_INFO(2053),
    MARK_MSG_UNREAD_COUNT_REPORT(2054),
    MARK_MSG_GET_UNREAD_COUNT(2055),
    BATCH_UNMARK_MESSAGE(2056),
    CLIENT_BATCH_ACK(2057),
    JOIN_VOIP(2058),
    AUDIO_RECOGNITION(2059),
    GET_TOTAL_UNREAD_COUNT(2075),
    GLOBAL_MESSAGE_SEARCH(2100),
    GLOBAL_GROUP_SEARCH(2101),
    CONVERSATION_MESSAGE_SEARCH(2102),
    CONVERSATION_MESSAGE_PRE_VIEW(2103),
    IS_CONVS_MEMBER(2104),
    BATCH_MARK_CONVERSATION_READ_V3(2105),
    GET_TAG_META_INFO(2200),
    SET_CONVERSATION_TAG(2201),
    MANAGE_TAG_META_INFO(2202),
    GET_CONVERSATIONS_BY_TAG(2203),
    GET_THREAD_MESSAGE_BY_INIT(2204),
    UPDATE_THREAD_SUBSCRIBE_STATUS(2205),
    VCD_CLEAN(9999),
    GET_CMD_MESSAGE_RANGE(12040),
    GROUP_MANAGER_INFO_GET(12044),
    UPDATE_GROUP(12045),
    GET_CONVERSATIONS_CHECKINFO_V2(12046),
    GET_RECENT_STRANGER_MESSAGE(12047),
    GET_USER_MESSAGE(12048),
    BATCH_GET_USER_CONVLIST_READINDEX(12049),
    GET_CONVERSATION_SPECIFIED_MESSAGE_LIST(12050),
    GET_CONVERSATION_CORE_INFO_EXT(12051),
    GET_CONVERSATION_SETTING_INFO_EXT(12052),
    REPORT_CONVERSATION_CORE_INFO_EXT(12053),
    REPORT_CONVERSATION_SETTING_INFO_EXT(12054),
    MULTI_ACK_CONVERSATION_APPLY(12055),
    GET_CONVERSATION_MEMBER_LIST(12060),
    BATCH_GET_CONVERSATION_MEMBER_LIST(12061),
    GET_RECENT_CMD_CONV(12062),
    GET_OPEN_CONV(16001),
    GET_MESSAGES_BY_USER_WITH_OPENCONVS(16002),
    GET_USER_MSG_WITH_OPENCONVS(16003),
    GET_USER_CONVERSATIONS_BY_TAG(17001),
    SET_USER_ALL_CONVERSATIONS_SETTINGS(17002),
    CONVERSATION_PING(20001),
    CONVERSATION_GET_BLOCK_MEMBER_LIST(20004),
    CONVERSATION_ONLINE_PARTICIPANTS(20005),
    GET_BLOCK_CONVERSATION_WHITE_MEMBER_LIST(20006),
    BATCH_UPDATE_BLOCK_CONVERSATION_WHITE_MEMBER_LIST(20007),
    BATCH_GET_CONVERSATION_ONLINE_COUNTS(20008),
    GET_MASS_CONVERSATION_MEMBER_INFO(20009),
    BATCH_GET_ACCOUNT_BASE_INFO(20010),
    CANCEL_ACCOUNT(20011),
    CHECK_TOKEN(20012),
    MARK_FRIEND_APPLY_READ(20013),
    FRIEND_INIT(20014),
    GET_FRIEND_COMMAND_MESSAGE(20015),
    UPDATE_FRIEND_APPLY(20016),
    UPDATE_FRIEND(20017),
    MASS_CONVERSATION_MESSAGE_WITHOUT_COMMAND(20018),
    ADD_USER_TO_BLACK(20019),
    REMOVE_USER_FROM_BLACK(20020),
    USER_IS_IN_MY_BLACK(20021),
    UPDATE_BLACK_USER_STATE(20022),
    GET_BLACK_LIST(20023),
    SET_USER_PROFILE(20024),
    ACCOUNT_LOGOUT(20025),
    MARK_CONVERSATION(20026),
    GET_CONVERSATION_MARK_TYPE(20027),
    MARK_MESSAGE_READ(20028),
    GET_MESSAGE_READ(20029),
    MARK_CONVERSATION_MESSAGE_READ(20030),
    SEND_P2P_MESSAGE(10013),
    CLEAR_CONVERSATION_MESSAGE(20031),
    GET_ALL_ROBOTS(20032),
    MARK_NEW_CHAT(20033),
    GET_CSB_USER_MESSAGE(3048),
    GET_CSB_USER_MESSAGE_BY_INIT(3049),
    GET_CSB_CONVERSATION_INFO(3050);

    public static final ProtoAdapter<IMCMD> ADAPTER = new EnumAdapter<IMCMD>() { // from class: com.bytedance.im.core.proto.IMCMD.ProtoAdapter_IMCMD
        @Override // com.squareup.wire.EnumAdapter
        public IMCMD fromValue(int i) {
            return IMCMD.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static IMCMD fromValue(int i) {
        if (i != 0) {
            if (i != 410) {
                if (i != 411) {
                    switch (i) {
                        case 100:
                            return SEND_MESSAGE;
                        case 310:
                            return GET_CONVERSATION_MESSAGES_BY_TIME;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                            return NEW_CSB_MSG_NOTIFY;
                        case 550:
                            return NEW_MASS_CHAT_MSG_NOTIFY;
                        case 607:
                            return GET_CONVERSATION_INFO_LIST;
                        case 608:
                            return GET_CONVERSATION_INFO_V2;
                        case 609:
                            return CREATE_CONVERSATION_V2;
                        case 610:
                            return GET_CONVERSATION_INFO_LIST_V2;
                        case 611:
                            return GET_CONVERSATION_INFO_LIST_BY_FAVORITE_V2;
                        case 612:
                            return GET_CONVERSATION_INFO_LIST_BY_TOP_V2;
                        case 613:
                            return BATCH_MARK_CONVERSATION_READ;
                        case 614:
                            return DISSOLVE_CONVERSATION;
                        case 615:
                            return GET_CONVERSATIONS_CHECKINFO;
                        case 616:
                            return CREATE_SUB_CONVERSATION;
                        case 617:
                            return GET_SUB_CONVERSATION;
                        case 618:
                            return GET_SUB_CONVERSATION_LIST;
                        case 619:
                            return BATCH_MARK_CONVERSATION_DELETE;
                        case 620:
                            return CLEAR_CONVERSATION_MESSAGE_V2;
                        case 621:
                            return LOAD_DELETED_CONVERSATION;
                        case 622:
                            return CLEAR_DELETED_CONVERSATION;
                        case 623:
                            return RESTORE_DELETED_CONVERSATION;
                        case 670:
                            return ADD_CONVERSATION_BOTS;
                        case 671:
                            return REMOVE_CONVERSATION_BOTS;
                        case 672:
                            return UPDATE_CONVERSATION_BOT;
                        case 701:
                            return DELETE_MESSAGE;
                        case 702:
                            return RECALL_MESSAGE;
                        case 703:
                            return REACTION_MESSAGE;
                        case 704:
                            return SYNC_MESSAGE;
                        case 705:
                            return SET_MESSAGE_PROPERTY;
                        case 801:
                            return GET_GROUP_INFO;
                        case 802:
                            return SET_GROUP_INFO;
                        case 803:
                            return GET_GROUP_INFO_LIST;
                        case 901:
                            return GET_CONVERSATION_CORE_INFO;
                        case 902:
                            return SET_CONVERSATION_CORE_INFO;
                        case 903:
                            return GET_CONVERSATION_CORE_INFO_LIST;
                        case 904:
                            return UPSERT_CONVERSATION_CORE_EXT_INFO;
                        case 920:
                            return GET_CONVERSATION_SETTING_INFO;
                        case 921:
                            return SET_CONVERSATION_SETTING_INFO;
                        case 922:
                            return UPSERT_CONVERSATION_SETTING_EXT_INFO;
                        case 924:
                            return BATCH_UPSERT_CONVERSATION_SETTING_EXT_INFO;
                        case 1001:
                            return GET_STRANGER_CONVERSATION_LIST;
                        case 1002:
                            return GET_STRANGER_MESSAGES_IN_CONVERSATION;
                        case 1003:
                            return DELETE_STRANGER_MESSAGE;
                        case 1004:
                            return DELETE_STRANGER_CONVERSATION;
                        case 1005:
                            return DELETE_ALL_STRANGER_CONVERSATIONS;
                        case 1006:
                            return MARK_STRANGER_CONVERSATION_READ;
                        case 1007:
                            return MARK_ALL_STRANGER_CONVERSATIONS_READ;
                        case 1008:
                            return GET_STRANGER_UNREAD_COUNT;
                        case 1009:
                            return BATCH_DELETE_STRANGER_CONVERSATION;
                        case 1099:
                            return STRANGER_NEW_MSG_NOTIFY;
                        case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                            return GET_CONVERSATION_PARTICIPANTS_READ_INDEX_V3;
                        case 2001:
                            return GET_CONVERSATION_PARTICIPANTS_MIN_INDEX_V3;
                        case 2002:
                            return MARK_CONVERSATION_READ_V3;
                        case 2003:
                            return GET_MEDIA_UPLOAD_TOKEN;
                        case 2004:
                            return GET_MEDIA_URLS;
                        case 2005:
                            return GET_TICKET;
                        case 2006:
                            return GET_USER_CONVERSATION_LIST;
                        case 2007:
                            return BROADCAST_SEND_MESSAGE;
                        case 2008:
                            return BROADCAST_RECV_MESSAGE;
                        case 2009:
                            return BROADCAST_USER_COUNTER;
                        case 2010:
                            return CLIENT_ACK;
                        case 2011:
                            return CREATE_VOIP;
                        case 2012:
                            return CALL_VOIP;
                        case 2013:
                            return UPDATE_VOIP;
                        case 2014:
                            return HEARTBEAT_CHANNEL;
                        case 2015:
                            return PROFILE_GET_INFO;
                        case 2016:
                            return REPORT_CLIENT_METRICS;
                        case 2017:
                            return GET_CONFIGS;
                        case 2018:
                            return UNREAD_COUNT_REPORT;
                        case 2019:
                            return BLOCK_MEMBERS;
                        case 2020:
                            return BLOCK_CONVERSATION;
                        case 2021:
                            return MODIFY_MESSAGE_EXT;
                        case 2022:
                            return GET_CONVERSATION_AUDIT_SWITCH;
                        case 2023:
                            return UPDATE_CONVERSATION_AUDIT_SWITCH;
                        case 2024:
                            return SEND_CONVERSATION_APPLY;
                        case 2025:
                            return ACK_CONVERSATION_APPLY;
                        case 2026:
                            return GET_CONVERSATION_APPLY;
                        case 2027:
                            return GET_CONVERSATION_AUDIT_LIST;
                        case 2028:
                            return GET_CONVERSATION_AUDIT_UNREAD;
                        case 2029:
                            return CLEAR_CONVERSATION_AUDIT_UNREAD;
                        case 2030:
                            return GET_UNREAD_COUNT;
                        case 2031:
                            return SEND_MESSAGE_P2P;
                        case 2032:
                            return GET_BLOCKLIST;
                        case 2033:
                            return SET_BLOCKLIST;
                        case 2034:
                            return CHECK_IN_BLOCKLIST;
                        case 2035:
                            return GET_MESSAGE_INFO_BY_INDEX_V2;
                        case 2036:
                            return MARK_MESSAGE;
                        case 2037:
                            return PULL_MARK_MESSAGE;
                        case 2038:
                            return BATCH_GAT_CONVERSATION_PARTICIPANTS_READINDEX;
                        case 2039:
                            return GET_RECENT_MESSAGE;
                        case 2040:
                            return GET_CMD_MESSAGE;
                        case 2041:
                            return GET_MESSAGE_INFO_BY_INDEX_V2_RANGE;
                        case 2042:
                            return BATCH_GET_CONVERSATION_AUDIT_UNREAD;
                        case 2043:
                            return GET_MESSAGE_BY_INIT;
                        case 2044:
                            return PREVIEWER_GET_MESSAGES_BY_CONVERSATION;
                        case 2045:
                            return PREVIEWER_GET_CONVERSATION_INFO_LIST;
                        case 2046:
                            return SEND_FRIEND_APPLY;
                        case 2047:
                            return GET_FRIEND_APPLY_LIST;
                        case 2048:
                            return GET_FRIEND_RECEIVE_APPLY_LIST;
                        case 2049:
                            return REPLY_FRIEND_APPLY;
                        case 2050:
                            return GET_FRIEND_LIST;
                        case 2051:
                            return DELETE_FRIEND;
                        case 2052:
                            return PROFILE_BATCH_GET_INFO;
                        case 2053:
                            return PROFILE_SEARCH_INFO;
                        case 2054:
                            return MARK_MSG_UNREAD_COUNT_REPORT;
                        case 2055:
                            return MARK_MSG_GET_UNREAD_COUNT;
                        case 2056:
                            return BATCH_UNMARK_MESSAGE;
                        case 2057:
                            return CLIENT_BATCH_ACK;
                        case 2058:
                            return JOIN_VOIP;
                        case 2059:
                            return AUDIO_RECOGNITION;
                        case 2075:
                            return GET_TOTAL_UNREAD_COUNT;
                        case 2100:
                            return GLOBAL_MESSAGE_SEARCH;
                        case 2101:
                            return GLOBAL_GROUP_SEARCH;
                        case 2102:
                            return CONVERSATION_MESSAGE_SEARCH;
                        case 2103:
                            return CONVERSATION_MESSAGE_PRE_VIEW;
                        case 2104:
                            return IS_CONVS_MEMBER;
                        case 2105:
                            return BATCH_MARK_CONVERSATION_READ_V3;
                        case 2200:
                            return GET_TAG_META_INFO;
                        case 2201:
                            return SET_CONVERSATION_TAG;
                        case 2202:
                            return MANAGE_TAG_META_INFO;
                        case 2203:
                            return GET_CONVERSATIONS_BY_TAG;
                        case 2204:
                            return GET_THREAD_MESSAGE_BY_INIT;
                        case 2205:
                            return UPDATE_THREAD_SUBSCRIBE_STATUS;
                        case 3048:
                            return GET_CSB_USER_MESSAGE;
                        case 3049:
                            return GET_CSB_USER_MESSAGE_BY_INIT;
                        case 3050:
                            return GET_CSB_CONVERSATION_INFO;
                        case 9999:
                            return VCD_CLEAN;
                        case 10013:
                            return SEND_P2P_MESSAGE;
                        case 12040:
                            return GET_CMD_MESSAGE_RANGE;
                        case 12044:
                            return GROUP_MANAGER_INFO_GET;
                        case 12045:
                            return UPDATE_GROUP;
                        case 12046:
                            return GET_CONVERSATIONS_CHECKINFO_V2;
                        case 12047:
                            return GET_RECENT_STRANGER_MESSAGE;
                        case 12048:
                            return GET_USER_MESSAGE;
                        case 12049:
                            return BATCH_GET_USER_CONVLIST_READINDEX;
                        case 12050:
                            return GET_CONVERSATION_SPECIFIED_MESSAGE_LIST;
                        case 12051:
                            return GET_CONVERSATION_CORE_INFO_EXT;
                        case 12052:
                            return GET_CONVERSATION_SETTING_INFO_EXT;
                        case 12053:
                            return REPORT_CONVERSATION_CORE_INFO_EXT;
                        case 12054:
                            return REPORT_CONVERSATION_SETTING_INFO_EXT;
                        case 12055:
                            return MULTI_ACK_CONVERSATION_APPLY;
                        case 12060:
                            return GET_CONVERSATION_MEMBER_LIST;
                        case 12061:
                            return BATCH_GET_CONVERSATION_MEMBER_LIST;
                        case 12062:
                            return GET_RECENT_CMD_CONV;
                        case 16001:
                            return GET_OPEN_CONV;
                        case 16002:
                            return GET_MESSAGES_BY_USER_WITH_OPENCONVS;
                        case 16003:
                            return GET_USER_MSG_WITH_OPENCONVS;
                        case 17001:
                            return GET_USER_CONVERSATIONS_BY_TAG;
                        case 17002:
                            return SET_USER_ALL_CONVERSATIONS_SETTINGS;
                        case 20001:
                            return CONVERSATION_PING;
                        case 20004:
                            return CONVERSATION_GET_BLOCK_MEMBER_LIST;
                        case 20005:
                            return CONVERSATION_ONLINE_PARTICIPANTS;
                        case 20006:
                            return GET_BLOCK_CONVERSATION_WHITE_MEMBER_LIST;
                        case 20007:
                            return BATCH_UPDATE_BLOCK_CONVERSATION_WHITE_MEMBER_LIST;
                        case 20008:
                            return BATCH_GET_CONVERSATION_ONLINE_COUNTS;
                        case 20009:
                            return GET_MASS_CONVERSATION_MEMBER_INFO;
                        case 20010:
                            return BATCH_GET_ACCOUNT_BASE_INFO;
                        case 20011:
                            return CANCEL_ACCOUNT;
                        case 20012:
                            return CHECK_TOKEN;
                        case 20013:
                            return MARK_FRIEND_APPLY_READ;
                        case 20014:
                            return FRIEND_INIT;
                        case 20015:
                            return GET_FRIEND_COMMAND_MESSAGE;
                        case 20016:
                            return UPDATE_FRIEND_APPLY;
                        case 20017:
                            return UPDATE_FRIEND;
                        case 20018:
                            return MASS_CONVERSATION_MESSAGE_WITHOUT_COMMAND;
                        case 20019:
                            return ADD_USER_TO_BLACK;
                        case 20020:
                            return REMOVE_USER_FROM_BLACK;
                        case 20021:
                            return USER_IS_IN_MY_BLACK;
                        case 20022:
                            return UPDATE_BLACK_USER_STATE;
                        case 20023:
                            return GET_BLACK_LIST;
                        case 20024:
                            return SET_USER_PROFILE;
                        case 20025:
                            return ACCOUNT_LOGOUT;
                        case 20026:
                            return MARK_CONVERSATION;
                        case 20027:
                            return GET_CONVERSATION_MARK_TYPE;
                        case 20028:
                            return MARK_MESSAGE_READ;
                        case 20029:
                            return GET_MESSAGE_READ;
                        case 20030:
                            return MARK_CONVERSATION_MESSAGE_READ;
                        case 20031:
                            return CLEAR_CONVERSATION_MESSAGE;
                        case 20032:
                            return GET_ALL_ROBOTS;
                        case 20033:
                            return MARK_NEW_CHAT;
                        default:
                            switch (i) {
                                case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                                    return GET_MESSAGES_BY_USER;
                                case 201:
                                    return GET_MESSAGES_BY_USER_INIT;
                                case 202:
                                    return REPORT_GET_MESSAGES_CURSOR;
                                case 203:
                                    return GET_MESSAGES_BY_USER_INIT_V2;
                                default:
                                    switch (i) {
                                        case 210:
                                            return CHECK_MESSAGES_BY_USER;
                                        case 211:
                                            return GET_MESSAGE_INFO_BY_SERVER_ID;
                                        case 212:
                                            return GET_MESSAGES_INFO_BY_SERVER_ID_LIST;
                                        default:
                                            switch (i) {
                                                case 300:
                                                    return GET_CONVERSATION_LIST;
                                                case 301:
                                                    return GET_MESSAGES_BY_CONVERSATION;
                                                case 302:
                                                    return GET_MESSAGES_CHECKINFO_IN_CONVERSATION;
                                                default:
                                                    switch (i) {
                                                        case 400:
                                                            return SEND_ONLINE;
                                                        case 401:
                                                            return SEND_OFFLINE;
                                                        case 402:
                                                            return SEND_CLIENT_FOREGROUND;
                                                        case 403:
                                                            return SEND_CLIENT_BACKGROUND;
                                                        default:
                                                            switch (i) {
                                                                case LivePhotoEditExperiments.DEFAULT /* 500 */:
                                                                    return NEW_MSG_NOTIFY;
                                                                case 501:
                                                                    return MARK_READ_NOTIFY;
                                                                case 502:
                                                                    return CONVERSATION_INFO_UPDATED_NOTIFY;
                                                                default:
                                                                    switch (i) {
                                                                        case BuildConfig.VERSION_CODE /* 504 */:
                                                                            return NEW_P2P_MSG_NOTIFY;
                                                                        case 505:
                                                                            return NEW_BROADCAST_MSG_NOTIFY;
                                                                        case 506:
                                                                            return NEW_BROADCAST_CMD_MSG_NOTIFY;
                                                                        case 507:
                                                                            return NEW_PREVIEW_MSG_NOTIFY;
                                                                        case 508:
                                                                            return NEW_FRIEND_MSG_NOTIFY;
                                                                        default:
                                                                            switch (i) {
                                                                                case 600:
                                                                                    return GET_CONVERSATION_INFO;
                                                                                case 601:
                                                                                    return SET_CONVERSATION_INFO;
                                                                                case 602:
                                                                                    return CREATE_CONVERSATION;
                                                                                case 603:
                                                                                    return MARK_CONVERSATION_DELETE;
                                                                                case 604:
                                                                                    return MARK_CONVERSATION_READ;
                                                                                case 605:
                                                                                    return CONVERSATION_PARTICIPANTS_LIST;
                                                                                default:
                                                                                    switch (i) {
                                                                                        case 650:
                                                                                            return ADD_CONVERSATION_PARTICIPANTS;
                                                                                        case 651:
                                                                                            return REMOVE_CONVERSATION_PARTICIPANTS;
                                                                                        case 652:
                                                                                            return LEAVE_CONVERSATION;
                                                                                        case 653:
                                                                                            return CONVERSATION_SET_ROLE;
                                                                                        case 654:
                                                                                            return MGET_CONVERSATION_PARTICIPANTS;
                                                                                        case 655:
                                                                                            return UPDATE_CONVERSATION_PARTICIPANT;
                                                                                        case 656:
                                                                                            return BATCH_UPDATE_CONVERSATION_PARTICIPANT;
                                                                                        default:
                                                                                            return null;
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
                }
                return SEND_INPUT_STATUS;
            }
            return SEND_USER_ACTION;
        }
        return IMCMD_NOT_USED;
    }

    IMCMD(int i) {
        this.value = i;
    }
}
