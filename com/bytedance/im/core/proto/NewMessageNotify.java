package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class NewMessageNotify extends Message<NewMessageNotify, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long cmd_message_chain_v2_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 31)
    public final Long cmd_message_conv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long cmd_message_index;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = MotionEventCompat.AXIS_GAS)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long index_in_conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long index_in_conversation_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", tag = 5)
    public final MessageBody message;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", tag = 19)
    public final MuteBadgeCountInfo mute_badge_count_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean need_pull;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long next_cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.NewMessageNotifyType#ADAPTER", tag = 4)
    public final NewMessageNotifyType notify_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 32)
    public final Long pre_cmd_message_conv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = GsonReflectExperiment.GSON_REDEX_CACHE_NEED)
    public final Long pre_read_thread_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long pre_readconv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_TILT)
    public final Long pre_thread_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long previous_conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long previous_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long previous_msg_index_in_conv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 26)
    public final Long read_thread_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final Long readconv_version;

    @WireField(adapter = "com.bytedance.im.core.proto.ReferenceInfo#ADAPTER", tag = 15)
    public final ReferenceInfo ref_msg_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long sub_conversation_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadBadgeCountInfo#ADAPTER", tag = 28)
    public final ThreadBadgeCountInfo thread_badge_count_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long thread_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_BRAKE)
    public final Long to_user_id;

    @WireField(adapter = "com.bytedance.im.core.proto.MsgTrace#ADAPTER", tag = 14)
    public final MsgTrace trace;
    public static final ProtoAdapter<NewMessageNotify> ADAPTER = new ProtoAdapter_NewMessageNotify();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final NewMessageNotifyType DEFAULT_NOTIFY_TYPE = NewMessageNotifyType.PER_USER;
    public static final Long DEFAULT_PREVIOUS_CURSOR = 0L;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final Long DEFAULT_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_PREVIOUS_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_INDEX = 0L;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Long DEFAULT_PREVIOUS_MSG_INDEX_IN_CONV = 0L;
    public static final Long DEFAULT_READCONV_VERSION = 0L;
    public static final Long DEFAULT_PRE_READCONV_VERSION = 0L;
    public static final Long DEFAULT_SUB_CONVERSATION_SHORT_ID = 0L;
    public static final Boolean DEFAULT_NEED_PULL = Boolean.FALSE;
    public static final Long DEFAULT_TO_USER_ID = 0L;
    public static final Long DEFAULT_THREAD_VERSION = 0L;
    public static final Long DEFAULT_PRE_THREAD_VERSION = 0L;
    public static final Long DEFAULT_READ_THREAD_VERSION = 0L;
    public static final Long DEFAULT_PRE_READ_THREAD_VERSION = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_CONV_VERSION = 0L;
    public static final Long DEFAULT_PRE_CMD_MESSAGE_CONV_VERSION = 0L;

    public static final class ProtoAdapter_NewMessageNotify extends ProtoAdapter<NewMessageNotify> {
        public ProtoAdapter_NewMessageNotify() {
            super(FieldEncoding.LENGTH_DELIMITED, NewMessageNotify.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public NewMessageNotify redact(NewMessageNotify newMessageNotify) {
            Builder builderNewBuilder = newMessageNotify.newBuilder();
            MessageBody messageBody = builderNewBuilder.message;
            if (messageBody != null) {
                builderNewBuilder.message = MessageBody.ADAPTER.redact(messageBody);
            }
            MsgTrace msgTrace = builderNewBuilder.trace;
            if (msgTrace != null) {
                builderNewBuilder.trace = MsgTrace.ADAPTER.redact(msgTrace);
            }
            ReferenceInfo referenceInfo = builderNewBuilder.ref_msg_info;
            if (referenceInfo != null) {
                builderNewBuilder.ref_msg_info = ReferenceInfo.ADAPTER.redact(referenceInfo);
            }
            MuteBadgeCountInfo muteBadgeCountInfo = builderNewBuilder.mute_badge_count_info;
            if (muteBadgeCountInfo != null) {
                builderNewBuilder.mute_badge_count_info = MuteBadgeCountInfo.ADAPTER.redact(muteBadgeCountInfo);
            }
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            ThreadBadgeCountInfo threadBadgeCountInfo = builderNewBuilder.thread_badge_count_info;
            if (threadBadgeCountInfo != null) {
                builderNewBuilder.thread_badge_count_info = ThreadBadgeCountInfo.ADAPTER.redact(threadBadgeCountInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NewMessageNotify newMessageNotify) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(2, newMessageNotify.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, newMessageNotify.conversation_type) + NewMessageNotifyType.ADAPTER.encodedSizeWithTag(4, newMessageNotify.notify_type) + MessageBody.ADAPTER.encodedSizeWithTag(5, newMessageNotify.message);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(6, newMessageNotify.previous_cursor) + protoAdapter2.encodedSizeWithTag(7, newMessageNotify.next_cursor) + protoAdapter2.encodedSizeWithTag(8, newMessageNotify.index_in_conversation) + protoAdapter2.encodedSizeWithTag(9, newMessageNotify.index_in_conversation_v2) + protoAdapter2.encodedSizeWithTag(10, newMessageNotify.conversation_version) + protoAdapter2.encodedSizeWithTag(11, newMessageNotify.previous_conversation_version) + protoAdapter2.encodedSizeWithTag(12, newMessageNotify.cmd_message_index) + protoAdapter.encodedSizeWithTag(13, newMessageNotify.badge_count) + MsgTrace.ADAPTER.encodedSizeWithTag(14, newMessageNotify.trace) + ReferenceInfo.ADAPTER.encodedSizeWithTag(15, newMessageNotify.ref_msg_info) + protoAdapter2.encodedSizeWithTag(16, newMessageNotify.previous_msg_index_in_conv) + protoAdapter2.encodedSizeWithTag(17, newMessageNotify.readconv_version) + protoAdapter2.encodedSizeWithTag(18, newMessageNotify.pre_readconv_version) + MuteBadgeCountInfo.ADAPTER.encodedSizeWithTag(19, newMessageNotify.mute_badge_count_info) + protoAdapter2.encodedSizeWithTag(20, newMessageNotify.sub_conversation_short_id) + ProtoAdapter.BOOL.encodedSizeWithTag(21, newMessageNotify.need_pull) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(22, newMessageNotify.conv_unread_union) + protoAdapter2.encodedSizeWithTag(23, newMessageNotify.to_user_id) + protoAdapter2.encodedSizeWithTag(24, newMessageNotify.thread_version) + protoAdapter2.encodedSizeWithTag(25, newMessageNotify.pre_thread_version) + protoAdapter2.encodedSizeWithTag(26, newMessageNotify.read_thread_version) + protoAdapter2.encodedSizeWithTag(27, newMessageNotify.pre_read_thread_version) + ThreadBadgeCountInfo.ADAPTER.encodedSizeWithTag(28, newMessageNotify.thread_badge_count_info) + protoAdapter2.encodedSizeWithTag(30, newMessageNotify.cmd_message_chain_v2_index) + protoAdapter2.encodedSizeWithTag(31, newMessageNotify.cmd_message_conv_version) + protoAdapter2.encodedSizeWithTag(32, newMessageNotify.pre_cmd_message_conv_version) + newMessageNotify.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NewMessageNotify decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 2:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.notify_type(NewMessageNotifyType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.new64", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.message(MessageBody.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.previous_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.index_in_conversation(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.conversation_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.previous_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.cmd_message_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 13:
                            builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 14:
                            builder.trace(MsgTrace.ADAPTER.decode(protoReader));
                            break;
                        case 15:
                            builder.ref_msg_info(ReferenceInfo.ADAPTER.decode(protoReader));
                            break;
                        case 16:
                            builder.previous_msg_index_in_conv(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.readconv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 18:
                            builder.pre_readconv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 19:
                            builder.mute_badge_count_info(MuteBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 20:
                            builder.sub_conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 21:
                            builder.need_pull(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.conv_unread_union(ConvUnreadUnion.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.to_user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 24:
                            builder.thread_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            builder.pre_thread_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 26:
                            builder.read_thread_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            builder.pre_read_thread_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 28:
                            builder.thread_badge_count_info(ThreadBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 29:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 30:
                            builder.cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 31:
                            builder.cmd_message_conv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 32:
                            builder.pre_cmd_message_conv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, NewMessageNotify newMessageNotify) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, newMessageNotify.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 3, newMessageNotify.conversation_type);
            NewMessageNotifyType.ADAPTER.encodeWithTag(protoWriter, 4, newMessageNotify.notify_type);
            MessageBody.ADAPTER.encodeWithTag(protoWriter, 5, newMessageNotify.message);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 6, newMessageNotify.previous_cursor);
            protoAdapter2.encodeWithTag(protoWriter, 7, newMessageNotify.next_cursor);
            protoAdapter2.encodeWithTag(protoWriter, 8, newMessageNotify.index_in_conversation);
            protoAdapter2.encodeWithTag(protoWriter, 9, newMessageNotify.index_in_conversation_v2);
            protoAdapter2.encodeWithTag(protoWriter, 10, newMessageNotify.conversation_version);
            protoAdapter2.encodeWithTag(protoWriter, 11, newMessageNotify.previous_conversation_version);
            protoAdapter2.encodeWithTag(protoWriter, 12, newMessageNotify.cmd_message_index);
            protoAdapter.encodeWithTag(protoWriter, 13, newMessageNotify.badge_count);
            MsgTrace.ADAPTER.encodeWithTag(protoWriter, 14, newMessageNotify.trace);
            ReferenceInfo.ADAPTER.encodeWithTag(protoWriter, 15, newMessageNotify.ref_msg_info);
            protoAdapter2.encodeWithTag(protoWriter, 16, newMessageNotify.previous_msg_index_in_conv);
            protoAdapter2.encodeWithTag(protoWriter, 17, newMessageNotify.readconv_version);
            protoAdapter2.encodeWithTag(protoWriter, 18, newMessageNotify.pre_readconv_version);
            MuteBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 19, newMessageNotify.mute_badge_count_info);
            protoAdapter2.encodeWithTag(protoWriter, 20, newMessageNotify.sub_conversation_short_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 21, newMessageNotify.need_pull);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 22, newMessageNotify.conv_unread_union);
            protoAdapter2.encodeWithTag(protoWriter, 23, newMessageNotify.to_user_id);
            protoAdapter2.encodeWithTag(protoWriter, 24, newMessageNotify.thread_version);
            protoAdapter2.encodeWithTag(protoWriter, 25, newMessageNotify.pre_thread_version);
            protoAdapter2.encodeWithTag(protoWriter, 26, newMessageNotify.read_thread_version);
            protoAdapter2.encodeWithTag(protoWriter, 27, newMessageNotify.pre_read_thread_version);
            ThreadBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 28, newMessageNotify.thread_badge_count_info);
            protoAdapter2.encodeWithTag(protoWriter, 30, newMessageNotify.cmd_message_chain_v2_index);
            protoAdapter2.encodeWithTag(protoWriter, 31, newMessageNotify.cmd_message_conv_version);
            protoAdapter2.encodeWithTag(protoWriter, 32, newMessageNotify.pre_cmd_message_conv_version);
            protoWriter.writeBytes(newMessageNotify.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<NewMessageNotify, Builder> {
        public Integer badge_count;
        public Long cmd_message_chain_v2_index;
        public Long cmd_message_conv_version;
        public Long cmd_message_index;
        public ConvUnreadUnion conv_unread_union;
        public String conversation_id;
        public Integer conversation_type;
        public Long conversation_version;
        public Long index_in_conversation;
        public Long index_in_conversation_v2;
        public MessageBody message;
        public MuteBadgeCountInfo mute_badge_count_info;
        public Boolean need_pull;
        public Long next_cursor;
        public NewMessageNotifyType notify_type;
        public Long pre_cmd_message_conv_version;
        public Long pre_read_thread_version;
        public Long pre_readconv_version;
        public Long pre_thread_version;
        public Long previous_conversation_version;
        public Long previous_cursor;
        public Long previous_msg_index_in_conv;
        public Long read_thread_version;
        public Long readconv_version;
        public ReferenceInfo ref_msg_info;
        public Long sub_conversation_short_id;
        public ThreadBadgeCountInfo thread_badge_count_info;
        public Long thread_version;
        public Long to_user_id;
        public MsgTrace trace;

        @Override // com.squareup.wire.Message.Builder
        public NewMessageNotify build() {
            return new NewMessageNotify(this.conversation_id, this.conversation_type, this.notify_type, this.message, this.previous_cursor, this.next_cursor, this.index_in_conversation, this.index_in_conversation_v2, this.conversation_version, this.previous_conversation_version, this.cmd_message_index, this.badge_count, this.trace, this.ref_msg_info, this.previous_msg_index_in_conv, this.readconv_version, this.pre_readconv_version, this.mute_badge_count_info, this.sub_conversation_short_id, this.need_pull, this.conv_unread_union, this.to_user_id, this.thread_version, this.pre_thread_version, this.read_thread_version, this.pre_read_thread_version, this.thread_badge_count_info, this.cmd_message_chain_v2_index, this.cmd_message_conv_version, this.pre_cmd_message_conv_version, buildUnknownFields());
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder cmd_message_chain_v2_index(Long l) {
            this.cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder cmd_message_conv_version(Long l) {
            this.cmd_message_conv_version = l;
            return this;
        }

        public Builder cmd_message_index(Long l) {
            this.cmd_message_index = l;
            return this;
        }

        public Builder conv_unread_union(ConvUnreadUnion convUnreadUnion) {
            this.conv_unread_union = convUnreadUnion;
            return this;
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder conversation_version(Long l) {
            this.conversation_version = l;
            return this;
        }

        public Builder index_in_conversation(Long l) {
            this.index_in_conversation = l;
            return this;
        }

        public Builder index_in_conversation_v2(Long l) {
            this.index_in_conversation_v2 = l;
            return this;
        }

        public Builder message(MessageBody messageBody) {
            this.message = messageBody;
            return this;
        }

        public Builder mute_badge_count_info(MuteBadgeCountInfo muteBadgeCountInfo) {
            this.mute_badge_count_info = muteBadgeCountInfo;
            return this;
        }

        public Builder need_pull(Boolean bool) {
            this.need_pull = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder notify_type(NewMessageNotifyType newMessageNotifyType) {
            this.notify_type = newMessageNotifyType;
            return this;
        }

        public Builder pre_cmd_message_conv_version(Long l) {
            this.pre_cmd_message_conv_version = l;
            return this;
        }

        public Builder pre_read_thread_version(Long l) {
            this.pre_read_thread_version = l;
            return this;
        }

        public Builder pre_readconv_version(Long l) {
            this.pre_readconv_version = l;
            return this;
        }

        public Builder pre_thread_version(Long l) {
            this.pre_thread_version = l;
            return this;
        }

        public Builder previous_conversation_version(Long l) {
            this.previous_conversation_version = l;
            return this;
        }

        public Builder previous_cursor(Long l) {
            this.previous_cursor = l;
            return this;
        }

        public Builder previous_msg_index_in_conv(Long l) {
            this.previous_msg_index_in_conv = l;
            return this;
        }

        public Builder read_thread_version(Long l) {
            this.read_thread_version = l;
            return this;
        }

        public Builder readconv_version(Long l) {
            this.readconv_version = l;
            return this;
        }

        public Builder ref_msg_info(ReferenceInfo referenceInfo) {
            this.ref_msg_info = referenceInfo;
            return this;
        }

        public Builder sub_conversation_short_id(Long l) {
            this.sub_conversation_short_id = l;
            return this;
        }

        public Builder thread_badge_count_info(ThreadBadgeCountInfo threadBadgeCountInfo) {
            this.thread_badge_count_info = threadBadgeCountInfo;
            return this;
        }

        public Builder thread_version(Long l) {
            this.thread_version = l;
            return this;
        }

        public Builder to_user_id(Long l) {
            this.to_user_id = l;
            return this;
        }

        public Builder trace(MsgTrace msgTrace) {
            this.trace = msgTrace;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.notify_type = this.notify_type;
        builder.message = this.message;
        builder.previous_cursor = this.previous_cursor;
        builder.next_cursor = this.next_cursor;
        builder.index_in_conversation = this.index_in_conversation;
        builder.index_in_conversation_v2 = this.index_in_conversation_v2;
        builder.conversation_version = this.conversation_version;
        builder.previous_conversation_version = this.previous_conversation_version;
        builder.cmd_message_index = this.cmd_message_index;
        builder.badge_count = this.badge_count;
        builder.trace = this.trace;
        builder.ref_msg_info = this.ref_msg_info;
        builder.previous_msg_index_in_conv = this.previous_msg_index_in_conv;
        builder.readconv_version = this.readconv_version;
        builder.pre_readconv_version = this.pre_readconv_version;
        builder.mute_badge_count_info = this.mute_badge_count_info;
        builder.sub_conversation_short_id = this.sub_conversation_short_id;
        builder.need_pull = this.need_pull;
        builder.conv_unread_union = this.conv_unread_union;
        builder.to_user_id = this.to_user_id;
        builder.thread_version = this.thread_version;
        builder.pre_thread_version = this.pre_thread_version;
        builder.read_thread_version = this.read_thread_version;
        builder.pre_read_thread_version = this.pre_read_thread_version;
        builder.thread_badge_count_info = this.thread_badge_count_info;
        builder.cmd_message_chain_v2_index = this.cmd_message_chain_v2_index;
        builder.cmd_message_conv_version = this.cmd_message_conv_version;
        builder.pre_cmd_message_conv_version = this.pre_cmd_message_conv_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        int iHashCode27;
        int iHashCode28;
        int iHashCode29;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode30 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode31 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode30 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            NewMessageNotifyType newMessageNotifyType = this.notify_type;
            if (newMessageNotifyType != null) {
                iHashCode3 = newMessageNotifyType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            MessageBody messageBody = this.message;
            if (messageBody != null) {
                iHashCode4 = messageBody.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l = this.previous_cursor;
            if (l != null) {
                iHashCode5 = l.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l2 = this.next_cursor;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l3 = this.index_in_conversation;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l4 = this.index_in_conversation_v2;
            if (l4 != null) {
                iHashCode8 = l4.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Long l5 = this.conversation_version;
            if (l5 != null) {
                iHashCode9 = l5.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Long l6 = this.previous_conversation_version;
            if (l6 != null) {
                iHashCode10 = l6.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            Long l7 = this.cmd_message_index;
            if (l7 != null) {
                iHashCode11 = l7.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i12 = (i11 + iHashCode11) * 37;
            Integer num2 = this.badge_count;
            if (num2 != null) {
                iHashCode12 = num2.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i13 = (i12 + iHashCode12) * 37;
            MsgTrace msgTrace = this.trace;
            if (msgTrace != null) {
                iHashCode13 = msgTrace.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i14 = (i13 + iHashCode13) * 37;
            ReferenceInfo referenceInfo = this.ref_msg_info;
            if (referenceInfo != null) {
                iHashCode14 = referenceInfo.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i15 = (i14 + iHashCode14) * 37;
            Long l8 = this.previous_msg_index_in_conv;
            if (l8 != null) {
                iHashCode15 = l8.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i16 = (i15 + iHashCode15) * 37;
            Long l9 = this.readconv_version;
            if (l9 != null) {
                iHashCode16 = l9.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i17 = (i16 + iHashCode16) * 37;
            Long l10 = this.pre_readconv_version;
            if (l10 != null) {
                iHashCode17 = l10.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i18 = (i17 + iHashCode17) * 37;
            MuteBadgeCountInfo muteBadgeCountInfo = this.mute_badge_count_info;
            if (muteBadgeCountInfo != null) {
                iHashCode18 = muteBadgeCountInfo.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int i19 = (i18 + iHashCode18) * 37;
            Long l11 = this.sub_conversation_short_id;
            if (l11 != null) {
                iHashCode19 = l11.hashCode();
            } else {
                iHashCode19 = 0;
            }
            int i20 = (i19 + iHashCode19) * 37;
            Boolean bool = this.need_pull;
            if (bool != null) {
                iHashCode20 = bool.hashCode();
            } else {
                iHashCode20 = 0;
            }
            int i21 = (i20 + iHashCode20) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode21 = convUnreadUnion.hashCode();
            } else {
                iHashCode21 = 0;
            }
            int i22 = (i21 + iHashCode21) * 37;
            Long l12 = this.to_user_id;
            if (l12 != null) {
                iHashCode22 = l12.hashCode();
            } else {
                iHashCode22 = 0;
            }
            int i23 = (i22 + iHashCode22) * 37;
            Long l13 = this.thread_version;
            if (l13 != null) {
                iHashCode23 = l13.hashCode();
            } else {
                iHashCode23 = 0;
            }
            int i24 = (i23 + iHashCode23) * 37;
            Long l14 = this.pre_thread_version;
            if (l14 != null) {
                iHashCode24 = l14.hashCode();
            } else {
                iHashCode24 = 0;
            }
            int i25 = (i24 + iHashCode24) * 37;
            Long l15 = this.read_thread_version;
            if (l15 != null) {
                iHashCode25 = l15.hashCode();
            } else {
                iHashCode25 = 0;
            }
            int i26 = (i25 + iHashCode25) * 37;
            Long l16 = this.pre_read_thread_version;
            if (l16 != null) {
                iHashCode26 = l16.hashCode();
            } else {
                iHashCode26 = 0;
            }
            int i27 = (i26 + iHashCode26) * 37;
            ThreadBadgeCountInfo threadBadgeCountInfo = this.thread_badge_count_info;
            if (threadBadgeCountInfo != null) {
                iHashCode27 = threadBadgeCountInfo.hashCode();
            } else {
                iHashCode27 = 0;
            }
            int i28 = (i27 + iHashCode27) * 37;
            Long l17 = this.cmd_message_chain_v2_index;
            if (l17 != null) {
                iHashCode28 = l17.hashCode();
            } else {
                iHashCode28 = 0;
            }
            int i29 = (i28 + iHashCode28) * 37;
            Long l18 = this.cmd_message_conv_version;
            if (l18 != null) {
                iHashCode29 = l18.hashCode();
            } else {
                iHashCode29 = 0;
            }
            int i30 = (i29 + iHashCode29) * 37;
            Long l19 = this.pre_cmd_message_conv_version;
            if (l19 != null) {
                iHashCode31 = l19.hashCode();
            }
            int i31 = i30 + iHashCode31;
            this.hashCode = i31;
            return i31;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.notify_type != null) {
            sb.append(", notify_type=");
            sb.append(this.notify_type);
        }
        if (this.message != null) {
            sb.append(", message=");
            sb.append(this.message);
        }
        if (this.previous_cursor != null) {
            sb.append(", previous_cursor=");
            sb.append(this.previous_cursor);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.index_in_conversation != null) {
            sb.append(", index_in_conversation=");
            sb.append(this.index_in_conversation);
        }
        if (this.index_in_conversation_v2 != null) {
            sb.append(", index_in_conversation_v2=");
            sb.append(this.index_in_conversation_v2);
        }
        if (this.conversation_version != null) {
            sb.append(", conversation_version=");
            sb.append(this.conversation_version);
        }
        if (this.previous_conversation_version != null) {
            sb.append(", previous_conversation_version=");
            sb.append(this.previous_conversation_version);
        }
        if (this.cmd_message_index != null) {
            sb.append(", cmd_message_index=");
            sb.append(this.cmd_message_index);
        }
        if (this.badge_count != null) {
            sb.append(", badge_count=");
            sb.append(this.badge_count);
        }
        if (this.trace != null) {
            sb.append(", trace=");
            sb.append(this.trace);
        }
        if (this.ref_msg_info != null) {
            sb.append(", ref_msg_info=");
            sb.append(this.ref_msg_info);
        }
        if (this.previous_msg_index_in_conv != null) {
            sb.append(", previous_msg_index_in_conv=");
            sb.append(this.previous_msg_index_in_conv);
        }
        if (this.readconv_version != null) {
            sb.append(", readconv_version=");
            sb.append(this.readconv_version);
        }
        if (this.pre_readconv_version != null) {
            sb.append(", pre_readconv_version=");
            sb.append(this.pre_readconv_version);
        }
        if (this.mute_badge_count_info != null) {
            sb.append(", mute_badge_count_info=");
            sb.append(this.mute_badge_count_info);
        }
        if (this.sub_conversation_short_id != null) {
            sb.append(", sub_conversation_short_id=");
            sb.append(this.sub_conversation_short_id);
        }
        if (this.need_pull != null) {
            sb.append(", need_pull=");
            sb.append(this.need_pull);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        if (this.to_user_id != null) {
            sb.append(", to_user_id=");
            sb.append(this.to_user_id);
        }
        if (this.thread_version != null) {
            sb.append(", thread_version=");
            sb.append(this.thread_version);
        }
        if (this.pre_thread_version != null) {
            sb.append(", pre_thread_version=");
            sb.append(this.pre_thread_version);
        }
        if (this.read_thread_version != null) {
            sb.append(", read_thread_version=");
            sb.append(this.read_thread_version);
        }
        if (this.pre_read_thread_version != null) {
            sb.append(", pre_read_thread_version=");
            sb.append(this.pre_read_thread_version);
        }
        if (this.thread_badge_count_info != null) {
            sb.append(", thread_badge_count_info=");
            sb.append(this.thread_badge_count_info);
        }
        if (this.cmd_message_chain_v2_index != null) {
            sb.append(", cmd_message_chain_v2_index=");
            sb.append(this.cmd_message_chain_v2_index);
        }
        if (this.cmd_message_conv_version != null) {
            sb.append(", cmd_message_conv_version=");
            sb.append(this.cmd_message_conv_version);
        }
        if (this.pre_cmd_message_conv_version != null) {
            sb.append(", pre_cmd_message_conv_version=");
            sb.append(this.pre_cmd_message_conv_version);
        }
        sb.replace(0, 2, "NewMessageNotify{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NewMessageNotify)) {
            return false;
        }
        NewMessageNotify newMessageNotify = (NewMessageNotify) obj;
        if (unknownFields().equals(newMessageNotify.unknownFields()) && Internal.equals(this.conversation_id, newMessageNotify.conversation_id) && Internal.equals(this.conversation_type, newMessageNotify.conversation_type) && Internal.equals(this.notify_type, newMessageNotify.notify_type) && Internal.equals(this.message, newMessageNotify.message) && Internal.equals(this.previous_cursor, newMessageNotify.previous_cursor) && Internal.equals(this.next_cursor, newMessageNotify.next_cursor) && Internal.equals(this.index_in_conversation, newMessageNotify.index_in_conversation) && Internal.equals(this.index_in_conversation_v2, newMessageNotify.index_in_conversation_v2) && Internal.equals(this.conversation_version, newMessageNotify.conversation_version) && Internal.equals(this.previous_conversation_version, newMessageNotify.previous_conversation_version) && Internal.equals(this.cmd_message_index, newMessageNotify.cmd_message_index) && Internal.equals(this.badge_count, newMessageNotify.badge_count) && Internal.equals(this.trace, newMessageNotify.trace) && Internal.equals(this.ref_msg_info, newMessageNotify.ref_msg_info) && Internal.equals(this.previous_msg_index_in_conv, newMessageNotify.previous_msg_index_in_conv) && Internal.equals(this.readconv_version, newMessageNotify.readconv_version) && Internal.equals(this.pre_readconv_version, newMessageNotify.pre_readconv_version) && Internal.equals(this.mute_badge_count_info, newMessageNotify.mute_badge_count_info) && Internal.equals(this.sub_conversation_short_id, newMessageNotify.sub_conversation_short_id) && Internal.equals(this.need_pull, newMessageNotify.need_pull) && Internal.equals(this.conv_unread_union, newMessageNotify.conv_unread_union) && Internal.equals(this.to_user_id, newMessageNotify.to_user_id) && Internal.equals(this.thread_version, newMessageNotify.thread_version) && Internal.equals(this.pre_thread_version, newMessageNotify.pre_thread_version) && Internal.equals(this.read_thread_version, newMessageNotify.read_thread_version) && Internal.equals(this.pre_read_thread_version, newMessageNotify.pre_read_thread_version) && Internal.equals(this.thread_badge_count_info, newMessageNotify.thread_badge_count_info) && Internal.equals(this.cmd_message_chain_v2_index, newMessageNotify.cmd_message_chain_v2_index) && Internal.equals(this.cmd_message_conv_version, newMessageNotify.cmd_message_conv_version) && Internal.equals(this.pre_cmd_message_conv_version, newMessageNotify.pre_cmd_message_conv_version)) {
            return true;
        }
        return false;
    }

    public NewMessageNotify(String str, Integer num, NewMessageNotifyType newMessageNotifyType, MessageBody messageBody, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Integer num2, MsgTrace msgTrace, ReferenceInfo referenceInfo, Long l8, Long l9, Long l10, MuteBadgeCountInfo muteBadgeCountInfo, Long l11, Boolean bool, ConvUnreadUnion convUnreadUnion, Long l12, Long l13, Long l14, Long l15, Long l16, ThreadBadgeCountInfo threadBadgeCountInfo, Long l17, Long l18, Long l19) {
        this(str, num, newMessageNotifyType, messageBody, l, l2, l3, l4, l5, l6, l7, num2, msgTrace, referenceInfo, l8, l9, l10, muteBadgeCountInfo, l11, bool, convUnreadUnion, l12, l13, l14, l15, l16, threadBadgeCountInfo, l17, l18, l19, ByteString.EMPTY);
    }

    public NewMessageNotify(String str, Integer num, NewMessageNotifyType newMessageNotifyType, MessageBody messageBody, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Integer num2, MsgTrace msgTrace, ReferenceInfo referenceInfo, Long l8, Long l9, Long l10, MuteBadgeCountInfo muteBadgeCountInfo, Long l11, Boolean bool, ConvUnreadUnion convUnreadUnion, Long l12, Long l13, Long l14, Long l15, Long l16, ThreadBadgeCountInfo threadBadgeCountInfo, Long l17, Long l18, Long l19, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.notify_type = newMessageNotifyType;
        this.message = messageBody;
        this.previous_cursor = l;
        this.next_cursor = l2;
        this.index_in_conversation = l3;
        this.index_in_conversation_v2 = l4;
        this.conversation_version = l5;
        this.previous_conversation_version = l6;
        this.cmd_message_index = l7;
        this.badge_count = num2;
        this.trace = msgTrace;
        this.ref_msg_info = referenceInfo;
        this.previous_msg_index_in_conv = l8;
        this.readconv_version = l9;
        this.pre_readconv_version = l10;
        this.mute_badge_count_info = muteBadgeCountInfo;
        this.sub_conversation_short_id = l11;
        this.need_pull = bool;
        this.conv_unread_union = convUnreadUnion;
        this.to_user_id = l12;
        this.thread_version = l13;
        this.pre_thread_version = l14;
        this.read_thread_version = l15;
        this.pre_read_thread_version = l16;
        this.thread_badge_count_info = threadBadgeCountInfo;
        this.cmd_message_chain_v2_index = l17;
        this.cmd_message_conv_version = l18;
        this.pre_cmd_message_conv_version = l19;
    }
}
