package com.bytedance.im.core.proto;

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
public final class MessagesPerUserResponseBody extends Message<MessagesPerUserResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<ConversationBadgeCountInfo> conversation_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 8)
    public final List<Long> hasmore_message_conv_list;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long next_cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long next_conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long next_interval;
    public static final ProtoAdapter<MessagesPerUserResponseBody> ADAPTER = new ProtoAdapter_MessagesPerUserResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_INTERVAL = 0L;
    public static final Long DEFAULT_NEXT_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_NEXT_CMD_INDEX = 0L;

    public static final class ProtoAdapter_MessagesPerUserResponseBody extends ProtoAdapter<MessagesPerUserResponseBody> {
        public ProtoAdapter_MessagesPerUserResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessagesPerUserResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessagesPerUserResponseBody redact(MessagesPerUserResponseBody messagesPerUserResponseBody) {
            Builder builderNewBuilder = messagesPerUserResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            Internal.redactElements(builderNewBuilder.conversation_badge_count, ConversationBadgeCountInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessagesPerUserResponseBody messagesPerUserResponseBody) {
            int iEncodedSizeWithTag = MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, messagesPerUserResponseBody.messages);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, messagesPerUserResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, messagesPerUserResponseBody.has_more) + protoAdapter.encodedSizeWithTag(4, messagesPerUserResponseBody.next_interval) + protoAdapter.encodedSizeWithTag(5, messagesPerUserResponseBody.next_conversation_version) + ConversationBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(6, messagesPerUserResponseBody.conversation_badge_count) + protoAdapter.encodedSizeWithTag(7, messagesPerUserResponseBody.next_cmd_index) + protoAdapter.asRepeated().encodedSizeWithTag(8, messagesPerUserResponseBody.hasmore_message_conv_list) + messagesPerUserResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessagesPerUserResponseBody decode(ProtoReader protoReader) {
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
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.next_interval(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.next_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.conversation_badge_count.add(ConversationBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.next_cmd_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.hasmore_message_conv_list.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MessagesPerUserResponseBody messagesPerUserResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, messagesPerUserResponseBody.messages);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, messagesPerUserResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, messagesPerUserResponseBody.has_more);
            protoAdapter.encodeWithTag(protoWriter, 4, messagesPerUserResponseBody.next_interval);
            protoAdapter.encodeWithTag(protoWriter, 5, messagesPerUserResponseBody.next_conversation_version);
            ConversationBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, messagesPerUserResponseBody.conversation_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 7, messagesPerUserResponseBody.next_cmd_index);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 8, messagesPerUserResponseBody.hasmore_message_conv_list);
            protoWriter.writeBytes(messagesPerUserResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessagesPerUserResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cmd_index;
        public Long next_conversation_version;
        public Long next_cursor;
        public Long next_interval;
        public List<MessageBody> messages = Internal.newMutableList();
        public List<ConversationBadgeCountInfo> conversation_badge_count = Internal.newMutableList();
        public List<Long> hasmore_message_conv_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MessagesPerUserResponseBody build() {
            return new MessagesPerUserResponseBody(this.messages, this.next_cursor, this.has_more, this.next_interval, this.next_conversation_version, this.conversation_badge_count, this.next_cmd_index, this.hasmore_message_conv_list, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cmd_index(Long l) {
            this.next_cmd_index = l;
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

        public Builder next_interval(Long l) {
            this.next_interval = l;
            return this;
        }

        public Builder conversation_badge_count(List<ConversationBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_badge_count = list;
            return this;
        }

        public Builder hasmore_message_conv_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.hasmore_message_conv_list = list;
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
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.next_interval = this.next_interval;
        builder.next_conversation_version = this.next_conversation_version;
        builder.conversation_badge_count = Internal.copyOf("conversation_badge_count", this.conversation_badge_count);
        builder.next_cmd_index = this.next_cmd_index;
        builder.hasmore_message_conv_list = Internal.copyOf("hasmore_message_conv_list", this.hasmore_message_conv_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = ((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37;
            Long l = this.next_cursor;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.next_interval;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l3 = this.next_conversation_version;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode7 = (((i4 + iHashCode4) * 37) + this.conversation_badge_count.hashCode()) * 37;
            Long l4 = this.next_cmd_index;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            }
            int iHashCode8 = ((iHashCode7 + iHashCode6) * 37) + this.hasmore_message_conv_list.hashCode();
            this.hashCode = iHashCode8;
            return iHashCode8;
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
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.next_interval != null) {
            sb.append(", next_interval=");
            sb.append(this.next_interval);
        }
        if (this.next_conversation_version != null) {
            sb.append(", next_conversation_version=");
            sb.append(this.next_conversation_version);
        }
        if (!this.conversation_badge_count.isEmpty()) {
            sb.append(", conversation_badge_count=");
            sb.append(this.conversation_badge_count);
        }
        if (this.next_cmd_index != null) {
            sb.append(", next_cmd_index=");
            sb.append(this.next_cmd_index);
        }
        if (!this.hasmore_message_conv_list.isEmpty()) {
            sb.append(", hasmore_message_conv_list=");
            sb.append(this.hasmore_message_conv_list);
        }
        sb.replace(0, 2, "MessagesPerUserResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessagesPerUserResponseBody)) {
            return false;
        }
        MessagesPerUserResponseBody messagesPerUserResponseBody = (MessagesPerUserResponseBody) obj;
        if (unknownFields().equals(messagesPerUserResponseBody.unknownFields()) && this.messages.equals(messagesPerUserResponseBody.messages) && Internal.equals(this.next_cursor, messagesPerUserResponseBody.next_cursor) && Internal.equals(this.has_more, messagesPerUserResponseBody.has_more) && Internal.equals(this.next_interval, messagesPerUserResponseBody.next_interval) && Internal.equals(this.next_conversation_version, messagesPerUserResponseBody.next_conversation_version) && this.conversation_badge_count.equals(messagesPerUserResponseBody.conversation_badge_count) && Internal.equals(this.next_cmd_index, messagesPerUserResponseBody.next_cmd_index) && this.hasmore_message_conv_list.equals(messagesPerUserResponseBody.hasmore_message_conv_list)) {
            return true;
        }
        return false;
    }

    public MessagesPerUserResponseBody(List<MessageBody> list, Long l, Boolean bool, Long l2, Long l3, List<ConversationBadgeCountInfo> list2, Long l4, List<Long> list3) {
        this(list, l, bool, l2, l3, list2, l4, list3, ByteString.EMPTY);
    }

    public MessagesPerUserResponseBody(List<MessageBody> list, Long l, Boolean bool, Long l2, Long l3, List<ConversationBadgeCountInfo> list2, Long l4, List<Long> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.next_cursor = l;
        this.has_more = bool;
        this.next_interval = l2;
        this.next_conversation_version = l3;
        this.conversation_badge_count = Internal.immutableCopyOf("conversation_badge_count", list2);
        this.next_cmd_index = l4;
        this.hasmore_message_conv_list = Internal.immutableCopyOf("hasmore_message_conv_list", list3);
    }
}
