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
public final class MessagesInConversationResponseBody extends Message<MessagesInConversationResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ConversationMessage> thread_messages;
    public static final ProtoAdapter<MessagesInConversationResponseBody> ADAPTER = new ProtoAdapter_MessagesInConversationResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_MessagesInConversationResponseBody extends ProtoAdapter<MessagesInConversationResponseBody> {
        public ProtoAdapter_MessagesInConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessagesInConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessagesInConversationResponseBody redact(MessagesInConversationResponseBody messagesInConversationResponseBody) {
            Builder builderNewBuilder = messagesInConversationResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            Internal.redactElements(builderNewBuilder.thread_messages, ConversationMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessagesInConversationResponseBody messagesInConversationResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, messagesInConversationResponseBody.messages) + ProtoAdapter.INT64.encodedSizeWithTag(2, messagesInConversationResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, messagesInConversationResponseBody.has_more) + ConversationMessage.ADAPTER.asRepeated().encodedSizeWithTag(4, messagesInConversationResponseBody.thread_messages) + messagesInConversationResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessagesInConversationResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.thread_messages.add(ConversationMessage.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MessagesInConversationResponseBody messagesInConversationResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, messagesInConversationResponseBody.messages);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, messagesInConversationResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, messagesInConversationResponseBody.has_more);
            ConversationMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, messagesInConversationResponseBody.thread_messages);
            protoWriter.writeBytes(messagesInConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessagesInConversationResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cursor;
        public List<MessageBody> messages = Internal.newMutableList();
        public List<ConversationMessage> thread_messages = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MessagesInConversationResponseBody build() {
            return new MessagesInConversationResponseBody(this.messages, this.next_cursor, this.has_more, this.thread_messages, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }

        public Builder thread_messages(List<ConversationMessage> list) {
            Internal.checkElementsNotNull(list);
            this.thread_messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37;
            Long l = this.next_cursor;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.thread_messages.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.thread_messages = Internal.copyOf("thread_messages", this.thread_messages);
        builder.addUnknownFields(unknownFields());
        return builder;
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
        if (!this.thread_messages.isEmpty()) {
            sb.append(", thread_messages=");
            sb.append(this.thread_messages);
        }
        sb.replace(0, 2, "MessagesInConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessagesInConversationResponseBody)) {
            return false;
        }
        MessagesInConversationResponseBody messagesInConversationResponseBody = (MessagesInConversationResponseBody) obj;
        if (unknownFields().equals(messagesInConversationResponseBody.unknownFields()) && this.messages.equals(messagesInConversationResponseBody.messages) && Internal.equals(this.next_cursor, messagesInConversationResponseBody.next_cursor) && Internal.equals(this.has_more, messagesInConversationResponseBody.has_more) && this.thread_messages.equals(messagesInConversationResponseBody.thread_messages)) {
            return true;
        }
        return false;
    }

    public MessagesInConversationResponseBody(List<MessageBody> list, Long l, Boolean bool, List<ConversationMessage> list2) {
        this(list, l, bool, list2, ByteString.EMPTY);
    }

    public MessagesInConversationResponseBody(List<MessageBody> list, Long l, Boolean bool, List<ConversationMessage> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.next_cursor = l;
        this.has_more = bool;
        this.thread_messages = Internal.immutableCopyOf("thread_messages", list2);
    }
}
