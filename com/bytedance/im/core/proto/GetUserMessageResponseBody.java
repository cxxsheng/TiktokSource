package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetUserMessageResponseBody extends Message<GetUserMessageResponseBody, Builder> {
    public static final ProtoAdapter<GetUserMessageResponseBody> ADAPTER = new ProtoAdapter_GetUserMessageResponseBody();
    public static final Boolean DEFAULT_HAS_STRANGER_MESSAGE = Boolean.FALSE;
    public static final Long DEFAULT_MAX_CMD_MESSAGE_CONV_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCmdMessageChainV2RespBody#ADAPTER", tag = 19)
    public final GetCmdMessageChainV2RespBody cmd_message_chain_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCmdMessageRespBody#ADAPTER", tag = 2)
    public final GetCmdMessageRespBody cmd_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.ConsultGetConversationListResponseBody#ADAPTER", tag = 5)
    public final ConsultGetConversationListResponseBody consult_messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_stranger_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long max_cmd_message_conv_version;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentMessageRespBody#ADAPTER", tag = 1)
    public final GetRecentMessageRespBody messages;

    @WireField(adapter = "com.bytedance.im.core.proto.NotifyGetConversationListResponseBody#ADAPTER", tag = 16)
    public final NotifyGetConversationListResponseBody notify_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfoRespBody#ADAPTER", tag = 4)
    public final ConversationReadInfoRespBody read_info;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentMessageRespBody#ADAPTER", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final GetRecentMessageRespBody thread_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfoRespBody#ADAPTER", tag = 18)
    public final ConversationReadInfoRespBody thread_read_info;

    public static final class ProtoAdapter_GetUserMessageResponseBody extends ProtoAdapter<GetUserMessageResponseBody> {
        public ProtoAdapter_GetUserMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserMessageResponseBody getUserMessageResponseBody) {
            ProtoAdapter<GetRecentMessageRespBody> protoAdapter = GetRecentMessageRespBody.ADAPTER;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getUserMessageResponseBody.messages) + GetCmdMessageRespBody.ADAPTER.encodedSizeWithTag(2, getUserMessageResponseBody.cmd_messages) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getUserMessageResponseBody.has_stranger_message);
            ProtoAdapter<ConversationReadInfoRespBody> protoAdapter2 = ConversationReadInfoRespBody.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, getUserMessageResponseBody.read_info) + ConsultGetConversationListResponseBody.ADAPTER.encodedSizeWithTag(5, getUserMessageResponseBody.consult_messages) + NotifyGetConversationListResponseBody.ADAPTER.encodedSizeWithTag(16, getUserMessageResponseBody.notify_messages) + protoAdapter.encodedSizeWithTag(17, getUserMessageResponseBody.thread_messages) + protoAdapter2.encodedSizeWithTag(18, getUserMessageResponseBody.thread_read_info) + GetCmdMessageChainV2RespBody.ADAPTER.encodedSizeWithTag(19, getUserMessageResponseBody.cmd_message_chain_v2) + ProtoAdapter.INT64.encodedSizeWithTag(20, getUserMessageResponseBody.max_cmd_message_conv_version) + getUserMessageResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageResponseBody redact(GetUserMessageResponseBody getUserMessageResponseBody) {
            Builder builderNewBuilder = getUserMessageResponseBody.newBuilder();
            GetRecentMessageRespBody getRecentMessageRespBody = builderNewBuilder.messages;
            if (getRecentMessageRespBody != null) {
                builderNewBuilder.messages = GetRecentMessageRespBody.ADAPTER.redact(getRecentMessageRespBody);
            }
            GetCmdMessageRespBody getCmdMessageRespBody = builderNewBuilder.cmd_messages;
            if (getCmdMessageRespBody != null) {
                builderNewBuilder.cmd_messages = GetCmdMessageRespBody.ADAPTER.redact(getCmdMessageRespBody);
            }
            ConversationReadInfoRespBody conversationReadInfoRespBody = builderNewBuilder.read_info;
            if (conversationReadInfoRespBody != null) {
                builderNewBuilder.read_info = ConversationReadInfoRespBody.ADAPTER.redact(conversationReadInfoRespBody);
            }
            ConsultGetConversationListResponseBody consultGetConversationListResponseBody = builderNewBuilder.consult_messages;
            if (consultGetConversationListResponseBody != null) {
                builderNewBuilder.consult_messages = ConsultGetConversationListResponseBody.ADAPTER.redact(consultGetConversationListResponseBody);
            }
            NotifyGetConversationListResponseBody notifyGetConversationListResponseBody = builderNewBuilder.notify_messages;
            if (notifyGetConversationListResponseBody != null) {
                builderNewBuilder.notify_messages = NotifyGetConversationListResponseBody.ADAPTER.redact(notifyGetConversationListResponseBody);
            }
            GetRecentMessageRespBody getRecentMessageRespBody2 = builderNewBuilder.thread_messages;
            if (getRecentMessageRespBody2 != null) {
                builderNewBuilder.thread_messages = GetRecentMessageRespBody.ADAPTER.redact(getRecentMessageRespBody2);
            }
            ConversationReadInfoRespBody conversationReadInfoRespBody2 = builderNewBuilder.thread_read_info;
            if (conversationReadInfoRespBody2 != null) {
                builderNewBuilder.thread_read_info = ConversationReadInfoRespBody.ADAPTER.redact(conversationReadInfoRespBody2);
            }
            GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody = builderNewBuilder.cmd_message_chain_v2;
            if (getCmdMessageChainV2RespBody != null) {
                builderNewBuilder.cmd_message_chain_v2 = GetCmdMessageChainV2RespBody.ADAPTER.redact(getCmdMessageChainV2RespBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        switch (iNextTag) {
                                            case 16:
                                                builder.notify_messages(NotifyGetConversationListResponseBody.ADAPTER.decode(protoReader));
                                                break;
                                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                builder.thread_messages(GetRecentMessageRespBody.ADAPTER.decode(protoReader));
                                                break;
                                            case 18:
                                                builder.thread_read_info(ConversationReadInfoRespBody.ADAPTER.decode(protoReader));
                                                break;
                                            case 19:
                                                builder.cmd_message_chain_v2(GetCmdMessageChainV2RespBody.ADAPTER.decode(protoReader));
                                                break;
                                            case 20:
                                                builder.max_cmd_message_conv_version(ProtoAdapter.INT64.decode(protoReader));
                                                break;
                                            default:
                                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                                break;
                                        }
                                    } else {
                                        builder.consult_messages(ConsultGetConversationListResponseBody.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.read_info(ConversationReadInfoRespBody.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.has_stranger_message(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.cmd_messages(GetCmdMessageRespBody.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.messages(GetRecentMessageRespBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetUserMessageResponseBody getUserMessageResponseBody) {
            ProtoAdapter<GetRecentMessageRespBody> protoAdapter = GetRecentMessageRespBody.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, getUserMessageResponseBody.messages);
            GetCmdMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 2, getUserMessageResponseBody.cmd_messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getUserMessageResponseBody.has_stranger_message);
            ProtoAdapter<ConversationReadInfoRespBody> protoAdapter2 = ConversationReadInfoRespBody.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 4, getUserMessageResponseBody.read_info);
            ConsultGetConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 5, getUserMessageResponseBody.consult_messages);
            NotifyGetConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 16, getUserMessageResponseBody.notify_messages);
            protoAdapter.encodeWithTag(protoWriter, 17, getUserMessageResponseBody.thread_messages);
            protoAdapter2.encodeWithTag(protoWriter, 18, getUserMessageResponseBody.thread_read_info);
            GetCmdMessageChainV2RespBody.ADAPTER.encodeWithTag(protoWriter, 19, getUserMessageResponseBody.cmd_message_chain_v2);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 20, getUserMessageResponseBody.max_cmd_message_conv_version);
            protoWriter.writeBytes(getUserMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserMessageResponseBody, Builder> {
        public GetCmdMessageChainV2RespBody cmd_message_chain_v2;
        public GetCmdMessageRespBody cmd_messages;
        public ConsultGetConversationListResponseBody consult_messages;
        public Boolean has_stranger_message;
        public Long max_cmd_message_conv_version;
        public GetRecentMessageRespBody messages;
        public NotifyGetConversationListResponseBody notify_messages;
        public ConversationReadInfoRespBody read_info;
        public GetRecentMessageRespBody thread_messages;
        public ConversationReadInfoRespBody thread_read_info;

        @Override // com.squareup.wire.Message.Builder
        public GetUserMessageResponseBody build() {
            return new GetUserMessageResponseBody(this.messages, this.cmd_messages, this.has_stranger_message, this.read_info, this.consult_messages, this.notify_messages, this.thread_messages, this.thread_read_info, this.cmd_message_chain_v2, this.max_cmd_message_conv_version, buildUnknownFields());
        }

        public Builder cmd_message_chain_v2(GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody) {
            this.cmd_message_chain_v2 = getCmdMessageChainV2RespBody;
            return this;
        }

        public Builder cmd_messages(GetCmdMessageRespBody getCmdMessageRespBody) {
            this.cmd_messages = getCmdMessageRespBody;
            return this;
        }

        public Builder consult_messages(ConsultGetConversationListResponseBody consultGetConversationListResponseBody) {
            this.consult_messages = consultGetConversationListResponseBody;
            return this;
        }

        public Builder has_stranger_message(Boolean bool) {
            this.has_stranger_message = bool;
            return this;
        }

        public Builder max_cmd_message_conv_version(Long l) {
            this.max_cmd_message_conv_version = l;
            return this;
        }

        public Builder messages(GetRecentMessageRespBody getRecentMessageRespBody) {
            this.messages = getRecentMessageRespBody;
            return this;
        }

        public Builder notify_messages(NotifyGetConversationListResponseBody notifyGetConversationListResponseBody) {
            this.notify_messages = notifyGetConversationListResponseBody;
            return this;
        }

        public Builder read_info(ConversationReadInfoRespBody conversationReadInfoRespBody) {
            this.read_info = conversationReadInfoRespBody;
            return this;
        }

        public Builder thread_messages(GetRecentMessageRespBody getRecentMessageRespBody) {
            this.thread_messages = getRecentMessageRespBody;
            return this;
        }

        public Builder thread_read_info(ConversationReadInfoRespBody conversationReadInfoRespBody) {
            this.thread_read_info = conversationReadInfoRespBody;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = this.messages;
        builder.cmd_messages = this.cmd_messages;
        builder.has_stranger_message = this.has_stranger_message;
        builder.read_info = this.read_info;
        builder.consult_messages = this.consult_messages;
        builder.notify_messages = this.notify_messages;
        builder.thread_messages = this.thread_messages;
        builder.thread_read_info = this.thread_read_info;
        builder.cmd_message_chain_v2 = this.cmd_message_chain_v2;
        builder.max_cmd_message_conv_version = this.max_cmd_message_conv_version;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode10 = unknownFields().hashCode() * 37;
            GetRecentMessageRespBody getRecentMessageRespBody = this.messages;
            int iHashCode11 = 0;
            if (getRecentMessageRespBody != null) {
                iHashCode = getRecentMessageRespBody.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode10 + iHashCode) * 37;
            GetCmdMessageRespBody getCmdMessageRespBody = this.cmd_messages;
            if (getCmdMessageRespBody != null) {
                iHashCode2 = getCmdMessageRespBody.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.has_stranger_message;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            ConversationReadInfoRespBody conversationReadInfoRespBody = this.read_info;
            if (conversationReadInfoRespBody != null) {
                iHashCode4 = conversationReadInfoRespBody.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            ConsultGetConversationListResponseBody consultGetConversationListResponseBody = this.consult_messages;
            if (consultGetConversationListResponseBody != null) {
                iHashCode5 = consultGetConversationListResponseBody.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            NotifyGetConversationListResponseBody notifyGetConversationListResponseBody = this.notify_messages;
            if (notifyGetConversationListResponseBody != null) {
                iHashCode6 = notifyGetConversationListResponseBody.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            GetRecentMessageRespBody getRecentMessageRespBody2 = this.thread_messages;
            if (getRecentMessageRespBody2 != null) {
                iHashCode7 = getRecentMessageRespBody2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            ConversationReadInfoRespBody conversationReadInfoRespBody2 = this.thread_read_info;
            if (conversationReadInfoRespBody2 != null) {
                iHashCode8 = conversationReadInfoRespBody2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody = this.cmd_message_chain_v2;
            if (getCmdMessageChainV2RespBody != null) {
                iHashCode9 = getCmdMessageChainV2RespBody.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Long l = this.max_cmd_message_conv_version;
            if (l != null) {
                iHashCode11 = l.hashCode();
            }
            int i11 = i10 + iHashCode11;
            this.hashCode = i11;
            return i11;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.messages != null) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (this.cmd_messages != null) {
            sb.append(", cmd_messages=");
            sb.append(this.cmd_messages);
        }
        if (this.has_stranger_message != null) {
            sb.append(", has_stranger_message=");
            sb.append(this.has_stranger_message);
        }
        if (this.read_info != null) {
            sb.append(", read_info=");
            sb.append(this.read_info);
        }
        if (this.consult_messages != null) {
            sb.append(", consult_messages=");
            sb.append(this.consult_messages);
        }
        if (this.notify_messages != null) {
            sb.append(", notify_messages=");
            sb.append(this.notify_messages);
        }
        if (this.thread_messages != null) {
            sb.append(", thread_messages=");
            sb.append(this.thread_messages);
        }
        if (this.thread_read_info != null) {
            sb.append(", thread_read_info=");
            sb.append(this.thread_read_info);
        }
        if (this.cmd_message_chain_v2 != null) {
            sb.append(", cmd_message_chain_v2=");
            sb.append(this.cmd_message_chain_v2);
        }
        if (this.max_cmd_message_conv_version != null) {
            sb.append(", max_cmd_message_conv_version=");
            sb.append(this.max_cmd_message_conv_version);
        }
        sb.replace(0, 2, "GetUserMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserMessageResponseBody)) {
            return false;
        }
        GetUserMessageResponseBody getUserMessageResponseBody = (GetUserMessageResponseBody) obj;
        if (unknownFields().equals(getUserMessageResponseBody.unknownFields()) && Internal.equals(this.messages, getUserMessageResponseBody.messages) && Internal.equals(this.cmd_messages, getUserMessageResponseBody.cmd_messages) && Internal.equals(this.has_stranger_message, getUserMessageResponseBody.has_stranger_message) && Internal.equals(this.read_info, getUserMessageResponseBody.read_info) && Internal.equals(this.consult_messages, getUserMessageResponseBody.consult_messages) && Internal.equals(this.notify_messages, getUserMessageResponseBody.notify_messages) && Internal.equals(this.thread_messages, getUserMessageResponseBody.thread_messages) && Internal.equals(this.thread_read_info, getUserMessageResponseBody.thread_read_info) && Internal.equals(this.cmd_message_chain_v2, getUserMessageResponseBody.cmd_message_chain_v2) && Internal.equals(this.max_cmd_message_conv_version, getUserMessageResponseBody.max_cmd_message_conv_version)) {
            return true;
        }
        return false;
    }

    public GetUserMessageResponseBody(GetRecentMessageRespBody getRecentMessageRespBody, GetCmdMessageRespBody getCmdMessageRespBody, Boolean bool, ConversationReadInfoRespBody conversationReadInfoRespBody, ConsultGetConversationListResponseBody consultGetConversationListResponseBody, NotifyGetConversationListResponseBody notifyGetConversationListResponseBody, GetRecentMessageRespBody getRecentMessageRespBody2, ConversationReadInfoRespBody conversationReadInfoRespBody2, GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody, Long l) {
        this(getRecentMessageRespBody, getCmdMessageRespBody, bool, conversationReadInfoRespBody, consultGetConversationListResponseBody, notifyGetConversationListResponseBody, getRecentMessageRespBody2, conversationReadInfoRespBody2, getCmdMessageChainV2RespBody, l, ByteString.EMPTY);
    }

    public GetUserMessageResponseBody(GetRecentMessageRespBody getRecentMessageRespBody, GetCmdMessageRespBody getCmdMessageRespBody, Boolean bool, ConversationReadInfoRespBody conversationReadInfoRespBody, ConsultGetConversationListResponseBody consultGetConversationListResponseBody, NotifyGetConversationListResponseBody notifyGetConversationListResponseBody, GetRecentMessageRespBody getRecentMessageRespBody2, ConversationReadInfoRespBody conversationReadInfoRespBody2, GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = getRecentMessageRespBody;
        this.cmd_messages = getCmdMessageRespBody;
        this.has_stranger_message = bool;
        this.read_info = conversationReadInfoRespBody;
        this.consult_messages = consultGetConversationListResponseBody;
        this.notify_messages = notifyGetConversationListResponseBody;
        this.thread_messages = getRecentMessageRespBody2;
        this.thread_read_info = conversationReadInfoRespBody2;
        this.cmd_message_chain_v2 = getCmdMessageChainV2RespBody;
        this.max_cmd_message_conv_version = l;
    }
}
