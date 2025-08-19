package com.bytedance.im.core.proto;

import com.byted.mgl.merge.local.BuildConfig;
import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MessageType implements WireEnum {
    MESSAGE_TYPE_ANY(-10000),
    MESSAGE_TYPE_NOT_USED(0),
    LEGACY_MESSAGE_TYPE_SYSTEM(1),
    LEGACY_MESSAGE_TYPE_IMAGE(2),
    LEGACY_MESSAGE_TYPE_AUDIO(3),
    LEGACY_MESSAGE_TYPE_VIDEO(4),
    LEGACY_MESSAGE_TYPE_EMOJI(5),
    LEGACY_MESSAGE_TYPE_FILE(6),
    LEGACY_MESSAGE_TYPE_TEXT(7),
    LEGACY_MESSAGE_TYPE_USER_CARD(8),
    LEGACY_MESSAGE_TYPE_TOAST(9),
    LEGACY_MESSAGE_TYPE_GROUP_CARD(10),
    MESSAGE_TYPE_TEXT(10001),
    MESSAGE_TYPE_STICKER(BuildConfig.VERSION_CODE),
    MESSAGE_TYPE_IMAGE(10003),
    MESSAGE_TYPE_VIDEO(10004),
    MESSAGE_TYPE_FILE(10005),
    MESSAGE_TYPE_AUDIO(10006),
    MESSAGE_TYPE_LOCATION(10007),
    MESSAGE_TYPE_SYSTEM(10008),
    MESSAGE_TYPE_LINK(10009),
    MESSAGE_TYPE_GSDK_AUDIO(10011),
    MESSAGE_TYPE_CUSTOM(10012),
    MESSAGE_TYPE_CUSTOM_P2P(10013),
    MESSAGE_TYPE_STREAM_TEXT(9999),
    MESSAGE_TYPE_RECALL_MSG_COMMAND(40001),
    MESSAGE_TYPE_IM_SYNC(40002),
    MESSAGE_TYPE_COMMAND(50001),
    MESSAGE_TYPE_UPDATE_MESSAGE_EXT(50002),
    MESSAGE_TYPE_MODE_CHANGE(50010),
    MESSAGE_TYPE_UPDATE_MIN_INDEX(50003),
    MESSAGE_TYPE_USER_ACTION(50004),
    MESSAGE_TYPE_CONVERSATION_DESTROY(50005),
    MESSAGE_TYPE_BLOCK_COMMAND(50011),
    MESSAGE_TYPE_MARK_COMMAND(50012),
    MESSAGE_TYPE_READ_COMMAND(50013),
    MESSAGE_TYPE_SEND_FAILED_RESP(50014),
    MESSAGE_TYPE_NOTIFY_STRANGER(50015),
    MESSAGE_TYPE_BATCH_UNMARK_COMMAND(50016),
    MESSAGE_TYPE_VISIBLE_MESSAGE_COMMAND(50017),
    MESSAGE_TYPE_NOTIFY_VOIP_COMMAND(50018),
    MESSAGE_TYPE_ROLLBACK(50019),
    MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND(50020),
    MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND(50021),
    MESSAGE_TYPE_NOTIFY_USER_CUSTOM_CONVERSATION_TAG_UPDATE_COMMAND(50022),
    MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND(50023),
    MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND(50024),
    MESSAGE_TYPE_GROUP_PFP_RECALL(50025),
    MESSAGE_TYPE_IM_SYNC_COMMAND(50026),
    MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND(50027),
    MESSAGE_TYPE_IMSDK_DATA_REPAIR(50028),
    MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA(50029),
    MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_PROGRESS_DATA(50030),
    MESSAGE_TYPE_CONVERSATION_ACTIVE_TIME(50031),
    MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS(50032),
    MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE(50033),
    MESSAGE_TYPE_BIZ_COMMAND(50099),
    MESSAGE_TYPE_MASS_ADD_CONVERSATION_MEMBER_COMMAND(51000),
    MESSAGE_TYPE_MASS_DEL_CONVERSATION_MEMBER_COMMAND(51001),
    MESSAGE_TYPE_MASS_OWNER_CHANGE_COMMAND(51002),
    MESSAGE_TYPE_MASS_CONVERSATION_CHANGE_COMMAND(51003),
    MESSAGE_TYPE_MASS_MEMBER_CHANGE_COMMAND(51004),
    MESSAGE_TYPE_MASS_ADD_BLOCK_CONVERSATION_WHITE_MEMBER_LIST_COMMAND(51005),
    MESSAGE_TYPE_MASS_UPDATE_MEMBER_INFO_COMMAND(51006),
    MESSAGE_TYPE_MASS_UPDATE_MARK_TYPES(51007),
    MESSAGE_TYPE_MASS_BATCH_UPDATE_MEMBER_INFO_COMMAND(51008),
    MESSAGE_TYPE_MASS_DEL_MSG_COMMAND(51010),
    MESSAGE_TYPE_MARK_MESSAGE_READ(51011),
    MESSAGE_TYPE_MARK_CONVERSATION_MESSAGE_READ(51012),
    MESSAGE_TYPE_MARK_NEW_CHAT(51013),
    MESSAGE_TYPE_P2P_ASSIGN_SERVICE(58001),
    MESSAGE_TYPE_P2P_NO_RESP_MESSAGE(58002),
    MESSAGE_TYPE_NOTIFY_COMMAND(60001),
    MESSAGE_TYPE_MESSAGE_PROPERTY(70001),
    MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY(70002),
    MESSAGE_TYPE_VOIP_COMMAND(80001),
    MESSAGE_TYPE_VOIP_CARD_COMMAND(80002),
    MESSAGE_TYPE_VOIP_SINGLE_CHAT_STATUS_COMMAND(80003),
    MESSAGE_TYPE_VOIP_CALLEE_LIST_UPDATE_NOTIFY(80004),
    MESSAGE_TYPE_VOIP_ROOM_DISMISS_NOTIFY(80005),
    MESSAGE_TYPE_CONVERSATION_APPLY_NOTIFY(90001),
    MESSAGE_TYPE_CONVERSATION_AUDIT_ACK_NOTIFY(90002),
    MESSAGE_TYPE_CONVERSATION_AUDIT_UNREAD_CLEAR_NOTIFY(90003);

    public static final ProtoAdapter<MessageType> ADAPTER = new EnumAdapter<MessageType>() { // from class: com.bytedance.im.core.proto.MessageType.ProtoAdapter_MessageType
        @Override // com.squareup.wire.EnumAdapter
        public MessageType fromValue(int i) {
            return MessageType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MessageType fromValue(int i) {
        switch (i) {
            case -10000:
                return MESSAGE_TYPE_ANY;
            case 9999:
                return MESSAGE_TYPE_STREAM_TEXT;
            case 50010:
                return MESSAGE_TYPE_MODE_CHANGE;
            case 50011:
                return MESSAGE_TYPE_BLOCK_COMMAND;
            case 50012:
                return MESSAGE_TYPE_MARK_COMMAND;
            case 50013:
                return MESSAGE_TYPE_READ_COMMAND;
            case 50014:
                return MESSAGE_TYPE_SEND_FAILED_RESP;
            case 50015:
                return MESSAGE_TYPE_NOTIFY_STRANGER;
            case 50016:
                return MESSAGE_TYPE_BATCH_UNMARK_COMMAND;
            case 50017:
                return MESSAGE_TYPE_VISIBLE_MESSAGE_COMMAND;
            case 50018:
                return MESSAGE_TYPE_NOTIFY_VOIP_COMMAND;
            case 50019:
                return MESSAGE_TYPE_ROLLBACK;
            case 50020:
                return MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND;
            case 50021:
                return MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND;
            case 50022:
                return MESSAGE_TYPE_NOTIFY_USER_CUSTOM_CONVERSATION_TAG_UPDATE_COMMAND;
            case 50023:
                return MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND;
            case 50024:
                return MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND;
            case 50025:
                return MESSAGE_TYPE_GROUP_PFP_RECALL;
            case 50026:
                return MESSAGE_TYPE_IM_SYNC_COMMAND;
            case 50027:
                return MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND;
            case 50028:
                return MESSAGE_TYPE_IMSDK_DATA_REPAIR;
            case 50029:
                return MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA;
            case 50030:
                return MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_PROGRESS_DATA;
            case 50031:
                return MESSAGE_TYPE_CONVERSATION_ACTIVE_TIME;
            case 50032:
                return MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS;
            case 50033:
                return MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE;
            case 50099:
                return MESSAGE_TYPE_BIZ_COMMAND;
            case 60001:
                return MESSAGE_TYPE_NOTIFY_COMMAND;
            case 80001:
                return MESSAGE_TYPE_VOIP_COMMAND;
            case 80002:
                return MESSAGE_TYPE_VOIP_CARD_COMMAND;
            case 80003:
                return MESSAGE_TYPE_VOIP_SINGLE_CHAT_STATUS_COMMAND;
            case 80004:
                return MESSAGE_TYPE_VOIP_CALLEE_LIST_UPDATE_NOTIFY;
            case 80005:
                return MESSAGE_TYPE_VOIP_ROOM_DISMISS_NOTIFY;
            case 90001:
                return MESSAGE_TYPE_CONVERSATION_APPLY_NOTIFY;
            case 90002:
                return MESSAGE_TYPE_CONVERSATION_AUDIT_ACK_NOTIFY;
            case 90003:
                return MESSAGE_TYPE_CONVERSATION_AUDIT_UNREAD_CLEAR_NOTIFY;
            default:
                switch (i) {
                    case 0:
                        return MESSAGE_TYPE_NOT_USED;
                    case 1:
                        return LEGACY_MESSAGE_TYPE_SYSTEM;
                    case 2:
                        return LEGACY_MESSAGE_TYPE_IMAGE;
                    case 3:
                        return LEGACY_MESSAGE_TYPE_AUDIO;
                    case 4:
                        return LEGACY_MESSAGE_TYPE_VIDEO;
                    case 5:
                        return LEGACY_MESSAGE_TYPE_EMOJI;
                    case 6:
                        return LEGACY_MESSAGE_TYPE_FILE;
                    case 7:
                        return LEGACY_MESSAGE_TYPE_TEXT;
                    case 8:
                        return LEGACY_MESSAGE_TYPE_USER_CARD;
                    case 9:
                        return LEGACY_MESSAGE_TYPE_TOAST;
                    case 10:
                        return LEGACY_MESSAGE_TYPE_GROUP_CARD;
                    default:
                        switch (i) {
                            case 10001:
                                return MESSAGE_TYPE_TEXT;
                            case BuildConfig.VERSION_CODE /* 10002 */:
                                return MESSAGE_TYPE_STICKER;
                            case 10003:
                                return MESSAGE_TYPE_IMAGE;
                            case 10004:
                                return MESSAGE_TYPE_VIDEO;
                            case 10005:
                                return MESSAGE_TYPE_FILE;
                            case 10006:
                                return MESSAGE_TYPE_AUDIO;
                            case 10007:
                                return MESSAGE_TYPE_LOCATION;
                            case 10008:
                                return MESSAGE_TYPE_SYSTEM;
                            case 10009:
                                return MESSAGE_TYPE_LINK;
                            default:
                                switch (i) {
                                    case 10011:
                                        return MESSAGE_TYPE_GSDK_AUDIO;
                                    case 10012:
                                        return MESSAGE_TYPE_CUSTOM;
                                    case 10013:
                                        return MESSAGE_TYPE_CUSTOM_P2P;
                                    default:
                                        switch (i) {
                                            case 40001:
                                                return MESSAGE_TYPE_RECALL_MSG_COMMAND;
                                            case 40002:
                                                return MESSAGE_TYPE_IM_SYNC;
                                            default:
                                                switch (i) {
                                                    case 50001:
                                                        return MESSAGE_TYPE_COMMAND;
                                                    case 50002:
                                                        return MESSAGE_TYPE_UPDATE_MESSAGE_EXT;
                                                    case 50003:
                                                        return MESSAGE_TYPE_UPDATE_MIN_INDEX;
                                                    case 50004:
                                                        return MESSAGE_TYPE_USER_ACTION;
                                                    case 50005:
                                                        return MESSAGE_TYPE_CONVERSATION_DESTROY;
                                                    default:
                                                        switch (i) {
                                                            case 51000:
                                                                return MESSAGE_TYPE_MASS_ADD_CONVERSATION_MEMBER_COMMAND;
                                                            case 51001:
                                                                return MESSAGE_TYPE_MASS_DEL_CONVERSATION_MEMBER_COMMAND;
                                                            case 51002:
                                                                return MESSAGE_TYPE_MASS_OWNER_CHANGE_COMMAND;
                                                            case 51003:
                                                                return MESSAGE_TYPE_MASS_CONVERSATION_CHANGE_COMMAND;
                                                            case 51004:
                                                                return MESSAGE_TYPE_MASS_MEMBER_CHANGE_COMMAND;
                                                            case 51005:
                                                                return MESSAGE_TYPE_MASS_ADD_BLOCK_CONVERSATION_WHITE_MEMBER_LIST_COMMAND;
                                                            case 51006:
                                                                return MESSAGE_TYPE_MASS_UPDATE_MEMBER_INFO_COMMAND;
                                                            case 51007:
                                                                return MESSAGE_TYPE_MASS_UPDATE_MARK_TYPES;
                                                            case 51008:
                                                                return MESSAGE_TYPE_MASS_BATCH_UPDATE_MEMBER_INFO_COMMAND;
                                                            default:
                                                                switch (i) {
                                                                    case 51010:
                                                                        return MESSAGE_TYPE_MASS_DEL_MSG_COMMAND;
                                                                    case 51011:
                                                                        return MESSAGE_TYPE_MARK_MESSAGE_READ;
                                                                    case 51012:
                                                                        return MESSAGE_TYPE_MARK_CONVERSATION_MESSAGE_READ;
                                                                    case 51013:
                                                                        return MESSAGE_TYPE_MARK_NEW_CHAT;
                                                                    default:
                                                                        switch (i) {
                                                                            case 58001:
                                                                                return MESSAGE_TYPE_P2P_ASSIGN_SERVICE;
                                                                            case 58002:
                                                                                return MESSAGE_TYPE_P2P_NO_RESP_MESSAGE;
                                                                            default:
                                                                                switch (i) {
                                                                                    case 70001:
                                                                                        return MESSAGE_TYPE_MESSAGE_PROPERTY;
                                                                                    case 70002:
                                                                                        return MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY;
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
    }

    MessageType(int i) {
        this.value = i;
    }
}
