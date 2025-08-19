package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MessagesPerUserInitV2ResponseBody extends Message<MessagesPerUserInitV2ResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long cmd_start_index;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ConversationInfoV2> conversations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.InitType#ADAPTER", tag = 6)
    public final InitType init_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long next_conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long per_user_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long readconv_version;
    public static final ProtoAdapter<MessagesPerUserInitV2ResponseBody> ADAPTER = new ProtoAdapter_MessagesPerUserInitV2ResponseBody();
    public static final Long DEFAULT_PER_USER_CURSOR = 0L;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final InitType DEFAULT_INIT_TYPE = InitType.TYPE_BY_CONVERSATION;
    public static final Long DEFAULT_CMD_START_INDEX = 0L;
    public static final Long DEFAULT_NEXT_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_READCONV_VERSION = 0L;

    public static final class ProtoAdapter_MessagesPerUserInitV2ResponseBody extends ProtoAdapter<MessagesPerUserInitV2ResponseBody> {
        public ProtoAdapter_MessagesPerUserInitV2ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessagesPerUserInitV2ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessagesPerUserInitV2ResponseBody redact(MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody) {
            Builder builderNewBuilder = messagesPerUserInitV2ResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            Internal.redactElements(builderNewBuilder.conversations, ConversationInfoV2.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody) {
            int iEncodedSizeWithTag = MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, messagesPerUserInitV2ResponseBody.messages) + ConversationInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(2, messagesPerUserInitV2ResponseBody.conversations);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, messagesPerUserInitV2ResponseBody.per_user_cursor) + protoAdapter.encodedSizeWithTag(4, messagesPerUserInitV2ResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(5, messagesPerUserInitV2ResponseBody.has_more) + InitType.ADAPTER.encodedSizeWithTag(6, messagesPerUserInitV2ResponseBody.init_type) + protoAdapter.encodedSizeWithTag(7, messagesPerUserInitV2ResponseBody.cmd_start_index) + protoAdapter.encodedSizeWithTag(8, messagesPerUserInitV2ResponseBody.next_conversation_version) + protoAdapter.encodedSizeWithTag(9, messagesPerUserInitV2ResponseBody.readconv_version) + messagesPerUserInitV2ResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessagesPerUserInitV2ResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.conversations.add(ConversationInfoV2.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.per_user_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            try {
                                builder.init_type(InitType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mes48", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 7:
                            builder.cmd_start_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.next_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.readconv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, messagesPerUserInitV2ResponseBody.messages);
            ConversationInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, messagesPerUserInitV2ResponseBody.conversations);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, messagesPerUserInitV2ResponseBody.per_user_cursor);
            protoAdapter.encodeWithTag(protoWriter, 4, messagesPerUserInitV2ResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, messagesPerUserInitV2ResponseBody.has_more);
            InitType.ADAPTER.encodeWithTag(protoWriter, 6, messagesPerUserInitV2ResponseBody.init_type);
            protoAdapter.encodeWithTag(protoWriter, 7, messagesPerUserInitV2ResponseBody.cmd_start_index);
            protoAdapter.encodeWithTag(protoWriter, 8, messagesPerUserInitV2ResponseBody.next_conversation_version);
            protoAdapter.encodeWithTag(protoWriter, 9, messagesPerUserInitV2ResponseBody.readconv_version);
            protoWriter.writeBytes(messagesPerUserInitV2ResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessagesPerUserInitV2ResponseBody, Builder> {
        public Long cmd_start_index;
        public Boolean has_more;
        public InitType init_type;
        public Long next_conversation_version;
        public Long next_cursor;
        public Long per_user_cursor;
        public Long readconv_version;
        public List<MessageBody> messages = Internal.newMutableList();
        public List<ConversationInfoV2> conversations = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MessagesPerUserInitV2ResponseBody build() {
            return new MessagesPerUserInitV2ResponseBody(this.messages, this.conversations, this.per_user_cursor, this.next_cursor, this.has_more, this.init_type, this.cmd_start_index, this.next_conversation_version, this.readconv_version, buildUnknownFields());
        }

        public Builder cmd_start_index(Long l) {
            this.cmd_start_index = l;
            return this;
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder init_type(InitType initType) {
            this.init_type = initType;
            return this;
        }

        public Builder next_conversation_version(Long l) {
            this.next_conversation_version = l;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder per_user_cursor(Long l) {
            this.per_user_cursor = l;
            return this;
        }

        public Builder readconv_version(Long l) {
            this.readconv_version = l;
            return this;
        }

        public Builder conversations(List<ConversationInfoV2> list) {
            Internal.checkElementsNotNull(list);
            this.conversations = list;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.conversations = Internal.copyOf("conversations", this.conversations);
        builder.per_user_cursor = this.per_user_cursor;
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.init_type = this.init_type;
        builder.cmd_start_index = this.cmd_start_index;
        builder.next_conversation_version = this.next_conversation_version;
        builder.readconv_version = this.readconv_version;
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
            int iHashCode7 = ((((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37) + this.conversations.hashCode()) * 37;
            Long l = this.per_user_cursor;
            int iHashCode8 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            Long l2 = this.next_cursor;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            InitType initType = this.init_type;
            if (initType != null) {
                iHashCode4 = initType.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.cmd_start_index;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l4 = this.next_conversation_version;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l5 = this.readconv_version;
            if (l5 != null) {
                iHashCode8 = l5.hashCode();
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
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (!this.conversations.isEmpty()) {
            sb.append(", conversations=");
            sb.append(this.conversations);
        }
        if (this.per_user_cursor != null) {
            sb.append(", per_user_cursor=");
            sb.append(this.per_user_cursor);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.init_type != null) {
            sb.append(", init_type=");
            sb.append(this.init_type);
        }
        if (this.cmd_start_index != null) {
            sb.append(", cmd_start_index=");
            sb.append(this.cmd_start_index);
        }
        if (this.next_conversation_version != null) {
            sb.append(", next_conversation_version=");
            sb.append(this.next_conversation_version);
        }
        if (this.readconv_version != null) {
            sb.append(", readconv_version=");
            sb.append(this.readconv_version);
        }
        sb.replace(0, 2, "MessagesPerUserInitV2ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessagesPerUserInitV2ResponseBody)) {
            return false;
        }
        MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody = (MessagesPerUserInitV2ResponseBody) obj;
        if (unknownFields().equals(messagesPerUserInitV2ResponseBody.unknownFields()) && this.messages.equals(messagesPerUserInitV2ResponseBody.messages) && this.conversations.equals(messagesPerUserInitV2ResponseBody.conversations) && Internal.equals(this.per_user_cursor, messagesPerUserInitV2ResponseBody.per_user_cursor) && Internal.equals(this.next_cursor, messagesPerUserInitV2ResponseBody.next_cursor) && Internal.equals(this.has_more, messagesPerUserInitV2ResponseBody.has_more) && Internal.equals(this.init_type, messagesPerUserInitV2ResponseBody.init_type) && Internal.equals(this.cmd_start_index, messagesPerUserInitV2ResponseBody.cmd_start_index) && Internal.equals(this.next_conversation_version, messagesPerUserInitV2ResponseBody.next_conversation_version) && Internal.equals(this.readconv_version, messagesPerUserInitV2ResponseBody.readconv_version)) {
            return true;
        }
        return false;
    }

    public MessagesPerUserInitV2ResponseBody(List<MessageBody> list, List<ConversationInfoV2> list2, Long l, Long l2, Boolean bool, InitType initType, Long l3, Long l4, Long l5) {
        this(list, list2, l, l2, bool, initType, l3, l4, l5, ByteString.EMPTY);
    }

    public MessagesPerUserInitV2ResponseBody(List<MessageBody> list, List<ConversationInfoV2> list2, Long l, Long l2, Boolean bool, InitType initType, Long l3, Long l4, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.conversations = Internal.immutableCopyOf("conversations", list2);
        this.per_user_cursor = l;
        this.next_cursor = l2;
        this.has_more = bool;
        this.init_type = initType;
        this.cmd_start_index = l3;
        this.next_conversation_version = l4;
        this.readconv_version = l5;
    }
}
