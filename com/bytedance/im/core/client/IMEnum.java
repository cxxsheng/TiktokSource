package com.bytedance.im.core.client;

import com.bytedance.im.core.proto.ConsultConversationRole;

/* loaded from: classes50.dex */
public class IMEnum {

    public static abstract class AttachmentStatus {
    }

    public interface BatchUpsertSettingExtSource {
    }

    public static abstract class BlockType {
    }

    public interface ConversationBoxUpdateReason {
    }

    /* loaded from: classes37.dex */
    public enum ConversationChangeReason {
        UNKNOWN,
        MEMBER_CHANGE,
        BOT_CHANGE,
        MSG_UPDATE,
        MSG_DELETE,
        MARK_READ,
        LEAVE_CONVERSATION,
        CREATE_TEMP,
        DRAFT_CHANGE,
        HAS_MORE_CHANGE,
        LOCAL_EXT_CHANGE,
        LOCAL_KV_CHANGE,
        CORE_INFO_CHANGE,
        SETTING_INFO_CHANGE,
        LABEL_CHANGE,
        REFRESH_ALL,
        EDIT_CONTENT,
        SETTING_EXT_UPDATE,
        CORE_EXT_UPDATE,
        TOTAL_THREAD_IMPORTANT_BADGE_COUNT_UPDATE,
        UPDATE_BOT_PERMISSION,
        THREAD_SUBSCRIBE_STATUS_CHANGE
    }

    public interface ConversationCheckSource {
    }

    public interface ConversationMarkDelParam {
    }

    /* loaded from: classes31.dex */
    public static abstract class ConversationRole {
        public static final int USER = ConsultConversationRole.Customer.getValue();
        public static final int CUSTOMER_SERVICE = ConsultConversationRole.Staff.getValue();
        public static final int ROBOT = ConsultConversationRole.Robot.getValue();
    }

    public interface ConversationSaveFromSource {
    }

    public static abstract class ConversationSubInfoStatus {
    }

    /* loaded from: classes37.dex */
    public static abstract class ConversationType {
        public static final int SINGLE_CHAT = com.bytedance.im.core.proto.ConversationType.ONE_TO_ONE_CHAT.getValue();
        public static final int GROUP_CHAT = com.bytedance.im.core.proto.ConversationType.GROUP_CHAT.getValue();
        public static final int LIVE_CHAT = com.bytedance.im.core.proto.ConversationType.LIVE_CHAT.getValue();
        public static final int BROADCAST_CHAT = com.bytedance.im.core.proto.ConversationType.BROADCAST_CHAT.getValue();
        public static final int CONSULT_CHAT = com.bytedance.im.core.proto.ConversationType.CONSULT_CHAT.getValue();
        public static final int BC_PARENT_CONVERSATION = com.bytedance.im.core.proto.ConversationType.BC_PARENT_CONVERSATION.getValue();
        public static final int BC_SUB_CONVERSATION = com.bytedance.im.core.proto.ConversationType.BC_SUB_CONVERSATION.getValue();
        public static final int THREAD_CHAT = com.bytedance.im.core.proto.ConversationType.THREAD_CHAT.getValue();
    }

    public interface ConversationUpdateReason {
    }

    public interface DBOpFailReason {
    }

    public static abstract class DeletedFlag {
    }

    public static abstract class FavoriteState {
    }

    public static abstract class GlobalPullResult {
    }

    public interface GroupListType {
    }

    public static abstract class HttpBodyMode {
    }

    public static abstract class HttpContentType {
    }

    public static abstract class IMInitResult {
    }

    public static abstract class IMInitStatus {
    }

    public static abstract class InBoxType {
    }

    public static abstract class LogMode {
    }

    /* loaded from: classes37.dex */
    public enum LoginSdkSource {
        INIT,
        LOGIN,
        TOKEN_CHANGE,
        TEEN_MODE_CHANGE,
        INTERNAL
    }

    public interface MsgLinkMode {
    }

    public static abstract class MsgOrderIndexMode {
    }

    public static abstract class MsgServerId {
    }

    public static abstract class MsgSource {
    }

    public static abstract class MuteState {
    }

    /* loaded from: classes13.dex */
    public enum NetPullState {
        START,
        LOAD_MORE,
        END,
        END_ERROR
    }

    public static abstract class NetType {
    }

    public static abstract class PartMsgReminderState {
    }

    public static abstract class PayloadEncodeType {
    }

    public static abstract class PullConversationMode {
    }

    public static abstract class PullMsgReason {
    }

    /* loaded from: classes13.dex */
    public interface PullStrangerSource {
        public static final String VERSION = "version";
    }

    public static abstract class ReadStatus {
    }

    public interface RebuildCallbackReason {
    }

    public interface RequestRetryPriority {
    }

    public static abstract class SendMsgStatus {
    }

    public static abstract class ServerMsgStatus {
    }

    public interface SetOperationMode {
    }

    /* loaded from: classes13.dex */
    public interface Status {
    }

    /* loaded from: classes37.dex */
    public static abstract class StatusCode {
        public static final int OK = com.bytedance.im.core.proto.StatusCode.OK.getValue();
        public static final int INVALID_TOKEN = com.bytedance.im.core.proto.StatusCode.INVALID_TOKEN.getValue();
        public static final int EXPIRED_TOKEN = com.bytedance.im.core.proto.StatusCode.EXPIRED_TOKEN.getValue();
        public static final int INVALID_TICKET = com.bytedance.im.core.proto.StatusCode.INVALID_TICKET.getValue();
        public static final int INVALID_REQUEST = com.bytedance.im.core.proto.StatusCode.INVALID_REQUEST.getValue();
        public static final int INVALID_CMD = com.bytedance.im.core.proto.StatusCode.INVALID_CMD.getValue();
        public static final int SERVER_ERR = com.bytedance.im.core.proto.StatusCode.SERVER_ERR.getValue();
        public static final int MESSAGE_TARGET_CONVERSATION_NOT_EXIST = com.bytedance.im.core.proto.StatusCode.MESSAGE_TARGET_CONVERSATION_NOT_EXIST.getValue();
    }

    public static abstract class StickTopState {
    }

    public interface ThreadMessageUpdateReason {
    }

    public interface UpdateConversationInfoType {
    }

    public interface UpdateUserInfoReason {
    }

    /* loaded from: classes37.dex */
    public static abstract class ConversationStatus {
        public static int get(int i, int i2) {
            return i & i2;
        }

        public static int set(int i, int i2, int i3) {
            return (i & (~i2)) | (i2 & i3);
        }

        public static abstract class Display {
            public static int get(int i) {
                return ConversationStatus.get(i, 2);
            }

            public static int set(int i, int i2) {
                return ConversationStatus.set(i, 2, i2);
            }
        }

        public static abstract class Dissolve {
            public static int get(int i) {
                return ConversationStatus.get(i, 1);
            }

            public static int set(int i, int i2) {
                return ConversationStatus.set(i, 1, i2);
            }
        }
    }
}
