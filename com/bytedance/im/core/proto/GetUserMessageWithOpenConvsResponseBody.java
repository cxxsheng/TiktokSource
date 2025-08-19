package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetUserMessageWithOpenConvsResponseBody extends Message<GetUserMessageWithOpenConvsResponseBody, Builder> {
    public static final ProtoAdapter<GetUserMessageWithOpenConvsResponseBody> ADAPTER = new ProtoAdapter_GetUserMessageWithOpenConvsResponseBody();
    public static final Boolean DEFAULT_HAS_STRANGER_MESSAGE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCmdMessageRespBody#ADAPTER", tag = 2)
    public final GetCmdMessageRespBody cmd_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.ConsultGetConversationListResponseBody#ADAPTER", tag = 5)
    public final ConsultGetConversationListResponseBody consult_messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_stranger_message;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentMessageRespBody#ADAPTER", tag = 1)
    public final GetRecentMessageRespBody messages;

    @WireField(adapter = "com.bytedance.im.core.proto.NotifyGetConversationListResponseBody#ADAPTER", tag = 16)
    public final NotifyGetConversationListResponseBody notify_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.GetOpenConvsResponseBody#ADAPTER", tag = 21)
    public final GetOpenConvsResponseBody open_convs_body;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfoRespBody#ADAPTER", tag = 4)
    public final ConversationReadInfoRespBody read_info;

    public static final class ProtoAdapter_GetUserMessageWithOpenConvsResponseBody extends ProtoAdapter<GetUserMessageWithOpenConvsResponseBody> {
        public ProtoAdapter_GetUserMessageWithOpenConvsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserMessageWithOpenConvsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody) {
            return GetRecentMessageRespBody.ADAPTER.encodedSizeWithTag(1, getUserMessageWithOpenConvsResponseBody.messages) + GetCmdMessageRespBody.ADAPTER.encodedSizeWithTag(2, getUserMessageWithOpenConvsResponseBody.cmd_messages) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getUserMessageWithOpenConvsResponseBody.has_stranger_message) + ConversationReadInfoRespBody.ADAPTER.encodedSizeWithTag(4, getUserMessageWithOpenConvsResponseBody.read_info) + ConsultGetConversationListResponseBody.ADAPTER.encodedSizeWithTag(5, getUserMessageWithOpenConvsResponseBody.consult_messages) + NotifyGetConversationListResponseBody.ADAPTER.encodedSizeWithTag(16, getUserMessageWithOpenConvsResponseBody.notify_messages) + GetOpenConvsResponseBody.ADAPTER.encodedSizeWithTag(21, getUserMessageWithOpenConvsResponseBody.open_convs_body) + getUserMessageWithOpenConvsResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageWithOpenConvsResponseBody redact(GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody) {
            Builder builderNewBuilder = getUserMessageWithOpenConvsResponseBody.newBuilder();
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
            GetOpenConvsResponseBody getOpenConvsResponseBody = builderNewBuilder.open_convs_body;
            if (getOpenConvsResponseBody != null) {
                builderNewBuilder.open_convs_body = GetOpenConvsResponseBody.ADAPTER.redact(getOpenConvsResponseBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserMessageWithOpenConvsResponseBody decode(ProtoReader protoReader) {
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
                                        if (iNextTag != 16) {
                                            if (iNextTag != 21) {
                                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            } else {
                                                builder.open_convs_body(GetOpenConvsResponseBody.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.notify_messages(NotifyGetConversationListResponseBody.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody) {
            GetRecentMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 1, getUserMessageWithOpenConvsResponseBody.messages);
            GetCmdMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 2, getUserMessageWithOpenConvsResponseBody.cmd_messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getUserMessageWithOpenConvsResponseBody.has_stranger_message);
            ConversationReadInfoRespBody.ADAPTER.encodeWithTag(protoWriter, 4, getUserMessageWithOpenConvsResponseBody.read_info);
            ConsultGetConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 5, getUserMessageWithOpenConvsResponseBody.consult_messages);
            NotifyGetConversationListResponseBody.ADAPTER.encodeWithTag(protoWriter, 16, getUserMessageWithOpenConvsResponseBody.notify_messages);
            GetOpenConvsResponseBody.ADAPTER.encodeWithTag(protoWriter, 21, getUserMessageWithOpenConvsResponseBody.open_convs_body);
            protoWriter.writeBytes(getUserMessageWithOpenConvsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserMessageWithOpenConvsResponseBody, Builder> {
        public GetCmdMessageRespBody cmd_messages;
        public ConsultGetConversationListResponseBody consult_messages;
        public Boolean has_stranger_message;
        public GetRecentMessageRespBody messages;
        public NotifyGetConversationListResponseBody notify_messages;
        public GetOpenConvsResponseBody open_convs_body;
        public ConversationReadInfoRespBody read_info;

        @Override // com.squareup.wire.Message.Builder
        public GetUserMessageWithOpenConvsResponseBody build() {
            return new GetUserMessageWithOpenConvsResponseBody(this.messages, this.cmd_messages, this.has_stranger_message, this.read_info, this.consult_messages, this.notify_messages, this.open_convs_body, buildUnknownFields());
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

        public Builder messages(GetRecentMessageRespBody getRecentMessageRespBody) {
            this.messages = getRecentMessageRespBody;
            return this;
        }

        public Builder notify_messages(NotifyGetConversationListResponseBody notifyGetConversationListResponseBody) {
            this.notify_messages = notifyGetConversationListResponseBody;
            return this;
        }

        public Builder open_convs_body(GetOpenConvsResponseBody getOpenConvsResponseBody) {
            this.open_convs_body = getOpenConvsResponseBody;
            return this;
        }

        public Builder read_info(ConversationReadInfoRespBody conversationReadInfoRespBody) {
            this.read_info = conversationReadInfoRespBody;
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
        builder.open_convs_body = this.open_convs_body;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            GetRecentMessageRespBody getRecentMessageRespBody = this.messages;
            int iHashCode8 = 0;
            if (getRecentMessageRespBody != null) {
                iHashCode = getRecentMessageRespBody.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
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
            GetOpenConvsResponseBody getOpenConvsResponseBody = this.open_convs_body;
            if (getOpenConvsResponseBody != null) {
                iHashCode8 = getOpenConvsResponseBody.hashCode();
            }
            int i8 = i7 + iHashCode8;
            this.hashCode = i8;
            return i8;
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
        if (this.open_convs_body != null) {
            sb.append(", open_convs_body=");
            sb.append(this.open_convs_body);
        }
        sb.replace(0, 2, "GetUserMessageWithOpenConvsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserMessageWithOpenConvsResponseBody)) {
            return false;
        }
        GetUserMessageWithOpenConvsResponseBody getUserMessageWithOpenConvsResponseBody = (GetUserMessageWithOpenConvsResponseBody) obj;
        if (unknownFields().equals(getUserMessageWithOpenConvsResponseBody.unknownFields()) && Internal.equals(this.messages, getUserMessageWithOpenConvsResponseBody.messages) && Internal.equals(this.cmd_messages, getUserMessageWithOpenConvsResponseBody.cmd_messages) && Internal.equals(this.has_stranger_message, getUserMessageWithOpenConvsResponseBody.has_stranger_message) && Internal.equals(this.read_info, getUserMessageWithOpenConvsResponseBody.read_info) && Internal.equals(this.consult_messages, getUserMessageWithOpenConvsResponseBody.consult_messages) && Internal.equals(this.notify_messages, getUserMessageWithOpenConvsResponseBody.notify_messages) && Internal.equals(this.open_convs_body, getUserMessageWithOpenConvsResponseBody.open_convs_body)) {
            return true;
        }
        return false;
    }

    public GetUserMessageWithOpenConvsResponseBody(GetRecentMessageRespBody getRecentMessageRespBody, GetCmdMessageRespBody getCmdMessageRespBody, Boolean bool, ConversationReadInfoRespBody conversationReadInfoRespBody, ConsultGetConversationListResponseBody consultGetConversationListResponseBody, NotifyGetConversationListResponseBody notifyGetConversationListResponseBody, GetOpenConvsResponseBody getOpenConvsResponseBody) {
        this(getRecentMessageRespBody, getCmdMessageRespBody, bool, conversationReadInfoRespBody, consultGetConversationListResponseBody, notifyGetConversationListResponseBody, getOpenConvsResponseBody, ByteString.EMPTY);
    }

    public GetUserMessageWithOpenConvsResponseBody(GetRecentMessageRespBody getRecentMessageRespBody, GetCmdMessageRespBody getCmdMessageRespBody, Boolean bool, ConversationReadInfoRespBody conversationReadInfoRespBody, ConsultGetConversationListResponseBody consultGetConversationListResponseBody, NotifyGetConversationListResponseBody notifyGetConversationListResponseBody, GetOpenConvsResponseBody getOpenConvsResponseBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = getRecentMessageRespBody;
        this.cmd_messages = getCmdMessageRespBody;
        this.has_stranger_message = bool;
        this.read_info = conversationReadInfoRespBody;
        this.consult_messages = consultGetConversationListResponseBody;
        this.notify_messages = notifyGetConversationListResponseBody;
        this.open_convs_body = getOpenConvsResponseBody;
    }
}
